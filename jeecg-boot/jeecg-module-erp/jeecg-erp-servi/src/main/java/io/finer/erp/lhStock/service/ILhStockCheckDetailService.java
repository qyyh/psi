package io.finer.erp.lhStock.service;

import io.finer.erp.lhStock.entity.LhStockCheckDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: 盘点明细
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
public interface ILhStockCheckDetailService extends IService<LhStockCheckDetail> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<LhStockCheckDetail>
	 */
	public List<LhStockCheckDetail> selectByMainId(String mainId);
}
