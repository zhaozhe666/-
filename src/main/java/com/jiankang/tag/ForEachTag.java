package com.jiankang.tag;

import java.io.IOException;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.PageContext;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

public class ForEachTag extends SimpleTagSupport {
    private Iterable<?> items;
    private String var;

    public void setItems(Iterable<?> items) {
        this.items = items;
    }

    public void setVar(String var) {
        this.var = var;
    }

    @Override
    public void doTag() throws JspException, IOException {
        if (items == null || var == null || getJspBody() == null) {
            return;
        }
        PageContext pageContext = (PageContext) getJspContext();
        Object oldValue = pageContext.getAttribute(var);
        for (Object item : items) {
            pageContext.setAttribute(var, item);
            getJspBody().invoke(null);
        }
        if (oldValue == null) {
            pageContext.removeAttribute(var);
        } else {
            pageContext.setAttribute(var, oldValue);
        }
    }
}