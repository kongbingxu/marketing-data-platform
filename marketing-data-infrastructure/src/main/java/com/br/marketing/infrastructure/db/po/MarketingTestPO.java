package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 测试auto_random
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_marketing_test")
public class MarketingTestPO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 测试姓名
     */
    private String testName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    @Override
    public String toString() {
        return "MarketingTestPO{" +
        "id = " + id +
        ", testName = " + testName +
        "}";
    }
}
