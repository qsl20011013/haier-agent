package com.haier.voice.component.utils;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 文本转向量
 * Created by lishicheng on 2024/10/22
 */
@Component
@Slf4j
public class EmbeddingMaker {

    @Value("${url.voice-ai.embedding}")
    private String embeddingUrl;

    @Resource
    private RestClient restClient;

    /**
     * 访问文本转向量接口
     * @param data
     * @return java.util.List<java.util.List<java.lang.Float>>
     * @author lishicheng
     * @date 2024/10/22 11:20
     */
    public List<List<Float>> textToVector(List<String> data) {
        long start = System.currentTimeMillis();
        List<List<Float>> vectors = new ArrayList<>();
        try {
            // 定义body
            JSONObject body = new JSONObject();
            JSONObject input = new JSONObject();
            input.set("name", "bge_embedding_proto_inputs");
            input.set("datatype", "BYTES");
            if (!CollectionUtils.isEmpty(data)) {
                // 将data转为模型所需要的格式
                String[][] newData = new String[data.size()][1];
                for (int i = 0; i < data.size(); i++) {
                    newData[i][0] = data.get(i);
                }
                input.set("data", newData);
                input.set("shape", Arrays.asList(data.size(), 1));
            } else {
                return null;
            }
            JSONObject output = new JSONObject();
            output.set("name", "bge_embedding_proto_outputs");
            JSONArray inputs = new JSONArray();
            JSONArray outputs = new JSONArray();
            inputs.add(input);
            outputs.add(output);
            body.set("inputs", inputs);
            body.set("outputs", outputs);
            JSONObject response = restClient.post()
                    .uri(embeddingUrl)
                    .header("Content-Type", "application/json;charset=UTF-8")
                    .body(body)
                    .retrieve()
                    .body(JSONObject.class);
            JSONArray nlpOutputs = response.getJSONArray("outputs");
            JSONArray shape = nlpOutputs.getJSONObject(0).getJSONArray("shape");
            JSONArray retData = nlpOutputs.getJSONObject(0).getJSONArray("data");
            List<Float> tmpData = retData.toList(Float.class);
            int row = shape.getInt(0);
            int col = shape.getInt(1);
            for (int i = 0; i < row; i++) {
                List<Float> vector = tmpData.subList(i * col, (i + 1) * col);
                vectors.add(vector);
            }
        } catch (Exception e) {
            log.error("文本转向量失败", e);
        }
        log.info("文本转向量耗时 {} ms", System.currentTimeMillis() - start);
        return vectors;
    }
}
