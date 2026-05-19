package com.br.marketing.datanexus;

import com.br.marketing.common.util.orika.OrikaBeanMapperUtil;
import lombok.Data;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.ArrayList;
import java.util.List;


@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
public class TestOrika {

    @Data
    class User1 {
        private String name;
        private Integer age;
    }

    @Data
    class User2 {
        private String name;
        private Integer age;
        private String address;
    }

    @Test
    public void test01() {
        User1 u1 = new User1();
        u1.setName("u1");
        u1.setAge(1);
        User1 u2 = new User1();
        u2.setName("u2");
        u2.setAge(2);
        List<User1> list1 = new ArrayList<>();
        list1.add(u1);
        list1.add(u2);

        OrikaBeanMapperUtil.mapAsList(list1, User2.class);
    }

    @Test
    public void test02() {
        User1 u1 = new User1();
        u1.setName("u1");
        u1.setAge(1);

        OrikaBeanMapperUtil.map(u1, User2.class);
    }

    public static void main(String[] args) {
        TestOrika e = new TestOrika();
        e.test02();
    }
}
