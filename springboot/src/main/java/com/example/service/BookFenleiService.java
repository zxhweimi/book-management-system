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
public class BookFenleiService {

    @Resource
    private BookFenleiMapper bookFenleiMapper;

    /**
     * 新增
     */
    public void add(BookFenlei bookFenlei) {
        bookFenleiMapper.insert(bookFenlei);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        bookFenleiMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            bookFenleiMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(BookFenlei bookFenlei) {
        bookFenleiMapper.updateById(bookFenlei);
    }

    /**
     * 根据ID查询
     */
    public BookFenlei selectById(Integer id) {
        return bookFenleiMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<BookFenlei> selectAll(BookFenlei bookFenlei) {
        return bookFenleiMapper.selectAll(bookFenlei);
    }

    /**
     * 分页查询
     */
    public PageInfo<BookFenlei> selectPage(BookFenlei bookFenlei, Integer pageNum, Integer pageSize) {

        PageHelper.startPage(pageNum, pageSize);
        List<BookFenlei> list = this.selectAll(bookFenlei);

        return PageInfo.of(list);
    }

}