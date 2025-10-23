package com.example.controller;

import com.example.common.config.TokenUtils;
import cn.hutool.core.collection.CollectionUtil;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.example.common.Result;
import com.example.common.enums.ResultCodeEnum;
import com.example.entity.*;
import com.example.service.*;
import com.example.exception.CustomException;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.*;

import java.util.List;

/**
*  描述：借阅管理相关接口
*/
@RestController
@RequestMapping("/jieyueGuanli")
public class JieyueGuanliController {

    @Resource
    JieyueGuanliService jieyueGuanliService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody JieyueGuanli jieyueGuanli) {
		Account currentUser = TokenUtils.getCurrentUser();
		if (ObjectUtil.isEmpty(currentUser)) {
			throw new CustomException(ResultCodeEnum.USER_NOT_LOGIN);
		}
		if ("student".equals(currentUser.getRole())) {
			jieyueGuanli.setStudentId(currentUser.getId());
		}

        jieyueGuanliService.add(jieyueGuanli);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        jieyueGuanliService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        jieyueGuanliService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 更新
     */
    @PutMapping("/update")
    public Result update(@RequestBody JieyueGuanli jieyueGuanli) {

        jieyueGuanliService.updateById(jieyueGuanli);
        return Result.success();
    }

    /**
     * 查询单个
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        JieyueGuanli jieyueGuanli = jieyueGuanliService.selectById(id);
        return Result.success(jieyueGuanli);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(JieyueGuanli jieyueGuanli) {
        List<JieyueGuanli> list = jieyueGuanliService.selectAll(jieyueGuanli);
        return Result.success(list);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectPage")
    public Result selectPage(
            JieyueGuanli jieyueGuanli,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<JieyueGuanli> pageInfo = jieyueGuanliService.selectPage(jieyueGuanli, pageNum, pageSize);
        return Result.success(pageInfo);
    }

	/**
	 * 描述：批量删除
	 */
	@PutMapping("/batchDel")
	public Result deleteBatch(@RequestBody List<Integer> list) {
		for (Integer id : list) {
			jieyueGuanliService.deleteById(id);
		}
		return Result.success();
	}

	/**
	 * 描述：批量导出到excel
	 */
	@GetMapping("/export")
	public void export(HttpServletResponse response) throws IOException {
		List<JieyueGuanli> all = jieyueGuanliService.selectAll(new JieyueGuanli());
		List<Map<String, Object>> list = new ArrayList<>(all.size());
		if (CollectionUtil.isEmpty(all)) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("借阅用户", null);
			row.put("借阅书籍", null);
			row.put("借阅时间", null);
			row.put("归还时间", null);
			row.put("借阅状态", null);
			row.put("借阅学生姓名", null);
			list.add(row);
		} else {
			for (JieyueGuanli jieyueGuanli : all) {
				Map<String, Object> row = new LinkedHashMap<>();
				row.put("借阅用户", jieyueGuanli.getUserJieyue());
				row.put("借阅书籍", jieyueGuanli.getBookJieyue());
				row.put("借阅时间", jieyueGuanli.getTimeJieyue());
				row.put("归还时间", jieyueGuanli.getTimeGuihuan());
				row.put("借阅状态", jieyueGuanli.getZhuangtaiJieyue());
				row.put("借阅学生姓名", jieyueGuanli.getStudentJieyue());
				list.add(row);
			}
		}
		ExcelWriter writer = ExcelUtil.getWriter(true);
		writer.write(list, true);
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
		response.setHeader("Content-Disposition","attachment;filename=jieyueGuanliInfoExcel.xlsx");
		ServletOutputStream out = response.getOutputStream();
		writer.flush(out, true);
		writer.close();
		IoUtil.close(System.out);
	}

	/**
	 * 描述：通过excel批量导入
	 */
	@PostMapping("/upload")
	public Result upload(MultipartFile file) throws IOException {
		List<JieyueGuanli> infoList = ExcelUtil.getReader(file.getInputStream()).readAll(JieyueGuanli.class);
		if (!CollectionUtil.isEmpty(infoList)) {
			for (JieyueGuanli info : infoList) {
				try {
					jieyueGuanliService.add(info);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return Result.success();
	}

}
