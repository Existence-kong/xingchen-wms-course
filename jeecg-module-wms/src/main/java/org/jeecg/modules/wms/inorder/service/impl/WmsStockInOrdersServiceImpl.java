package org.jeecg.modules.wms.inorder.service.impl;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import org.jeecg.common.util.DateUtils;
import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.wms.config.WarehouseDictEnum;
import org.jeecg.modules.wms.inorder.entity.WmsStockInOrderItems;
import org.jeecg.modules.wms.inorder.entity.WmsStockInOrders;
import org.jeecg.modules.wms.inorder.mapper.WmsStockInOrderItemsMapper;
import org.jeecg.modules.wms.inorder.mapper.WmsStockInOrdersMapper;
import org.jeecg.modules.wms.inorder.service.IWmsStockInOrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 入库单主表
 * @Author: jeecg-boot
 * @Date:   2026-12-27
 * @Version: V1.0
 */
@Service
public class WmsStockInOrdersServiceImpl extends ServiceImpl<WmsStockInOrdersMapper, WmsStockInOrders> implements IWmsStockInOrdersService {

	@Autowired
	private RedisUtil redisUtil;
	@Autowired
	private WmsStockInOrdersMapper wmsStockInOrdersMapper;
	@Autowired
	private WmsStockInOrderItemsMapper wmsStockInOrderItemsMapper;

	/**
	 * 添加入库单
	 */
	@Override
	public void add(WmsStockInOrders wmsStockInOrders) {
		// 生成入库单单号
		String orderNumber = generateOrderNumber();
		wmsStockInOrders.setOrderNumber(orderNumber);
		// 默认状态为初始状态
		wmsStockInOrders.setStatus(WarehouseDictEnum.INBOUND_INITIAL.getCode());
		wmsStockInOrdersMapper.insert(wmsStockInOrders);
	}

	/**
	 * 生成入库单单号：ASN + yyyyMMdd + 4位当日递增流水
	 */
	@Override
	public String generateOrderNumber() {
		// 当前的时间戳 年月日
		String time = DateUtils.now().substring(0, 10).replace("-", "");
		// Redis key
		String key = "wms:asn_number" + time;

		long incr = redisUtil.incr(key, 1);
		if (incr == 1) {
			redisUtil.expire(key, 24 * 60 * 60 + 10);
		}
		// 将incr组成4位字符串
		String incrStr = String.format("%04d", incr);
		return "ASN" + time + incrStr;
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveMain(WmsStockInOrders wmsStockInOrders, List<WmsStockInOrderItems> wmsStockInOrderItemsList) {
		wmsStockInOrders.setOrderNumber(generateOrderNumber());
		wmsStockInOrders.setStatus(WarehouseDictEnum.INBOUND_INITIAL.getCode());
		wmsStockInOrdersMapper.insert(wmsStockInOrders);
		if (wmsStockInOrderItemsList != null && wmsStockInOrderItemsList.size() > 0) {
			for (WmsStockInOrderItems entity : wmsStockInOrderItemsList) {
				entity.setOrderId(wmsStockInOrders.getId());
				wmsStockInOrderItemsMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void updateMain(WmsStockInOrders wmsStockInOrders, List<WmsStockInOrderItems> wmsStockInOrderItemsList) {
		wmsStockInOrdersMapper.updateById(wmsStockInOrders);

		// 1. 先删除子表数据
		wmsStockInOrderItemsMapper.deleteByMainId(wmsStockInOrders.getId());

		// 2. 子表数据重新插入
		if (wmsStockInOrderItemsList != null && wmsStockInOrderItemsList.size() > 0) {
			for (WmsStockInOrderItems entity : wmsStockInOrderItemsList) {
				entity.setOrderId(wmsStockInOrders.getId());
				wmsStockInOrderItemsMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delMain(String id) {
		wmsStockInOrderItemsMapper.deleteByMainId(id);
		wmsStockInOrdersMapper.deleteById(id);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delBatchMain(Collection<? extends Serializable> idList) {
		for (Serializable id : idList) {
			wmsStockInOrderItemsMapper.deleteByMainId(id.toString());
			wmsStockInOrdersMapper.deleteById(id);
		}
	}

}
