package com.teamhub.teamhub.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.teamhub.teamhub.dto.MatchCreateRequest;
import com.teamhub.teamhub.entity.MatchGame;
import com.teamhub.teamhub.entity.MatchSet;
import com.teamhub.teamhub.mapper.MatchGameMapper;
import com.teamhub.teamhub.mapper.MatchSetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MatchService {

    @Autowired
    private MatchGameMapper matchGameMapper;

    @Autowired
    private MatchSetMapper matchSetMapper;

    public List<MatchGame> list(String gameType) {
        QueryWrapper<MatchGame> qw = new QueryWrapper<MatchGame>().orderByDesc("game_time");
        if (gameType != null && !gameType.isEmpty()) {
            qw.eq("game_type", gameType);
        }
        return matchGameMapper.selectList(qw);
    }

    public Map<String, Object> getDetail(Long id) {
        MatchGame game = matchGameMapper.selectById(id);
        List<MatchSet> sets = matchSetMapper.selectList(
            new QueryWrapper<MatchSet>().eq("match_id", id).orderByAsc("set_number")
        );
        Map<String, Object> result = new HashMap<>();
        result.put("game", game);
        result.put("sets", sets);
        return result;
    }

    public void create(MatchCreateRequest req) {
        MatchGame game = new MatchGame();
        game.setOpponent(req.getOpponent());
        game.setGameTime(req.getGameTime());
        game.setLocation(req.getLocation());
        game.setGameType(req.getGameType());
        game.setLineup(req.getLineup());
        game.setNotes(req.getNotes());
        game.setVideoUrl(req.getVideoUrl());
        game.setCreatedBy(req.getCreatedBy());
        game.setStatus("UPCOMING");
        matchGameMapper.insert(game);

        if (req.getSets() != null) {
            for (int i = 0; i < req.getSets().size(); i++) {
                MatchSet s = req.getSets().get(i);
                s.setMatchId(game.getId());
                s.setSetNumber(i + 1);
                matchSetMapper.insert(s);
            }
        }
    }

    public void updateStatus(Long id, String status) {
        MatchGame game = matchGameMapper.selectById(id);
        if ("FINISHED".equals(game.getStatus())) return; // 已结束不可改
        game.setStatus(status);
        matchGameMapper.updateById(game);
    }
}