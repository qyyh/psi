package io.finer.erp.lhStock.vo;

import java.util.List;
import io.finer.erp.lhStock.entity.LhStockCheck;
import io.finer.erp.lhStock.entity.LhStockCheckDetail;
import lombok.Data;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecgframework.poi.excel.annotation.ExcelEntity;
import org.jeecgframework.poi.excel.annotation.ExcelCollection;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;
import org.jeecg.common.aspect.annotation.Dict;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * @Description: 盘点主表
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
@Data
@ApiModel(value="lh_stock_checkPage对象", description="盘点主表")
public class LhStockCheckPage {

	/**ID*/
	@ApiModelProperty(value = "ID")
    private String id;
	/**门店code*/
	@Excel(name = "门店code", width = 15)
	@ApiModelProperty(value = "门店code")
    private String orgCode;
	/**盘点类型*/
	@Excel(name = "盘点类型", width = 15)
	@ApiModelProperty(value = "盘点类型")
    private String checkCategory;
	/**盘点时间*/
	@Excel(name = "盘点时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@ApiModelProperty(value = "盘点时间")
    private Date checkTime;
	/**盘点人*/
	@Excel(name = "盘点人", width = 15)
	@ApiModelProperty(value = "盘点人")
    private String checker;
	/**创建人*/
	@ApiModelProperty(value = "创建人")
    private String createBy;
	/**创建时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@ApiModelProperty(value = "创建时间")
    private Date createTime;
	/**修改人*/
	@ApiModelProperty(value = "修改人")
    private String updateBy;
	/**修改时间*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@ApiModelProperty(value = "修改时间")
    private Date updateTime;

	@ExcelCollection(name="盘点明细")
	@ApiModelProperty(value = "盘点明细")
	private List<LhStockCheckDetail> lhStockCheckDetailList;

}
