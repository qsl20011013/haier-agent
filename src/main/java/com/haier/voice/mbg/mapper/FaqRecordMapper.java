package com.haier.voice.mbg.mapper;

import com.haier.voice.mbg.model.FaqRecord;
import com.haier.voice.mbg.model.FaqRecordExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FaqRecordMapper {
    long countByExample(FaqRecordExample example);

    int deleteByExample(FaqRecordExample example);

    int deleteByPrimaryKey(Integer id);

    int insert(FaqRecord record);

    int insertSelective(FaqRecord record);

    List<FaqRecord> selectByExample(FaqRecordExample example);

    FaqRecord selectByPrimaryKey(Integer id);

    int updateByExampleSelective(@Param("record") FaqRecord record, @Param("example") FaqRecordExample example);

    int updateByExample(@Param("record") FaqRecord record, @Param("example") FaqRecordExample example);

    int updateByPrimaryKeySelective(FaqRecord record);

    int updateByPrimaryKey(FaqRecord record);
}