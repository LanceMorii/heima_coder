package org.maven.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

//SqlSessionFactory
public class MybatisUtils {

    private static SqlSessionFactory sqlSessionFactory;

    static {

        String resource = "mybatis-config.xml";
        try {
            //使用Mybatis第一步:获取SqlSessionFactory对象
            InputStream inputStream = Resources.getResourceAsStream(resource);
            SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    //既然有了 SqlSessionFactory，顾名思义，我们就可以从中获得SqlSession 的实例了。
    //SqLSession 完全包含了面向数据库执行 SQL命令所需的所有方法。


    public static SqlSession getSqlSession(){
        return sqlSessionFactory.openSession();
    }
}
