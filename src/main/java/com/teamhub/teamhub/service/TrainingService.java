package com.teamhub.teamhub.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.teamhub.teamhub.entity.Training;
import com.teamhub.teamhub.entity.TrainingSignup;
import com.teamhub.teamhub.mapper.TrainingMapper;
import com.teamhub.teamhub.mapper.TrainingSignupMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TrainingService {

    @Autowired
    private TrainingMapper trainingMapper;

    @Autowired
    private TrainingSignupMapper signupMapper;

    public List<Training> list() {
        return trainingMapper.selectList(new QueryWrapper<Training>().orderByDesc("train_time"));
    }

    public Training getById(Long id) {
        return trainingMapper.selectById(id);
    }

    public void create(Training training) {
        trainingMapper.insert(training);
    }

    public void signup(Long trainingId, Long userId, String status, String reason) {
        TrainingSignup existing = signupMapper.selectOne(
            new QueryWrapper<TrainingSignup>()
                .eq("training_id", trainingId)
                .eq("user_id", userId)
        );
        if (existing != null) {
            existing.setStatus(status);
            existing.setReason(reason);
            signupMapper.updateById(existing);
        } else {
            TrainingSignup signup = new TrainingSignup();
            signup.setTrainingId(trainingId);
            signup.setUserId(userId);
            signup.setStatus(status);
            signup.setReason(reason);
            signupMapper.insert(signup);
        }
    }

    public Map<String, Long> getSignupStats(Long trainingId) {
        Map<String, Long> stats = new HashMap<>();
        stats.put("attend", signupMapper.selectCount(new QueryWrapper<TrainingSignup>().eq("training_id", trainingId).eq("status", "ATTEND")));
        stats.put("absent", signupMapper.selectCount(new QueryWrapper<TrainingSignup>().eq("training_id", trainingId).eq("status", "ABSENT")));
        stats.put("pending", signupMapper.selectCount(new QueryWrapper<TrainingSignup>().eq("training_id", trainingId).eq("status", "PENDING")));
        return stats;
    }
}