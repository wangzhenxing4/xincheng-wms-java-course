package org.jeecg.modules.wms.warehouse.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.jeecg.modules.wms.config.WarehouseDictEnum;
import org.jeecg.modules.wms.warehouse.entity.WmsStorageZones;
import org.jeecg.modules.wms.warehouse.mapper.WmsStorageZonesMapper;
import org.jeecg.modules.wms.warehouse.service.IWmsStorageZonesService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @Description: 储区表
 * @Author: jeecg-boot
 * @Date:   2025-10-25
 * @Version: V1.0
 */
@Service
public class WmsStorageZonesServiceImpl extends ServiceImpl<WmsStorageZonesMapper, WmsStorageZones> implements IWmsStorageZonesService {

    @Override
    public void delete(String id) {
        //参数校验
        if (ObjectUtil.isEmpty(id)) {
            throw new RuntimeException("参数错误");
        }
        //根据id查询状态
        WmsStorageZones wmsStorageZones = this.getById(id);
        //状态为非创建 不可删除
        if (!WarehouseDictEnum.STATUS_CREATED.getCode().equals(wmsStorageZones.getStatus())) {
            throw new RuntimeException("该储区为非创建状态，不可删除");
        }
        this.removeById(id);
    }

    @Transactional
    @Override
    public void deleteBatch(List<String> list) {
        //根据id查询状态
        for (String id : list) {
            WmsStorageZones wmsStorageZones = this.getById(id);
            //状态为非创建 不可删除
            if (!WarehouseDictEnum.STATUS_CREATED.getCode().equals(wmsStorageZones.getStatus())) {
                throw new RuntimeException("该储区为非创建状态，不可删除");
            }
            this.removeById(id);
        }
    }

    @Override
    public void enable(String id) {
        //参数校验 id一定存在 校验能不能根据仓库查到仓库信息
        WmsStorageZones wmsStorageZones = this.getOne(Wrappers.lambdaQuery(WmsStorageZones.class).eq(WmsStorageZones::getId, id));
        //判断是否这个仓库信息为空
        if (ObjectUtil.isEmpty(wmsStorageZones)) {
            throw new RuntimeException("该储区信息不存在");
        }
        //判断该仓库的状态 只有禁用才可以启用
        if (!WarehouseDictEnum.STATUS_INACTIVE.getCode().equals(wmsStorageZones.getStatus())) {
            throw new RuntimeException("该储区状态异常,无法启用");
        }
        wmsStorageZones.setStatus(WarehouseDictEnum.STATUS_ACTIVE.getCode());
        this.updateById(wmsStorageZones);
    }

    @Override
    public void disable(String id) {
        //参数校验 id一定存在 校验能不能根据仓库查到仓库信息
        WmsStorageZones wmsStorageZones = this.getOne(Wrappers.lambdaQuery(WmsStorageZones.class).eq(WmsStorageZones::getId, id));
        //判断是否这个仓库信息为空
        if (ObjectUtil.isEmpty(wmsStorageZones)) {
            throw new RuntimeException("该储区信息不存在");
        }
        //判断该仓库的状态 只有禁用才可以启用
        if (!WarehouseDictEnum.STATUS_ACTIVE.getCode().equals(wmsStorageZones.getStatus())) {
            throw new RuntimeException("该储区状态异常,无法禁用");
        }
        wmsStorageZones.setStatus(WarehouseDictEnum.STATUS_INACTIVE.getCode());
        this.updateById(wmsStorageZones);
    }

}
