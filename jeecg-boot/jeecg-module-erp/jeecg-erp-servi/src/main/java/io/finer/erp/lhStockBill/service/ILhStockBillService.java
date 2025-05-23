package io.finer.erp.lhStockBill.service;

import io.finer.erp.lhStockBill.entity.LhStockBillDetail;
import io.finer.erp.lhStockBill.entity.LhStockBill;
import com.baomidou.mybatisplus.extension.service.IService;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * @Description: 报货/出货单
 * @Author: jeecg-boot
 * @Date:   2025-05-23
 * @Version: V1.0
 */
public interface ILhStockBillService extends IService<LhStockBill> {

	/**
	 * 添加一对多
	 *
	 * @param lhStockBill
	 * @param lhStockBillDetailList
	 */
	public void saveMain(LhStockBill lhStockBill,List<LhStockBillDetail> lhStockBillDetailList) ;
	
	/**
	 * 修改一对多
	 *
   * @param lhStockBill
   * @param lhStockBillDetailList
	 */
	public void updateMain(LhStockBill lhStockBill,List<LhStockBillDetail> lhStockBillDetailList);
	
	/**
	 * 删除一对多
	 *
	 * @param id
	 */
	public void delMain (String id);
	
	/**
	 * 批量删除一对多
	 *
	 * @param idList
	 */
	public void delBatchMain (Collection<? extends Serializable> idList);
	
}
