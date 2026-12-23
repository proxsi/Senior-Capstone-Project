package com.example.todo.strategy;

import com.example.todo.model.Task;

/**
 * 双倍积分活动策略（ConcreteStrategy C）。
 *
 * <p>规则：活动期间所有任务统一双倍积分，与优先级无关。
 * 用于演示「无需改动 Context 或其它策略，即可新增一种计分算法」。</p>
 */
public class DoublePointStrategy implements PointStrategy {

    @Override
    public int calculate(Task task) {
        return task.getBasePoint() * 2;
    }

    @Override
    public String name() {
        return "双倍积分活动策略";
    }
}
