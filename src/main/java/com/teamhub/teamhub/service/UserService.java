package com.teamhub.teamhub.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.teamhub.teamhub.dto.LoginRequest;
import com.teamhub.teamhub.dto.RegisterRequest;
import com.teamhub.teamhub.entity.Player;
import com.teamhub.teamhub.entity.User;
import com.teamhub.teamhub.mapper.PlayerMapper;
import com.teamhub.teamhub.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PlayerMapper playerMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Map<String, Object> register(RegisterRequest req) {
        // 检查用户名是否已存在
        if (userMapper.selectCount(new QueryWrapper<User>().eq("username", req.getUsername())) > 0) {
            throw new RuntimeException("用户名已存在");
        }

        // 创建用户
        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole("MEMBER");
        userMapper.insert(user);

        // 创建球员档案
        Player player = new Player();
        player.setUserId(user.getId());
        player.setName(req.getName());
        player.setEntryYear(req.getEntryYear());
        player.setJerseyNumber(req.getJerseyNumber());
        player.setPosition(req.getPosition());
        player.setStatus("ACTIVE");
        playerMapper.insert(player);

        Map<String, Object> result = new HashMap<>();
        result.put("message", "注册成功");
        return result;
    }

    public Map<String, Object> login(LoginRequest req) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("username", req.getUsername()));
        if (user == null || !passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 简单返回用户信息（后续加JWT）
        Map<String, Object> result = new HashMap<>();
        result.put("id", user.getId());
        result.put("username", user.getUsername());
        result.put("role", user.getRole());
        return result;
    }
}