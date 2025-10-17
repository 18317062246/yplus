package com.centaline.hdc.sqlserver.config;

/**
 * 实现本接口的Bean将会接收到每个DAO方法执行时间的通知。
 * 注：每个DAO方法执行结束后都会进行同步通知，所以必须保证接收通知的方法高效执行，不能阻塞或抛出异常，否则将影响DAO方法的执行。
 */
public interface IMyBatisExecutingElapsedReceiver {

    void notifyExecutingElapsedTime(String sqlId, long millis);

}
