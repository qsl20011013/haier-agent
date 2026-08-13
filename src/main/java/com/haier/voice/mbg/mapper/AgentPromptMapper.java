package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.AgentPrompt;
import com.haier.voice.mbg.model.AgentPromptExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface AgentPromptMapper {
    long countByExample(AgentPromptExample example);

    int deleteByExample(AgentPromptExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(AgentPrompt record);

    int insertSelective(AgentPrompt record);

    List<AgentPrompt> selectByExample(AgentPromptExample example);

    AgentPrompt selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") AgentPrompt record, @Param("example") AgentPromptExample example);

    int updateByExample(@Param("record") AgentPrompt record, @Param("example") AgentPromptExample example);

    int updateByPrimaryKeySelective(AgentPrompt record);

    int updateByPrimaryKey(AgentPrompt record);
}