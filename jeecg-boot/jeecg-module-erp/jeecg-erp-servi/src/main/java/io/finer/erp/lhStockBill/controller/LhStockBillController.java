package io.finer.erp.lhStockBill.controller;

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
import io.finer.erp.lhStockBill.entity.LhStockBillDetail;
import io.finer.erp.lhStockBill.entity.LhStockBill;
import io.finer.erp.lhStockBill.vo.LhStockBillPage;
import io.finer.erp.lhStockBill.service.ILhStockBillService;
import io.finer.erp.lhStockBill.service.ILhStockBillDetailService;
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
 * @Description: 报货/出货单
 * @Author: jeecg-boot
 * @Date:   2025-05-23
 * @Version: V1.0
 */
@Api(tags="报货/出货单")
@RestController
@RequestMapping("/lhStockBill/lhStockBill")
@Slf4j
public class LhStockBillController {
	@Autowired
	private ILhStockBillService lhStockBillService;
	@Autowired
	private ILhStockBillDetailService lhStockBillDetailService;
	
	/**
	 * 分页列表查询
	 *
	 * @param lhStockBill
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "报货/出货单-分页列表查询")
	@ApiOperation(value="报货/出货单-分页列表查询", notes="报货/出货单-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<LhStockBill>> queryPageList(LhStockBill lhStockBill,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
		QueryWrapper<LhStockBill> queryWrapper = QueryGenerator.initQueryWrapper(lhStockBill, req.getParameterMap());
		Page<LhStockBill> page = new Page<LhStockBill>(pageNo, pageSize);
		IPage<LhStockBill> pageList = lhStockBillService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param lhStockBillPage
	 * @return
	 */
	@AutoLog(value = "报货/出货单-添加")
	@ApiOperation(value="报货/出货单-添加", notes="报货/出货单-添加")
    //@RequiresPermissions("io.finer.erp:lh_stock_bill:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody LhStockBillPage lhStockBillPage) {
		LhStockBill lhStockBill = new LhStockBill();
		BeanUtils.copyProperties(lhStockBillPage, lhStockBill);
		lhStockBillService.saveMain(lhStockBill, lhStockBillPage.getLhStockBillDetailList());
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param lhStockBillPage
	 * @return
	 */
	@AutoLog(value = "报货/出货单-编辑")
	@ApiOperation(value="报货/出货单-编辑", notes="报货/出货单-编辑")
    //@RequiresPermissions("io.finer.erp:lh_stock_bill:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody LhStockBillPage lhStockBillPage) {
		LhStockBill lhStockBill = new LhStockBill();
		BeanUtils.copyProperties(lhStockBillPage, lhStockBill);
		LhStockBill lhStockBillEntity = lhStockBillService.getById(lhStockBill.getId());
		if(lhStockBillEntity==null) {
			return Result.error("未找到对应数据");
		}
		lhStockBillService.updateMain(lhStockBill, lhStockBillPage.getLhStockBillDetailList());
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "报货/出货单-通过id删除")
	@ApiOperation(value="报货/出货单-通过id删除", notes="报货/出货单-通过id删除")
    //@RequiresPermissions("io.finer.erp:lh_stock_bill:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		lhStockBillService.delMain(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "报货/出货单-批量删除")
	@ApiOperation(value="报货/出货单-批量删除", notes="报货/出货单-批量删除")
    //@RequiresPermissions("io.finer.erp:lh_stock_bill:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.lhStockBillService.delBatchMain(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "报货/出货单-通过id查询")
	@ApiOperation(value="报货/出货单-通过id查询", notes="报货/出货单-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<LhStockBill> queryById(@RequestParam(name="id",required=true) String id) {
		LhStockBill lhStockBill = lhStockBillService.getById(id);
		if(lhStockBill==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(lhStockBill);

	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "表单明细通过主表ID查询")
	@ApiOperation(value="表单明细主表ID查询", notes="表单明细-通主表ID查询")
	@GetMapping(value = "/queryLhStockBillDetailByMainId")
	public Result<List<LhStockBillDetail>> queryLhStockBillDetailListByMainId(@RequestParam(name="id",required=true) String id) {
		List<LhStockBillDetail> lhStockBillDetailList = lhStockBillDetailService.selectByMainId(id);
		return Result.OK(lhStockBillDetailList);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param lhStockBill
    */
    //@RequiresPermissions("io.finer.erp:lh_stock_bill:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, LhStockBill lhStockBill) {
      // Step.1 组装查询条件查询数据
      QueryWrapper<LhStockBill> queryWrapper = QueryGenerator.initQueryWrapper(lhStockBill, request.getParameterMap());
      LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();

      //配置选中数据查询条件
      String selections = request.getParameter("selections");
      if(oConvertUtils.isNotEmpty(selections)) {
         List<String> selectionList = Arrays.asList(selections.split(","));
         queryWrapper.in("id",selectionList);
      }
      //Step.2 获取导出数据
      List<LhStockBill> lhStockBillList = lhStockBillService.list(queryWrapper);

      // Step.3 组装pageList
      List<LhStockBillPage> pageList = new ArrayList<LhStockBillPage>();
      for (LhStockBill main : lhStockBillList) {
          LhStockBillPage vo = new LhStockBillPage();
          BeanUtils.copyProperties(main, vo);
          List<LhStockBillDetail> lhStockBillDetailList = lhStockBillDetailService.selectByMainId(main.getId());
          vo.setLhStockBillDetailList(lhStockBillDetailList);
          pageList.add(vo);
      }

      // Step.4 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      mv.addObject(NormalExcelConstants.FILE_NAME, "报货/出货单列表");
      mv.addObject(NormalExcelConstants.CLASS, LhStockBillPage.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("报货/出货单数据", "导出人:"+sysUser.getRealname(), "报货/出货单"));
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
    //@RequiresPermissions("io.finer.erp:lh_stock_bill:importExcel")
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
              List<LhStockBillPage> list = ExcelImportUtil.importExcel(file.getInputStream(), LhStockBillPage.class, params);
              for (LhStockBillPage page : list) {
                  LhStockBill po = new LhStockBill();
                  BeanUtils.copyProperties(page, po);
                  lhStockBillService.saveMain(po, page.getLhStockBillDetailList());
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
