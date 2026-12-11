package com.fruit.starter.web;

import com.fruit.common.constant.FruitHeader;
import com.fruit.common.context.UserContext;
import com.fruit.common.util.TraceUtil;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
public class TraceFilter implements Filter {
    @Override
    public void doFilter(ServletRequest r, ServletResponse s, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) r;
        HttpServletResponse resp = (HttpServletResponse) s;
        String trace = req.getHeader(FruitHeader.TRACE_ID);
        if (trace == null || trace.isEmpty()) trace = TraceUtil.generateTraceId();
        TraceUtil.setTrace(trace);
        String userId = req.getHeader(FruitHeader.USER_ID);
        if (userId != null && !userId.isEmpty()) UserContext.setUserId(userId);
        String role = req.getHeader(FruitHeader.USER_ROLE);
        if (role != null && !role.isEmpty()) UserContext.setRole(role);
        resp.setHeader(FruitHeader.TRACE_ID, trace);
        try { chain.doFilter(req, resp); }
        finally { TraceUtil.clear(); }
    }
}
