package com.example.entity;

import cn.hutool.core.annotation.Alias;
import java.util.List;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 图书分类
 */
@Data
@TableName("book_fenlei")
public class BookFenlei  {

    /** id */
    @TableId(type = IdType.AUTO)
    private Integer id;
	/** 图书类型名称 */
	@Alias("图书类型名称")
	private String bookLeixing;



}
