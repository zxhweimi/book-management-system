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
*  描述：图书信息相关接口
*/
@RestController
@RequestMapping("/bookXinxi")
public class BookXinxiController {

    @Resource
    BookXinxiService bookXinxiService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody BookXinxi bookXinxi) {

        bookXinxiService.add(bookXinxi);
        return Result.success();
    }

    /**
     * 删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        bookXinxiService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        bookXinxiService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 更新
     */
    @PutMapping("/update")
    public Result update(@RequestBody BookXinxi bookXinxi) {

        bookXinxiService.updateById(bookXinxi);
        return Result.success();
    }

    /**
     * 查询单个
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        BookXinxi bookXinxi = bookXinxiService.selectById(id);
        return Result.success(bookXinxi);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(BookXinxi bookXinxi) {
        List<BookXinxi> list = bookXinxiService.selectAll(bookXinxi);
        return Result.success(list);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectPage")
    public Result selectPage(
            BookXinxi bookXinxi,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<BookXinxi> pageInfo = bookXinxiService.selectPage(bookXinxi, pageNum, pageSize);
        return Result.success(pageInfo);
    }

	/**
	 * 描述：批量删除
	 */
	@PutMapping("/batchDel")
	public Result deleteBatch(@RequestBody List<Integer> list) {
		for (Integer id : list) {
			bookXinxiService.deleteById(id);
		}
		return Result.success();
	}

	/**
	 * 描述：批量导出到excel
	 */
	@GetMapping("/export")
	public void export(HttpServletResponse response) throws IOException {
		List<BookXinxi> all = bookXinxiService.selectAll(new BookXinxi());
		List<Map<String, Object>> list = new ArrayList<>(all.size());
		if (CollectionUtil.isEmpty(all)) {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("图书名称", null);
			row.put("图书价格", null);
			row.put("ISBN号", null);
			row.put("图书作者", null);
			row.put("出版社", null);
			row.put("剩余数量", null);
			row.put("所属分类", null);
			row.put("所属分类", null);
			list.add(row);
		} else {
			for (BookXinxi bookXinxi : all) {
				Map<String, Object> row = new LinkedHashMap<>();
				row.put("图书名称", bookXinxi.getBookMingcheng());
				row.put("图书价格", bookXinxi.getBookJiage());
				row.put("ISBN号", bookXinxi.getIsbnHao());
				row.put("图书作者", bookXinxi.getBookZuozhe());
				row.put("出版社", bookXinxi.getBookChubanshe());
				row.put("剩余数量", bookXinxi.getBookShengyushuliang());
				row.put("所属分类", bookXinxi.getBookSuoshufenlei());
				row.put("所属分类", bookXinxi.getSsfl());
				list.add(row);
			}
		}
		ExcelWriter writer = ExcelUtil.getWriter(true);
		writer.write(list, true);
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
		response.setHeader("Content-Disposition","attachment;filename=bookXinxiInfoExcel.xlsx");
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
		List<BookXinxi> infoList = ExcelUtil.getReader(file.getInputStream()).readAll(BookXinxi.class);
		if (!CollectionUtil.isEmpty(infoList)) {
			for (BookXinxi info : infoList) {
				try {
					bookXinxiService.add(info);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return Result.success();
	}

}
