package io.finer.erp.lhStockBill.mapper;

import java.util.List;
import io.finer.erp.lhStockBill.entity.LhStockBillDetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: 表单明细
 * @Author: jeecg-boot
 * @Date:   2025-05-23
 * @Version: V1.0
 */
public interface LhStockBillDetailMapper extends BaseMapper<LhStockBillDetail> {

	/**
	 * 通过主表id删除子表数据
	 *
	 * @param mainId 主表id
	 * @return boolean
	 */
	public boolean deleteByMainId(@Param("mainId") String mainId);

  /**
   * 通过主表id查询子表数据
   *
   * @param mainId 主表id
   * @return List<LhStockBillDetail>
   */
	public List<LhStockBillDetail> selectByMainId(@Param("mainId") String mainId);
}
