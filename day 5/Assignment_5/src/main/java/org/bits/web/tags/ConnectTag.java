package org.bits.web.tags;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.bits.web.beans.CategoryBean;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.TagSupport;

public class ConnectTag extends TagSupport {

    private Connection connection;
    private PreparedStatement psCategory;

    private String driverClass;
    private String url;
    private String userName;
    private String password;
    private String query;

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getDriverClass() {
        return driverClass;
    }

    public void setDriverClass(String driverClass) {
        this.driverClass = driverClass;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public int doStartTag() throws JspException {
        try {
            Class.forName(driverClass);
            connection = DriverManager.getConnection(url, userName, password);
            psCategory = connection.prepareStatement(query);

            List<CategoryBean> list = new ArrayList<>();
            try (ResultSet result = psCategory.executeQuery()) {
                while (result.next()) {
                    CategoryBean objBean = new CategoryBean();
                    objBean.setCategoryId(result.getInt(1));
                    objBean.setCategoryName(result.getString(2));
                    objBean.setCategoryDescription(result.getString(3));
                    objBean.setCategoryImageUrl(result.getString(4));
                    list.add(objBean);
                }
            }
            pageContext.getSession().setAttribute("result", list);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            throw new JspException("Database error in ConnectTag", e);
        }
        return EVAL_BODY_INCLUDE;
    }

    @Override
    public int doEndTag() throws JspException {
        try {
            if (psCategory != null) {
                psCategory.close();
            }
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return EVAL_PAGE;
    }
}