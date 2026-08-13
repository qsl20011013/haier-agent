package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.AgentWhiteVersion;
import com.haier.voice.mbg.model.AgentWhiteVersionExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface AgentWhiteVersionMapper {
    long countByExample(AgentWhiteVersionExample example);

    int deleteByExample(AgentWhiteVersionExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(AgentWhiteVersion record);

    int insertSelective(AgentWhiteVersion record);

    List<AgentWhiteVersion> selectByExample(AgentWhiteVersionExample example);

    AgentWhiteVersion selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") AgentWhiteVersion record, @Param("example") AgentWhiteVersionExample example);

    int updateByExample(@Param("record") AgentWhiteVersion record, @Param("example") AgentWhiteVersionExample example);

    int updateByPrimaryKeySelective(AgentWhiteVersion record);

    int updateByPrimaryKey(AgentWhiteVersion record);
}