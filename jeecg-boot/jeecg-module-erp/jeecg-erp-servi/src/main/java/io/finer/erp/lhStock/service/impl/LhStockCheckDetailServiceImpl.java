package io.finer.erp.lhStock.service.impl;

import io.finer.erp.lhStock.entity.LhStockCheckDetail;
import io.finer.erp.lhStock.mapper.LhStockCheckDetailMapper;
import io.finer.erp.lhStock.service.ILhStockCheckDetailService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: 盘点明细
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
@Service
public class LhStockCheckDetailServiceImpl extends ServiceImpl<LhStockCheckDetailMapper, LhStockCheckDetail> implements ILhStockCheckDetailService {
	
	@Autowired
	private LhStockCheckDetailMapper lhStockCheckDetailMapper;
	
	@Override
	public List<LhStockCheckDetail> selectByMainId(String mainId) {
		return lhStockCheckDetailMapper.selectByMainId(mainId);
	}

}
