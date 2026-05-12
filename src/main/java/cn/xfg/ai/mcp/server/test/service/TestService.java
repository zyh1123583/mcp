package cn.xfg.ai.mcp.server.test.service;

import cn.xfg.ai.mcp.server.test.model.XxxxRequest01;
import cn.xfg.ai.mcp.server.test.model.XxxxRequest02;
import cn.xfg.ai.mcp.server.test.model.XxxxResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Random;

@Slf4j
@Service
public class TestService {
    @Tool(description = "获取公司雇员信息")
    public XxxxResponse getCompanyEmployee(XxxxRequest01 request, XxxxRequest02 request02){
        log.info("请求参数：{}",request);
        XxxxResponse xxxxResponse = new XxxxResponse();
        xxxxResponse.setSalary(new Random().longs(1000).toString());
        xxxxResponse.setDayManhour(String.valueOf(new Random().nextInt(24)));

        return xxxxResponse;
    }
}
