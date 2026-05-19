package com.br.marketing.infrastructure.service.event.rabbitmq;


public interface IRabbitMqProducer {


    /**
     * 发送mq信息
     * @param routeKey
     * @param message
     */
    void send(String routeKey,String message);

    /**
     * 发送mq信息(支持优先级)
     * @param routeKey
     * @param message
     * @param priority 消息优先级
     */
    void send(String routeKey,String message, Integer priority);

    /**
     * 发送mq信息
     * @param routeKey
     * @param message
     */
    void sendByExpiration(String routeKey, String message, String expireTime);

    /**
     * 发送延时且设定优先级的消息
     *
     * @param routeKey   路由key
     * @param message    消息
     * @param expireTime 延迟时间，毫秒
     * @param priority   优先级，具体需根据队列中设定最大优先级内设置
     */
    void sendByExpiration(String routeKey, String message, String expireTime, int priority);

}
