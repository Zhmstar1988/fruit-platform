package com.fruit.starter.feign;

import com.fruit.common.constant.FruitHeader;
import com.fruit.common.context.UserContext;
import com.fruit.common.util.TraceUtil;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

@Component
public class FeignRequestInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate t) {
        String trace = TraceUtil.getTrace();
        if (trace != null) t.header(FruitHeader.TRACE_ID, trace);
        String uid = UserContext.getUserId();
        if (uid != null) t.header(FruitHeader.USER_ID, uid);
        String role = UserContext.getRole();
        if (role != null) t.header(FruitHeader.USER_ROLE, role);
    }
}
