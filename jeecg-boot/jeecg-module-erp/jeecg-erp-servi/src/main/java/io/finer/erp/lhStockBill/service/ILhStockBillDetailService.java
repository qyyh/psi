package io.finer.erp.lhStockBill.service;

import io.finer.erp.lhStockBill.entity.LhStockBillDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: 表单明细
 * @Author: jeecg-boot
 * @Date:   2025-05-23
 * @Version: V1.0
 */
public interface ILhStockBillDetailService extends IService<LhStockBillDetail> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<LhStockBillDetail>
	 */
	public List<LhStockBillDetail> selectByMainId(String mainId);
}
