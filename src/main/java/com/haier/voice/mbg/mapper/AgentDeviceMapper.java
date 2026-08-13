package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.AgentDevice;
import com.haier.voice.mbg.model.AgentDeviceExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface AgentDeviceMapper {
    long countByExample(AgentDeviceExample example);

    int deleteByExample(AgentDeviceExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(AgentDevice record);

    int insertSelective(AgentDevice record);

    List<AgentDevice> selectByExample(AgentDeviceExample example);

    AgentDevice selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") AgentDevice record, @Param("example") AgentDeviceExample example);

    int updateByExample(@Param("record") AgentDevice record, @Param("example") AgentDeviceExample example);

    int updateByPrimaryKeySelective(AgentDevice record);

    int updateByPrimaryKey(AgentDevice record);
}