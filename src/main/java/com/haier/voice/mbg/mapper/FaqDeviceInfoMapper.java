package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.FaqDeviceInfo;
import com.haier.voice.mbg.model.FaqDeviceInfoExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FaqDeviceInfoMapper {
    long countByExample(FaqDeviceInfoExample example);

    int deleteByExample(FaqDeviceInfoExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(FaqDeviceInfo record);

    int insertSelective(FaqDeviceInfo record);

    List<FaqDeviceInfo> selectByExample(FaqDeviceInfoExample example);

    FaqDeviceInfo selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") FaqDeviceInfo record, @Param("example") FaqDeviceInfoExample example);

    int updateByExample(@Param("record") FaqDeviceInfo record, @Param("example") FaqDeviceInfoExample example);

    int updateByPrimaryKeySelective(FaqDeviceInfo record);

    int updateByPrimaryKey(FaqDeviceInfo record);
}