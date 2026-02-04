package kuangshen;

public class Test {

    public static void main(String[] args) {

        try {
            new Test().test(1,0);
        } catch (ArithmeticException e) {
            throw new RuntimeException(e);
        }

        //假设要捕获异常:从小到大!!!!!
    }

//    public void a() {
//        b();
//    }
//
//    private void b() {
//        a();
//    }

    //假设这个方法处理不了这个异常,方法上抛出异常
    public void test (int a , int b) throws ArithmeticException{
        if (b==0) {//主动抛出异常 throw throws
            throw new ArithmeticException();//主动抛出异常,一般在方法中使用
        }
    }


//        try {//try监控区域
//        } catch (Error e) { //捕获异常,catch(想要捕获的类型!!!!)
//            System.out.println("Exception");
//        } catch (Exception e) { //捕获异常,catch(想要捕获的类型!!!!)
//            System.out.println("Exception");
//        } catch (Throwable e) {
//            System.out.println("Throwable");
//        } finally {//处理善后工作
//            System.out.println("finally");
//        }

        //finally可以不要,假设IO资源,关闭!!!



}
