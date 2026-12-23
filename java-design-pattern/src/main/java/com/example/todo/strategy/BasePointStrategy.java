package com.example.todo.strategy;

import com.example.todo.model.Task;

/**
 * 基础积分策略（ConcreteStrategy A）。
 *
 * <p>规则：直接返回任务的基础分，不做任何加成。
 * 对应 TodoList 中「按任务原始分值计分」的朴素规则。</p>
 */
public class BasePointStrategy implements PointStrategy {

    @Override
    public int calculate(Task task) {
        return task.getBasePoint();
    }

    @Override
    public String name() {
        return "基础积分策略（无加成）";
    }
}
