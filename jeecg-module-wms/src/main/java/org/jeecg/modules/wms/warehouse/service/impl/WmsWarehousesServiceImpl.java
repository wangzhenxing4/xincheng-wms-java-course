package org.jeecg.modules.wms.warehouse.service.impl;

import ch.qos.logback.core.util.StringUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import me.zhyd.oauth.utils.StringUtils;
import org.jeecg.common.exception.JeecgBootException;
import org.jeecg.modules.wms.config.WarehouseDictEnum;
import org.jeecg.modules.wms.warehouse.entity.WmsWarehouses;
import org.jeecg.modules.wms.warehouse.mapper.WmsWarehousesMapper;
import org.jeecg.modules.wms.warehouse.service.IWmsWarehousesService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

/**
 * @Description: 仓库表
 * @Author: jeecg-boot
 * @Date: 2025-10-24
 * @Version: V1.0
 */
@Service
public class WmsWarehousesServiceImpl extends ServiceImpl<WmsWarehousesMapper, WmsWarehouses> implements IWmsWarehousesService {
    @Override
    public void disable(String id) {
        //校验参数是否为空
        if (StringUtils.isEmpty( id)) {
            throw new JeecgBootException("参数为空");
        }
        //校验仓库是否存在
        WmsWarehouses wmsWarehouses = getById(id);
        if (wmsWarehouses == null) {
            throw new JeecgBootException("仓库不存在");
        }
        //仓库状态为“启用”时方可禁用
        if (!WarehouseDictEnum.STATUS_ACTIVE.getCode().equals(wmsWarehouses.getStatus())) {
            throw new JeecgBootException("仓库状态为“启用”时方可禁用");
        }
        wmsWarehouses.setStatus(WarehouseDictEnum.STATUS_INACTIVE.getCode());
        updateById(wmsWarehouses);
    }

    @Override
    public void enable(String id) {
        //校验参数是否为空
        if (StringUtils.isEmpty( id)) {
            throw new JeecgBootException("参数为空");
        }
        //校验仓库是否存在
        WmsWarehouses wmsWarehouses = getById(id);
        if (wmsWarehouses == null) {
            throw new JeecgBootException("仓库不存在");
        }
        //仓库状态为“创建”或禁用时方可启用
        if (!WarehouseDictEnum.STATUS_CREATED.getCode().equals(wmsWarehouses.getStatus()) && !WarehouseDictEnum.STATUS_INACTIVE.getCode().equals(wmsWarehouses.getStatus())) {
            throw new JeecgBootException("仓库状态为“创建”或禁用时方可启用");
        }
        wmsWarehouses.setStatus(WarehouseDictEnum.STATUS_ACTIVE.getCode());
        updateById(wmsWarehouses);
    }

    @Override
    public void edit(WmsWarehouses wmsWarehouses) {
        //仓库代码不能重复 根据仓库代码和id来查询
        long count = this.count(Wrappers.lambdaQuery(WmsWarehouses.class).eq(WmsWarehouses::getWarehouseCode, wmsWarehouses.getWarehouseCode())
                .ne(WmsWarehouses::getId, wmsWarehouses.getId())
        );
        //如果 能够查到id不一样，但是编码一样，则不能添加
        if (count > 0) {
            throw new RuntimeException("该仓库编码已经存在");
        }
        this.updateById(wmsWarehouses);
    }

    @Override
    public void deleteBatch(List<String> list) {
        //使用stream流，判断状态为创建的仓库编码才可以删除
        list.stream().map(warehouseId -> {
            WmsWarehouses wmsWarehouses = this.getOne(Wrappers.lambdaQuery(WmsWarehouses.class).eq(WmsWarehouses::getId, warehouseId));
            if (!WarehouseDictEnum.STATUS_CREATED.getCode().equals(wmsWarehouses.getStatus())) {
                throw new RuntimeException("该仓库状态异常,无法删除");
            }
            return wmsWarehouses;
        }).forEach(wmsWarehouses -> {
            this.removeById(wmsWarehouses.getId());
        });
    }

    @Override
    public void deleteById(String id) {
        //根据id查询状态 只有为创建的时候才可以删除
        WmsWarehouses wmsWarehouses = this.getOne(Wrappers.lambdaQuery(WmsWarehouses.class).eq(WmsWarehouses::getId, id));
        if (!WarehouseDictEnum.STATUS_CREATED.getCode().equals(wmsWarehouses.getStatus())) {
            throw new RuntimeException("该仓库状态异常,无法删除");
        }
        this.removeById(id);
    }

    @Override
    public void add(WmsWarehouses wmsWarehouses) {
        //根据仓库代码查询仓库信息
        long count = this.count(Wrappers.lambdaQuery(WmsWarehouses.class)
                .eq(WmsWarehouses::getWarehouseCode, wmsWarehouses.getWarehouseCode())
        );
        //存在 抛出异常告诉前端 该仓库编码已经存在
        if (count > 0) {
            throw new RuntimeException("该仓库编码已经存在");
        }
        //不存在 添加
        this.save(wmsWarehouses);
    }


}
