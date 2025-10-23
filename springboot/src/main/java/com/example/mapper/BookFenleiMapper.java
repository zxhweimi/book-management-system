package com.example.mapper;

import com.example.entity.*;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;

public interface BookFenleiMapper extends BaseMapper<BookFenlei> {

    /**
      * 查询所有
    */
    List<BookFenlei> selectAll(BookFenlei bookFenlei);

    /**
      * 根据ID查询
    */
    BookFenlei selectById(Integer id);

    /**
      * 删除
    */
    int deleteById(Integer id);



}