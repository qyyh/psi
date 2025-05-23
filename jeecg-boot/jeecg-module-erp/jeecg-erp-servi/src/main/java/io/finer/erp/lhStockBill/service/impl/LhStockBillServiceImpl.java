package io.finer.erp.lhStockBill.service.impl;

import io.finer.erp.lhStockBill.entity.LhStockBill;
import io.finer.erp.lhStockBill.entity.LhStockBillDetail;
import io.finer.erp.lhStockBill.mapper.LhStockBillDetailMapper;
import io.finer.erp.lhStockBill.mapper.LhStockBillMapper;
import io.finer.erp.lhStockBill.service.ILhStockBillService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import java.io.Serializable;
import java.util.List;
import java.util.Collection;

/**
 * @Description: 报货/出货单
 * @Author: jeecg-boot
 * @Date:   2025-05-23
 * @Version: V1.0
 */
@Service
public class LhStockBillServiceImpl extends ServiceImpl<LhStockBillMapper, LhStockBill> implements ILhStockBillService {

	@Autowired
	private LhStockBillMapper lhStockBillMapper;
	@Autowired
	private LhStockBillDetailMapper lhStockBillDetailMapper;
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveMain(LhStockBill lhStockBill, List<LhStockBillDetail> lhStockBillDetailList) {
		lhStockBillMapper.insert(lhStockBill);
		if(lhStockBillDetailList!=null && lhStockBillDetailList.size()>0) {
			for(LhStockBillDetail entity:lhStockBillDetailList) {
				//外键设置
				entity.setMaterId(lhStockBill.getId());
				entity.setOrgCode(lhStockBill.getOrgCode());
				entity.setMaterCategoryId(lhStockBill.getMaterCategoryId());
				lhStockBillDetailMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void updateMain(LhStockBill lhStockBill,List<LhStockBillDetail> lhStockBillDetailList) {
		lhStockBillMapper.updateById(lhStockBill);
		
		//1.先删除子表数据
		lhStockBillDetailMapper.deleteByMainId(lhStockBill.getId());
		
		//2.子表数据重新插入
		if(lhStockBillDetailList!=null && lhStockBillDetailList.size()>0) {
			for(LhStockBillDetail entity:lhStockBillDetailList) {
				//外键设置
				entity.setMaterId(lhStockBill.getId());
				lhStockBillDetailMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delMain(String id) {
		lhStockBillDetailMapper.deleteByMainId(id);
		lhStockBillMapper.deleteById(id);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delBatchMain(Collection<? extends Serializable> idList) {
		for(Serializable id:idList) {
			lhStockBillDetailMapper.deleteByMainId(id.toString());
			lhStockBillMapper.deleteById(id);
		}
	}
	
}
