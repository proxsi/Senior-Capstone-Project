package com.example.todo.strategy;

import com.example.todo.model.Task;

/**
 * 积分策略接口 —— Strategy（策略）角色的抽象。
 *
 * <p>不同策略用不同算法计算「完成任务应获得的积分」。
 * 客户端（Context）只依赖这个接口，不关心具体实现，
 * 因此可以在运行时灵活替换算法，且新增规则无需改动已有代码。</p>
 */
public interface PointStrategy {

    /**
     * 根据任务计算应获得的积分。
     *
     * @param task 待计分的任务
     * @return 该任务完成后可获得的积分
     */
    int calculate(Task task);

    /**
     * 策略名称，便于演示输出时区分当前使用的策略。
     */
    String name();
}
