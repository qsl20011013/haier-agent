package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.FaqSwitchInfo;
import com.haier.voice.mbg.model.FaqSwitchInfoExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FaqSwitchInfoMapper {
    long countByExample(FaqSwitchInfoExample example);

    int deleteByExample(FaqSwitchInfoExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(FaqSwitchInfo record);

    int insertSelective(FaqSwitchInfo record);

    List<FaqSwitchInfo> selectByExample(FaqSwitchInfoExample example);

    FaqSwitchInfo selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") FaqSwitchInfo record, @Param("example") FaqSwitchInfoExample example);

    int updateByExample(@Param("record") FaqSwitchInfo record, @Param("example") FaqSwitchInfoExample example);

    int updateByPrimaryKeySelective(FaqSwitchInfo record);

    int updateByPrimaryKey(FaqSwitchInfo record);
}