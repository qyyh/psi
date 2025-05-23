package io.finer.erp.lhStock.service;

import io.finer.erp.lhStock.entity.LhStockCheckDetail;
import io.finer.erp.lhStock.entity.LhStockCheck;
import com.baomidou.mybatisplus.extension.service.IService;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * @Description: 盘点主表
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
public interface ILhStockCheckService extends IService<LhStockCheck> {

	/**
	 * 添加一对多
	 *
	 * @param lhStockCheck
	 * @param lhStockCheckDetailList
	 */
	public void saveMain(LhStockCheck lhStockCheck,List<LhStockCheckDetail> lhStockCheckDetailList) ;
	
	/**
	 * 修改一对多
	 *
   * @param lhStockCheck
   * @param lhStockCheckDetailList
	 */
	public void updateMain(LhStockCheck lhStockCheck,List<LhStockCheckDetail> lhStockCheckDetailList);
	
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
