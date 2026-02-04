package org.maven.dao;

import org.apache.ibatis.session.SqlSession;
import org.junit.Test;
import org.maven.utils.MybatisUtils;

public class UserDaoTest {

    @Test
    public void test() {

        //第一步,获得SqlSession对象
        SqlSession sqlSession = MybatisUtils.getSqlSession();
        //执行SQL
        UserDao mapper = sqlSession.getMapper(UserDao.class);
        mapper.getUserList();

    }

}
