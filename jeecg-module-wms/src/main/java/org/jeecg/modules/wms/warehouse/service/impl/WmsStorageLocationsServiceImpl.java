package org.jeecg.modules.wms.warehouse.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.BeanUtils;
import org.jeecg.modules.wms.config.WarehouseDictEnum;
import org.jeecg.modules.wms.warehouse.entity.WmsStorageLocations;
import org.jeecg.modules.wms.warehouse.mapper.WmsStorageLocationsMapper;
import org.jeecg.modules.wms.warehouse.service.IWmsStorageLocationsService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 储位表
 * @Author: jeecg-boot
 * @Date:   2025-10-26
 * @Version: V1.0
 */
@Service
public class WmsStorageLocationsServiceImpl extends ServiceImpl<WmsStorageLocationsMapper, WmsStorageLocations> implements IWmsStorageLocationsService {

    @Override
    public void enable(String id) {
        //参数校验 校验可不可以根据id查询到储位
        WmsStorageLocations wmsStorageLocations = this.getById(id);
        if(ObjectUtil.isEmpty(wmsStorageLocations)){
            throw new RuntimeException("该储位不存在");
        }
        //启用的储位不可以启用
        if(WarehouseDictEnum.STATUS_ACTIVE.getCode().equals(wmsStorageLocations.getStatus())){
            throw new RuntimeException("该储位已启用");
        }
        //修改储位状态
        wmsStorageLocations.setStatus(WarehouseDictEnum.STATUS_ACTIVE.getCode());
        this.updateById(wmsStorageLocations);
    }

    @Override
    public void disable(String id) {
        //参数校验 校验可不可以根据id查询到储位
        WmsStorageLocations wmsStorageLocations = this.getById(id);
        if(ObjectUtil.isEmpty(wmsStorageLocations)){
            throw new RuntimeException("该储位不存在");
        }
        //不是启用状态不可以禁用
        if(!WarehouseDictEnum.STATUS_ACTIVE.getCode().equals(wmsStorageLocations.getStatus())){
            throw new RuntimeException("储位状态异常，无法禁用");
        }
        //修改储位状态
        wmsStorageLocations.setStatus(WarehouseDictEnum.STATUS_INACTIVE.getCode());
        this.updateById(wmsStorageLocations);
    }
}
