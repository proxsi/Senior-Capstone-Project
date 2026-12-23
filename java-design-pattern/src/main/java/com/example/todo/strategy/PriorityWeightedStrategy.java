package com.example.todo.strategy;

import com.example.todo.model.Task;

/**
 * 优先级加权积分策略（ConcreteStrategy B）。
 *
 * <p>规则：根据任务优先级施加不同倍率，鼓励先做高优先级任务。
 *   HIGH   → 基础分 × 2
 *   MEDIUM → 基础分 × 1.5
 *   LOW    → 基础分 × 1</p>
 */
public class PriorityWeightedStrategy implements PointStrategy {

    @Override
    public int calculate(Task task) {
        double multiplier;
        switch (task.getPriority()) {
            case "HIGH":
                multiplier = 2.0;
                break;
            case "MEDIUM":
                multiplier = 1.5;
                break;
            default:
                multiplier = 1.0;
        }
        return (int) Math.round(task.getBasePoint() * multiplier);
    }

    @Override
    public String name() {
        return "优先级加权积分策略";
    }
}
