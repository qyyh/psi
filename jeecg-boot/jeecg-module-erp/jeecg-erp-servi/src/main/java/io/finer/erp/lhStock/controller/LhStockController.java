package io.finer.erp.lhStock.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import io.finer.erp.lhStock.entity.LhStock;
import io.finer.erp.lhStock.service.ILhStockService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.jeecg.common.aspect.annotation.AutoLog;

 /**
 * @Description: 实时库存
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
@Api(tags="实时库存")
@RestController
@RequestMapping("/lhStock/lhStock")
@Slf4j
public class LhStockController extends JeecgController<LhStock, ILhStockService> {
	@Autowired
	private ILhStockService lhStockService;
	
	/**
	 * 分页列表查询
	 *
	 * @param lhStock
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "实时库存-分页列表查询")
	@ApiOperation(value="实时库存-分页列表查询", notes="实时库存-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<LhStock>> queryPageList(LhStock lhStock,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<LhStock> queryWrapper = QueryGenerator.initQueryWrapper(lhStock, req.getParameterMap());
		Page<LhStock> page = new Page<LhStock>(pageNo, pageSize);
		IPage<LhStock> pageList = lhStockService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param lhStock
	 * @return
	 */
	@AutoLog(value = "实时库存-添加")
	@ApiOperation(value="实时库存-添加", notes="实时库存-添加")
	//@RequiresPermissions("io.finer.erp:lh_stock:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody LhStock lhStock) {
		lhStockService.save(lhStock);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param lhStock
	 * @return
	 */
	@AutoLog(value = "实时库存-编辑")
	@ApiOperation(value="实时库存-编辑", notes="实时库存-编辑")
	//@RequiresPermissions("io.finer.erp:lh_stock:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody LhStock lhStock) {
		lhStockService.updateById(lhStock);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "实时库存-通过id删除")
	@ApiOperation(value="实时库存-通过id删除", notes="实时库存-通过id删除")
	//@RequiresPermissions("io.finer.erp:lh_stock:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		lhStockService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "实时库存-批量删除")
	@ApiOperation(value="实时库存-批量删除", notes="实时库存-批量删除")
	//@RequiresPermissions("io.finer.erp:lh_stock:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.lhStockService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "实时库存-通过id查询")
	@ApiOperation(value="实时库存-通过id查询", notes="实时库存-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<LhStock> queryById(@RequestParam(name="id",required=true) String id) {
		LhStock lhStock = lhStockService.getById(id);
		if(lhStock==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(lhStock);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param lhStock
    */
    //@RequiresPermissions("io.finer.erp:lh_stock:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, LhStock lhStock) {
        return super.exportXls(request, lhStock, LhStock.class, "实时库存");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("lh_stock:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, LhStock.class);
    }

}
