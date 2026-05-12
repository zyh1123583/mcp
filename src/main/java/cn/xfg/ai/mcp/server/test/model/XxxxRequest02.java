package cn.xfg.ai.mcp.server.test.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class XxxxRequest02 {
    @JsonProperty(required = true,value="employeeName")
    @JsonPropertyDescription("雇员名称")
    private String employeeName;
}
