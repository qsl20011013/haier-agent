package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.AgentWhiteMac;
import com.haier.voice.mbg.model.AgentWhiteMacExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface AgentWhiteMacMapper {
    long countByExample(AgentWhiteMacExample example);

    int deleteByExample(AgentWhiteMacExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(AgentWhiteMac record);

    int insertSelective(AgentWhiteMac record);

    List<AgentWhiteMac> selectByExample(AgentWhiteMacExample example);

    AgentWhiteMac selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") AgentWhiteMac record, @Param("example") AgentWhiteMacExample example);

    int updateByExample(@Param("record") AgentWhiteMac record, @Param("example") AgentWhiteMacExample example);

    int updateByPrimaryKeySelective(AgentWhiteMac record);

    int updateByPrimaryKey(AgentWhiteMac record);
}