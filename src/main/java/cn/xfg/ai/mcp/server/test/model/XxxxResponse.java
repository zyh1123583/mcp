package cn.xfg.ai.mcp.server.test.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XxxxResponse {
    @JsonProperty(required = true, value = "salary")
    @JsonPropertyDescription("工资")
    private String salary;

    @JsonProperty(required = true,value="dayManhour")
    @JsonPropertyDescription("工时")
    private String dayManhour;
}
