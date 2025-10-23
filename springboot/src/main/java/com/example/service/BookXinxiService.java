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
public class BookXinxiService {

    @Resource
    private BookXinxiMapper bookXinxiMapper;

    /**
     * 新增
     */
    public void add(BookXinxi bookXinxi) {
        bookXinxiMapper.insert(bookXinxi);
    }

    /**
     * 删除
     */
    public void deleteById(Integer id) {
        bookXinxiMapper.deleteById(id);
    }

    /**
     * 批量删除
     */
    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            bookXinxiMapper.deleteById(id);
        }
    }

    /**
     * 修改
     */
    public void updateById(BookXinxi bookXinxi) {
        bookXinxiMapper.updateById(bookXinxi);
    }

    /**
     * 根据ID查询
     */
    public BookXinxi selectById(Integer id) {
        return bookXinxiMapper.selectById(id);
    }

    /**
     * 查询所有
     */
    public List<BookXinxi> selectAll(BookXinxi bookXinxi) {
        return bookXinxiMapper.selectAll(bookXinxi);
    }

    /**
     * 分页查询
     */
    public PageInfo<BookXinxi> selectPage(BookXinxi bookXinxi, Integer pageNum, Integer pageSize) {

        PageHelper.startPage(pageNum, pageSize);
        List<BookXinxi> list = this.selectAll(bookXinxi);

        return PageInfo.of(list);
    }

}