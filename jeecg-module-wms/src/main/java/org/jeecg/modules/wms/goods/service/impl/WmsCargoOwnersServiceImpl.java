package org.jeecg.modules.wms.goods.service.impl;

import org.jeecg.common.util.RedisUtil;
import org.jeecg.modules.wms.goods.entity.WmsCargoOwners;
import org.jeecg.modules.wms.goods.mapper.WmsCargoOwnersMapper;
import org.jeecg.modules.wms.goods.service.IWmsCargoOwnersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * @Description: 货主表
 * @Author: jeecg-boot
 * @Date: 2025-10-24
 * @Version: V1.0
 */
@Service
public class WmsCargoOwnersServiceImpl extends ServiceImpl<WmsCargoOwnersMapper, WmsCargoOwners> implements IWmsCargoOwnersService {
    @Autowired
    private RedisUtil redisUtil;

    @Override
    public void add(WmsCargoOwners wmsCargoOwners) {
        //生成一个货主编码 C00001 C00005
        wmsCargoOwners.setOwnerCode(generateCode());
        //调用service接口
        this.save(wmsCargoOwners);
    }

    /**
     * 生成货主编码
     * C+5位序号 序号采用redis自增实现
     *
     * @return
     */
    private String generateCode() {
        String code = "";
        long num = 0;
        try {
            num = redisUtil.incr("WMS_CARGO_OWNERS_CODE", 1);
        } catch (Exception e) {
            throw new RuntimeException("生成货主编码出问题了！");
        }
        return "C" + String.format("%05d", num);
    }
}
