package com.example.entity;

import cn.hutool.core.annotation.Alias;
import java.util.List;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 借阅管理
 */
@Data
@TableName("jieyue_guanli")
public class JieyueGuanli  {

    /** id */
    @TableId(type = IdType.AUTO)
    private Integer id;
	/** 借阅用户 */
	@Alias("借阅用户")
	private String userJieyue;
	/** 借阅书籍 */
	@Alias("借阅书籍")
	private String bookJieyue;
	/** 借阅时间 */
	@Alias("借阅时间")
	private String timeJieyue;
	/** 归还时间 */
	@Alias("归还时间")
	private String timeGuihuan;
	/** 借阅状态 */
	@Alias("借阅状态")
	private String zhuangtaiJieyue;
	/** 借阅学生姓名 */
	@TableField(exist = false)
	private String studentJieyue;
	/** 学生Id */
	private Integer studentId;



}
