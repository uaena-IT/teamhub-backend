package com.teamhub.teamhub.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.teamhub.teamhub.entity.Player;
import com.teamhub.teamhub.mapper.PlayerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerMapper playerMapper;

    @Autowired
    private TimelineService timelineService;

    public List<Player> list(Long teamId, String status) {
        QueryWrapper<Player> qw = new QueryWrapper<>();
        qw.eq("team_id", teamId);
        if (status != null && !status.isEmpty()) {
            qw.eq("status", status);
        }
        qw.orderByAsc("jersey_number");
        return playerMapper.selectList(qw);
    }

    public Player getById(Long id) {
        return playerMapper.selectById(id);
    }

    public void update(Player player) {
        playerMapper.updateById(player);
    }

    public void graduate(Long playerId, Long createdBy) {
        Player player = playerMapper.selectById(playerId);
        if (player == null) throw new RuntimeException("球员不存在");
        player.setStatus("ALUMNI");
        playerMapper.updateById(player);
        timelineService.autoPlayerGraduated(playerId, player.getName(), createdBy);
    }
}
