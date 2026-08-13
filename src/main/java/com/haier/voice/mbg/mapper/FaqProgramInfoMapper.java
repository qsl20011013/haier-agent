package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.FaqProgramInfo;
import com.haier.voice.mbg.model.FaqProgramInfoExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FaqProgramInfoMapper {
    long countByExample(FaqProgramInfoExample example);

    int deleteByExample(FaqProgramInfoExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(FaqProgramInfo record);

    int insertSelective(FaqProgramInfo record);

    List<FaqProgramInfo> selectByExample(FaqProgramInfoExample example);

    FaqProgramInfo selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") FaqProgramInfo record, @Param("example") FaqProgramInfoExample example);

    int updateByExample(@Param("record") FaqProgramInfo record, @Param("example") FaqProgramInfoExample example);

    int updateByPrimaryKeySelective(FaqProgramInfo record);

    int updateByPrimaryKey(FaqProgramInfo record);
}