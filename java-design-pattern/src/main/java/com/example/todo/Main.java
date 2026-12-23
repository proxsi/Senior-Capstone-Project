package com.example.todo;

import com.example.todo.model.Task;
import com.example.todo.strategy.BasePointStrategy;
import com.example.todo.strategy.DoublePointStrategy;
import com.example.todo.strategy.PointStrategy;
import com.example.todo.strategy.PriorityWeightedStrategy;

import java.util.Arrays;
import java.util.List;

/**
 * 主程序 —— 演示 Strategy（策略）设计模式的 P.O.C。
 *
 * <p>业务场景：一个带积分奖励的 TodoList 系统。
 * 同一个「完成任务」流程，通过替换不同的 {@link PointStrategy} 实现，
 * 可以产生完全不同的积分结果，而 TodoApp（Context）无需任何改动。</p>
 */
public class Main {

    public static void main(String[] args) {
        // 预置一批任务（复用原 TodoList 的业务数据）
        List<Task> tasks = Arrays.asList(
                new Task("写周报", "LOW", 5),
                new Task("准备下周课堂演示", "HIGH", 20),
                new Task("整理代码仓库", "MEDIUM", 10)
        );

        System.out.println("========== 策略模式 P.O.C：TodoList 积分系统 ==========\n");

        // 场景 1：基础积分策略
        runScenario("普通用户（基础积分）", new BasePointStrategy(), tasks);

        // 场景 2：优先级加权策略 —— 运行时不改代码，只换策略
        runScenario("进阶用户（优先级加权）", new PriorityWeightedStrategy(), tasks);

        // 场景 3：双倍积分活动策略 —— 新增算法无需改动 Context
        runScenario("活动期间（全场双倍）", new DoublePointStrategy(), tasks);

        System.out.println("========== 演示结束 ==========");
    }

    private static void runScenario(String title, PointStrategy strategy, List<Task> tasks) {
        TodoApp app = new TodoApp("卢致远", strategy);
        System.out.println("▶ 场景：" + title);
        System.out.println("  当前策略：" + strategy.name());
        for (Task task : tasks) {
            app.completeTask(task);
        }
        System.out.println("  累计积分：" + app.getTotalPoint() + " 分\n");
    }
}
