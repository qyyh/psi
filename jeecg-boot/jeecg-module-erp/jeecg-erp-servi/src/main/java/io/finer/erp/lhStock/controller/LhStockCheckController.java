package io.finer.erp.lhStock.controller;

import java.io.UnsupportedEncodingException;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.vo.LoginUser;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.util.oConvertUtils;
import io.finer.erp.lhStock.entity.LhStockCheckDetail;
import io.finer.erp.lhStock.entity.LhStockCheck;
import io.finer.erp.lhStock.vo.LhStockCheckPage;
import io.finer.erp.lhStock.service.ILhStockCheckService;
import io.finer.erp.lhStock.service.ILhStockCheckDetailService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.alibaba.fastjson.JSON;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.jeecg.common.aspect.annotation.AutoLog;

 /**
 * @Description: 盘点主表
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
@Api(tags="盘点主表")
@RestController
@RequestMapping("/lhStock/lhStockCheck")
@Slf4j
public class LhStockCheckController {
	@Autowired
	private ILhStockCheckService lhStockCheckService;
	@Autowired
	private ILhStockCheckDetailService lhStockCheckDetailService;
	
	/**
	 * 分页列表查询
	 *
	 * @param lhStockCheck
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "盘点主表-分页列表查询")
	@ApiOperation(value="盘点主表-分页列表查询", notes="盘点主表-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<LhStockCheck>> queryPageList(LhStockCheck lhStockCheck,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<LhStockCheck> queryWrapper = QueryGenerator.initQueryWrapper(lhStockCheck, req.getParameterMap());
		Page<LhStockCheck> page = new Page<LhStockCheck>(pageNo, pageSize);
		IPage<LhStockCheck> pageList = lhStockCheckService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param lhStockCheckPage
	 * @return
	 */
	@AutoLog(value = "盘点主表-添加")
	@ApiOperation(value="盘点主表-添加", notes="盘点主表-添加")
    //@RequiresPermissions("io.finer.erp:lh_stock_check:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody LhStockCheckPage lhStockCheckPage) {
		LhStockCheck lhStockCheck = new LhStockCheck();
		BeanUtils.copyProperties(lhStockCheckPage, lhStockCheck);
		lhStockCheckService.saveMain(lhStockCheck, lhStockCheckPage.getLhStockCheckDetailList());
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param lhStockCheckPage
	 * @return
	 */
	@AutoLog(value = "盘点主表-编辑")
	@ApiOperation(value="盘点主表-编辑", notes="盘点主表-编辑")
    //@RequiresPermissions("io.finer.erp:lh_stock_check:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody LhStockCheckPage lhStockCheckPage) {
		LhStockCheck lhStockCheck = new LhStockCheck();
		BeanUtils.copyProperties(lhStockCheckPage, lhStockCheck);
		LhStockCheck lhStockCheckEntity = lhStockCheckService.getById(lhStockCheck.getId());
		if(lhStockCheckEntity==null) {
			return Result.error("未找到对应数据");
		}
		lhStockCheckService.updateMain(lhStockCheck, lhStockCheckPage.getLhStockCheckDetailList());
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "盘点主表-通过id删除")
	@ApiOperation(value="盘点主表-通过id删除", notes="盘点主表-通过id删除")
    //@RequiresPermissions("io.finer.erp:lh_stock_check:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		lhStockCheckService.delMain(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "盘点主表-批量删除")
	@ApiOperation(value="盘点主表-批量删除", notes="盘点主表-批量删除")
    //@RequiresPermissions("io.finer.erp:lh_stock_check:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.lhStockCheckService.delBatchMain(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "盘点主表-通过id查询")
	@ApiOperation(value="盘点主表-通过id查询", notes="盘点主表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<LhStockCheck> queryById(@RequestParam(name="id",required=true) String id) {
		LhStockCheck lhStockCheck = lhStockCheckService.getById(id);
		if(lhStockCheck==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(lhStockCheck);

	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "盘点明细通过主表ID查询")
	@ApiOperation(value="盘点明细主表ID查询", notes="盘点明细-通主表ID查询")
	@GetMapping(value = "/queryLhStockCheckDetailByMainId")
	public Result<List<LhStockCheckDetail>> queryLhStockCheckDetailListByMainId(@RequestParam(name="id",required=true) String id) {
		List<LhStockCheckDetail> lhStockCheckDetailList = lhStockCheckDetailService.selectByMainId(id);
		return Result.OK(lhStockCheckDetailList);
	}

	 /**
	  * 通过id查询
	  *
	  * @param checkCategory
	  * @return
	  */
	 //@AutoLog(value = "盘点明细通过主表ID查询")
	 @ApiOperation(value="盘点明细主表ID查询", notes="盘点明细-通主表ID查询")
	 @GetMapping(value = "/queryLhStockCheckDetailByMaterCategoryId")
	 public Result<List<LhStockCheckDetail>> queryLhStockCheckDetailByMaterCategoryId(@RequestParam(name="checkCategory",required=true) String checkCategory,@RequestParam(name="orgCode",required=true) String orgCode) {
			 LambdaQueryWrapper<LhStockCheck> queryWrapper = new LambdaQueryWrapper<>();
			 queryWrapper.eq(LhStockCheck::getCheckCategory, checkCategory);
			 queryWrapper.eq(LhStockCheck::getOrgCode, orgCode);
			 queryWrapper.orderByDesc(LhStockCheck::getCheckTime);
		     queryWrapper.last("limit 1");
			 LhStockCheck lhStockCheck = lhStockCheckService.getOne(queryWrapper);
			 List<LhStockCheckDetail> lhStockCheckDetailList = new ArrayList<>();
			 if (lhStockCheck != null) {
				 lhStockCheckDetailList = lhStockCheckDetailService.selectByMainId(lhStockCheck.getId());
				 for (LhStockCheckDetail lhStockCheckDetail : lhStockCheckDetailList) {
					 lhStockCheckDetail.setId(null);
					 lhStockCheckDetail.setMaterId(null);
					 lhStockCheckDetail.setPreQty(lhStockCheckDetail.getQty());
					 lhStockCheckDetail.setQty(null);
				 }
			 }
			 return Result.OK(lhStockCheckDetailList);
	 }

    /**
    * 导出excel
    *
    * @param request
    * @param lhStockCheck
    */
    //@RequiresPermissions("io.finer.erp:lh_stock_check:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, LhStockCheck lhStockCheck) {
      // Step.1 组装查询条件查询数据
      QueryWrapper<LhStockCheck> queryWrapper = QueryGenerator.initQueryWrapper(lhStockCheck, request.getParameterMap());
      LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();

      //配置选中数据查询条件
      String selections = request.getParameter("selections");
      if(oConvertUtils.isNotEmpty(selections)) {
         List<String> selectionList = Arrays.asList(selections.split(","));
         queryWrapper.in("id",selectionList);
      }
      //Step.2 获取导出数据
      List<LhStockCheck> lhStockCheckList = lhStockCheckService.list(queryWrapper);

      // Step.3 组装pageList
      List<LhStockCheckPage> pageList = new ArrayList<LhStockCheckPage>();
      for (LhStockCheck main : lhStockCheckList) {
          LhStockCheckPage vo = new LhStockCheckPage();
          BeanUtils.copyProperties(main, vo);
          List<LhStockCheckDetail> lhStockCheckDetailList = lhStockCheckDetailService.selectByMainId(main.getId());
          vo.setLhStockCheckDetailList(lhStockCheckDetailList);
          pageList.add(vo);
      }

      // Step.4 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      mv.addObject(NormalExcelConstants.FILE_NAME, "盘点主表列表");
      mv.addObject(NormalExcelConstants.CLASS, LhStockCheckPage.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("盘点主表数据", "导出人:"+sysUser.getRealname(), "盘点主表"));
      mv.addObject(NormalExcelConstants.DATA_LIST, pageList);
      return mv;
    }

    /**
    * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    //@RequiresPermissions("io.finer.erp:lh_stock_check:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
      MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
      Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
      for (Map.Entry<String, MultipartFile> entity : fileMap.entrySet()) {
          // 获取上传文件对象
          MultipartFile file = entity.getValue();
          ImportParams params = new ImportParams();
          params.setTitleRows(2);
          params.setHeadRows(1);
          params.setNeedSave(true);
          try {
              List<LhStockCheckPage> list = ExcelImportUtil.importExcel(file.getInputStream(), LhStockCheckPage.class, params);
              for (LhStockCheckPage page : list) {
                  LhStockCheck po = new LhStockCheck();
                  BeanUtils.copyProperties(page, po);
                  lhStockCheckService.saveMain(po, page.getLhStockCheckDetailList());
              }
              return Result.OK("文件导入成功！数据行数:" + list.size());
          } catch (Exception e) {
              log.error(e.getMessage(),e);
              return Result.error("文件导入失败:"+e.getMessage());
          } finally {
              try {
                  file.getInputStream().close();
              } catch (IOException e) {
                  e.printStackTrace();
              }
          }
      }
      return Result.OK("文件导入失败！");
    }

}
