package io.finer.erp.lhStockBill.service.impl;

import io.finer.erp.lhStockBill.entity.LhStockBillDetail;
import io.finer.erp.lhStockBill.mapper.LhStockBillDetailMapper;
import io.finer.erp.lhStockBill.service.ILhStockBillDetailService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: 表单明细
 * @Author: jeecg-boot
 * @Date:   2025-05-23
 * @Version: V1.0
 */
@Service
public class LhStockBillDetailServiceImpl extends ServiceImpl<LhStockBillDetailMapper, LhStockBillDetail> implements ILhStockBillDetailService {
	
	@Autowired
	private LhStockBillDetailMapper lhStockBillDetailMapper;
	
	@Override
	public List<LhStockBillDetail> selectByMainId(String mainId) {
		return lhStockBillDetailMapper.selectByMainId(mainId);
	}
}
