package org.jeecg.modules.wms.warehouse.service;

import org.jeecg.modules.wms.warehouse.entity.WmsWarehouses;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 仓库表
 * @Author: jeecg-boot
 * @Date:   2025-10-24
 * @Version: V1.0
 */
public interface IWmsWarehousesService extends IService<WmsWarehouses> {


    void edit(WmsWarehouses wmsWarehouses);

    void deleteBatch(List<String> list);

    void deleteById(String id);

    void add(WmsWarehouses wmsWarehouses);

    void enable(String id);

    void disable(String id);
}
