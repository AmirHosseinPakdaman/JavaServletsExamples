package servletshitscounter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class ServerHitsCounter implements Filter{

    private int hitCount;
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        hitCount = 0;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        hitCount++;
        System.out.println();
        System.out.println("New Request To Server, hitsCount : " + hitCount);
        System.out.println();
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        
    }
    
}
