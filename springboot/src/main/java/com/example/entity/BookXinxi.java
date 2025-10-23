package com.example.entity;

import cn.hutool.core.annotation.Alias;
import java.util.List;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 图书信息
 */
@Data
@TableName("book_xinxi")
public class BookXinxi  {

    /** id */
    @TableId(type = IdType.AUTO)
    private Integer id;
	/** 图书封面 */
	private String bookFengmian;
	/** 图书名称 */
	@Alias("图书名称")
	private String bookMingcheng;
	/** 图书价格 */
	@Alias("图书价格")
	private String bookJiage;
	/** ISBN号 */
	@Alias("ISBN号")
	private String isbnHao;
	/** 图书作者 */
	@Alias("图书作者")
	private String bookZuozhe;
	/** 出版社 */
	@Alias("出版社")
	private String bookChubanshe;
	/** 剩余数量 */
	@Alias("剩余数量")
	private Integer bookShengyushuliang;
	/** 所属分类 */
	@Alias("所属分类")
	private String bookSuoshufenlei;
	/** 所属分类 */
	@TableField(exist = false)
	private String ssfl;
	/** 图书分类Id */
	private Integer bookFenleiId;



}
