package com.teamhub.teamhub.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.teamhub.teamhub.entity.Team;
import com.teamhub.teamhub.mapper.TeamMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class TeamService {

    @Autowired
    private TeamMapper teamMapper;

    public Team createTeam(String name, Long captainId) {
        Team team = new Team();
        team.setName(name);
        team.setCaptainId(captainId);
        team.setInviteCode(generateUniqueInviteCode());
        team.setInviteCodeExpiresAt(LocalDateTime.now().plusDays(7));
        team.setCreatedAt(LocalDateTime.now());
        teamMapper.insert(team);
        return team;
    }

    public Team getByInviteCode(String inviteCode) {
        return teamMapper.selectOne(
            new QueryWrapper<Team>()
                .eq("invite_code", inviteCode)
                .gt("invite_code_expires_at", LocalDateTime.now())
        );
    }

    public Team getById(Long id) {
        return teamMapper.selectById(id);
    }

    public String refreshInviteCode(Long teamId) {
        Team team = teamMapper.selectById(teamId);
        if (team == null) {
            throw new RuntimeException("球队不存在");
        }
        team.setInviteCode(generateUniqueInviteCode());
        team.setInviteCodeExpiresAt(LocalDateTime.now().plusDays(7));
        teamMapper.updateById(team);
        return team.getInviteCode();
    }

    public void updateTeamName(Long teamId, String name) {
        Team team = teamMapper.selectById(teamId);
        if (team == null) {
            throw new RuntimeException("球队不存在");
        }
        team.setName(name);
        teamMapper.updateById(team);
    }

    private String generateUniqueInviteCode() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        String code;
        do {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append(chars.charAt(random.nextInt(chars.length())));
            }
            code = sb.toString();
        } while (teamMapper.selectCount(new QueryWrapper<Team>().eq("invite_code", code)) > 0);
        return code;
    }
}
