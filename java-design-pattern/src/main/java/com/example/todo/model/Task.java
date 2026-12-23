package com.example.todo.model;

/**
 * 任务实体，对应 TodoList 中的一条待办事项。
 * 这是策略模式中的「上下文数据」，被各个策略作为输入使用。
 */
public class Task {

    private final String title;
    private final String priority; // LOW / MEDIUM / HIGH
    private final int basePoint;   // 任务基础分

    public Task(String title, String priority, int basePoint) {
        this.title = title;
        this.priority = priority;
        this.basePoint = basePoint;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public int getBasePoint() {
        return basePoint;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (基础分 %d)", priority, title, basePoint);
    }
}
