package com.example.todo;

import com.example.todo.model.Task;
import com.example.todo.strategy.PointStrategy;

/**
 * TodoApp —— 策略模式中的 Context（上下文）角色。
 *
 * <p>它持有一个 {@link PointStrategy} 引用，本身不关心积分如何计算，
 * 只负责「完成任务」这个流程：调用策略 → 累加积分 → 输出结果。</p>
 *
 * <p>关键点：{@link #setStrategy(PointStrategy)} 允许在运行时替换算法，
 * 这正是 Strategy 模式的价值 —— 算法与使用算法的主体解耦。</p>
 */
public class TodoApp {

    private final String user;
    private int totalPoint;
    private PointStrategy strategy;

    public TodoApp(String user, PointStrategy strategy) {
        this.user = user;
        this.strategy = strategy;
        this.totalPoint = 0;
    }

    /** 运行时切换积分策略。 */
    public void setStrategy(PointStrategy strategy) {
        this.strategy = strategy;
    }

    /** 完成一个任务：由当前策略计算积分并累加。 */
    public void completeTask(Task task) {
        int point = strategy.calculate(task);
        totalPoint += point;
        System.out.printf("  完成 %-30s -> +%d 分%n", task, point);
    }

    public int getTotalPoint() {
        return totalPoint;
    }

    public String getUser() {
        return user;
    }
}
