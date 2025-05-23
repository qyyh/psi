package io.finer.erp.lhStock.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.finer.erp.lhStock.entity.LhStock;
import io.finer.erp.lhStock.entity.LhStockCheck;
import io.finer.erp.lhStock.entity.LhStockCheckDetail;
import io.finer.erp.lhStock.mapper.LhStockCheckDetailMapper;
import io.finer.erp.lhStock.mapper.LhStockCheckMapper;
import io.finer.erp.lhStock.mapper.LhStockMapper;
import io.finer.erp.lhStock.service.ILhStockCheckService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import java.io.Serializable;
import java.util.List;
import java.util.Collection;

/**
 * @Description: 盘点主表
 * @Author: jeecg-boot
 * @Date:   2025-05-16
 * @Version: V1.0
 */
@Service
public class LhStockCheckServiceImpl extends ServiceImpl<LhStockCheckMapper, LhStockCheck> implements ILhStockCheckService {

	@Autowired
	private LhStockCheckMapper lhStockCheckMapper;
	@Autowired
	private LhStockCheckDetailMapper lhStockCheckDetailMapper;
	@Autowired
	private LhStockMapper lhStockMapper;

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveMain(LhStockCheck lhStockCheck, List<LhStockCheckDetail> lhStockCheckDetailList) {
		lhStockCheckMapper.insert(lhStockCheck);
		if(lhStockCheckDetailList!=null && lhStockCheckDetailList.size()>0) {
			for(LhStockCheckDetail entity:lhStockCheckDetailList) {
				//外键设置
				entity.setMaterId(lhStockCheck.getId());
				entity.setOrgCode(lhStockCheck.getOrgCode());
				entity.setMaterCategoryId(lhStockCheck.getCheckCategory());
				lhStockCheckDetailMapper.insert(entity);
				LambdaQueryWrapper<LhStock> queryWrapper = new LambdaQueryWrapper<>();
				queryWrapper.eq(LhStock::getOrgCode, lhStockCheck.getOrgCode());
				queryWrapper.eq(LhStock::getMaterialId, entity.getMaterialId());
				queryWrapper.orderByDesc(LhStock::getCheckTime);
				queryWrapper.last("limit 1");
				LhStock lhStock = lhStockMapper.selectOne(queryWrapper);
				if (lhStock != null){
					// 存在库存
					lhStock.setChecker(lhStockCheck.getChecker());
					lhStock.setCheckTime(lhStockCheck.getCheckTime());
					lhStock.setQty(entity.getQty());
					lhStock.setUnitId(entity.getUnitId());
					lhStockMapper.updateById(lhStock);
				}else {
					lhStock = new LhStock();
					lhStock.setChecker(lhStockCheck.getChecker());
					lhStock.setCheckTime(lhStockCheck.getCheckTime());
					lhStock.setQty(entity.getQty());
					lhStock.setUnitId(entity.getUnitId());
					lhStock.setOrgCode(entity.getOrgCode());
					lhStock.setMaterCategoryId(entity.getMaterCategoryId());
					lhStock.setMaterialId(entity.getMaterialId());
					lhStockMapper.insert(lhStock);
				}
			}
		}



	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void updateMain(LhStockCheck lhStockCheck,List<LhStockCheckDetail> lhStockCheckDetailList) {
		lhStockCheckMapper.updateById(lhStockCheck);
		
		//1.先删除子表数据
		lhStockCheckDetailMapper.deleteByMainId(lhStockCheck.getId());
		
		//2.子表数据重新插入
		if(lhStockCheckDetailList!=null && lhStockCheckDetailList.size()>0) {
			for(LhStockCheckDetail entity:lhStockCheckDetailList) {
				//外键设置
				entity.setMaterId(lhStockCheck.getId());
				lhStockCheckDetailMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delMain(String id) {
		lhStockCheckDetailMapper.deleteByMainId(id);
		lhStockCheckMapper.deleteById(id);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delBatchMain(Collection<? extends Serializable> idList) {
		for(Serializable id:idList) {
			lhStockCheckDetailMapper.deleteByMainId(id.toString());
			lhStockCheckMapper.deleteById(id);
		}
	}
	
}
