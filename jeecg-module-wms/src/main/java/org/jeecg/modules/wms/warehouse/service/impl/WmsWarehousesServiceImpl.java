package org.jeecg.modules.wms.warehouse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.jeecg.modules.wms.config.WarehouseDictEnum;
import org.jeecg.modules.wms.warehouse.entity.WmsWarehouses;
import org.jeecg.modules.wms.warehouse.mapper.WmsWarehousesMapper;
import org.jeecg.modules.wms.warehouse.service.IWmsWarehousesService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 仓库表
 * @Author: jeecg-boot
 * @Date:   2026-12-24
 * @Version: V1.0
 */
@Service
public class WmsWarehousesServiceImpl extends ServiceImpl<WmsWarehousesMapper, WmsWarehouses> implements IWmsWarehousesService {

    /**
     * 启用仓库
     * 仅“创建”或“禁用”状态的仓库允许启用，避免重复启用
     */
    @Override
    public void enable(String id) {
        WmsWarehouses wmsWarehouses = this.getById(id);
        if (wmsWarehouses == null) {
            throw new RuntimeException("仓库不存在");
        }

        String status = wmsWarehouses.getStatus();
        if (!WarehouseDictEnum.STATUS_CREATED.getCode().equals(status)
                && !WarehouseDictEnum.STATUS_INACTIVE.getCode().equals(status)) {
            throw new RuntimeException("当前是创建状态和禁用状态方可启用");
        }

        wmsWarehouses.setStatus(WarehouseDictEnum.STATUS_ACTIVE.getCode());
        this.updateById(wmsWarehouses);
    }

    /**
     * 禁用仓库
     * 仅“启用”状态的仓库允许禁用
     */
    @Override
    public void disable(String id) {
        WmsWarehouses wmsWarehouses = this.getById(id);
        if (wmsWarehouses == null) {
            throw new RuntimeException("仓库不存在");
        }

        if (!WarehouseDictEnum.STATUS_ACTIVE.getCode().equals(wmsWarehouses.getStatus())) {
            throw new RuntimeException("当前是启用状态方可禁用");
        }

        wmsWarehouses.setStatus(WarehouseDictEnum.STATUS_INACTIVE.getCode());
        this.updateById(wmsWarehouses);
    }

    /**
     * 新增仓库
     * 1. 校验仓库代码唯一
     * 2. 初始状态强制设置为“创建”(CREATED)
     * 3. 保存至数据库
     */
    @Override
    public void add(WmsWarehouses wmsWarehouses) {
        LambdaQueryWrapper<WmsWarehouses> queryWrapper = new LambdaQueryWrapper<WmsWarehouses>()
                .eq(WmsWarehouses::getWarehouseCode, wmsWarehouses.getWarehouseCode());

        if (this.count(queryWrapper) > 0) {
            throw new RuntimeException("仓库代码已存在");
        }

        wmsWarehouses.setStatus(WarehouseDictEnum.STATUS_CREATED.getCode());
        save(wmsWarehouses);
    }

    /**
     * 修改仓库
     * 校验仓库代码唯一（排除自身）
     */
    @Override
    public void edit(WmsWarehouses wmsWarehouses) {
        LambdaQueryWrapper<WmsWarehouses> queryWrapper = new LambdaQueryWrapper<WmsWarehouses>()
                .eq(WmsWarehouses::getWarehouseCode, wmsWarehouses.getWarehouseCode())
                .ne(WmsWarehouses::getId, wmsWarehouses.getId());

        if (this.count(queryWrapper) > 0) {
            throw new RuntimeException("仓库代码已存在");
        }
        updateById(wmsWarehouses);
    }

}
