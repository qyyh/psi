package io.finer.erp.lhStock.mapper;

import java.util.List;
import io.finer.erp.lhStock.entity.LhStockCheckDetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: 物料明细
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
public interface LhStockCheckDetailMapper extends BaseMapper<LhStockCheckDetail> {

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
   * @return List<LhStockCheckDetail>
   */
	public List<LhStockCheckDetail> selectByMainId(@Param("mainId") String mainId);
}
