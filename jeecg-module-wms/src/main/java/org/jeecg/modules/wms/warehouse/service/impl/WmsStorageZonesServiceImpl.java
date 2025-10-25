package org.jeecg.modules.wms.warehouse.service.impl;

import cn.hutool.core.util.ObjectUtil;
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
}
