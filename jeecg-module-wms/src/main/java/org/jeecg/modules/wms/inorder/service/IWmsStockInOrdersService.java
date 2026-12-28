package org.jeecg.modules.wms.inorder.service;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
import org.jeecg.modules.wms.inorder.entity.WmsStockInOrderItems;
import org.jeecg.modules.wms.inorder.entity.WmsStockInOrders;

/**
 * @Description: 入库单主表
 * @Author: jeecg-boot
 * @Date:   2026-12-27
 * @Version: V1.0
 */
public interface IWmsStockInOrdersService extends IService<WmsStockInOrders> {

	/**
	 * 添加入库单（自动生成入库单号，默认初始状态）
	 */
	void add(WmsStockInOrders wmsStockInOrders);

	/**
	 * 生成入库单号（规则：ASN + yyyyMMdd + 4位当日递增流水）
	 */
	String generateOrderNumber();

	/**
	 * 添加一对多
	 *
	 * @param wmsStockInOrders
	 * @param wmsStockInOrderItemsList
	 */
	void saveMain(WmsStockInOrders wmsStockInOrders, List<WmsStockInOrderItems> wmsStockInOrderItemsList);

	/**
	 * 修改一对多
	 *
	 * @param wmsStockInOrders
	 * @param wmsStockInOrderItemsList
	 */
	void updateMain(WmsStockInOrders wmsStockInOrders, List<WmsStockInOrderItems> wmsStockInOrderItemsList);

	/**
	 * 删除一对多
	 *
	 * @param id
	 */
	void delMain(String id);

	/**
	 * 批量删除一对多
	 *
	 * @param idList
	 */
	void delBatchMain(Collection<? extends Serializable> idList);

}
