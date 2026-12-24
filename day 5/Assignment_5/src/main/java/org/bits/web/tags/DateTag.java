package org.bits.web.tags;

import java.io.IOException;
import java.util.Date;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

public class DateTag extends TagSupport {

    @Override
    public int doStartTag() throws JspException {
        try {
            JspWriter out = pageContext.getOut();
            out.print(new Date());
        } catch (IOException e) {
            e.printStackTrace();
            throw new JspException("Error in DateTag", e);
        }
        return SKIP_BODY;
    }
}