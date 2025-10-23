package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.common.config.TokenUtils;
import com.example.mapper.*;
import com.example.entity.*;
import com.example.exception.CustomException;
import org.springframework.stereotype.Service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JieyueGuanliService {

    @Resource
    private JieyueGuanliMapper jieyueGuanliMapper;

    /**
     * 新增
     */
    public void add(JieyueGuanli jieyueGuanli) {
        jieyueGuanliMapper.insert(jieyueGuanli);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        jieyueGuanliMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            jieyueGuanliMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(JieyueGuanli jieyueGuanli) {
        jieyueGuanliMapper.updateById(jieyueGuanli);
    }

    /**
     * 根据ID查询
     */
    public JieyueGuanli selectById(Integer id) {
        return jieyueGuanliMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<JieyueGuanli> selectAll(JieyueGuanli jieyueGuanli) {
        return jieyueGuanliMapper.selectAll(jieyueGuanli);
    }

    /**
     * 分页查询
     */
    public PageInfo<JieyueGuanli> selectPage(JieyueGuanli jieyueGuanli, Integer pageNum, Integer pageSize) {
		Account currentUser = TokenUtils.getCurrentUser();
		if ("student".equals(currentUser.getRole())) {
			jieyueGuanli.setStudentId(currentUser.getId());
		}

        PageHelper.startPage(pageNum, pageSize);
        List<JieyueGuanli> list = this.selectAll(jieyueGuanli);

        return PageInfo.of(list);
    }

}