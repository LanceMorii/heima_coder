package com.student.utils;

/**
 *功能:负责创建数据库的连接
 */
public class DBUntil {

    /**
     * 功能 测试数据库的连接
     * @param args
     */
    public static void main(String[] args) {
        DBUntil dbUntil = new DBUntil("root","root","db_student");
    }

    private String account;
    private String password;
    private String db;

    /**
     * 账号 密码 数据库名称
     * @param account
     * @param password
     * @param db
     */
    public DBUntil(String account,String password,String db) {
        this.account = account;
        this.password = password;
        this.db = db;
        //实现加载数据库的驱动,以及创建数据库的连接
        init();
    }

    private void init(){
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("数据库连接成功");
        }catch (Exception e){
            System.out.println("数据库连接失败");
        }
    }

}
