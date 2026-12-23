/**
 * 客户端：演示 Builder 模式的几种用法。
 */
public class BuilderDemo {

    public static void main(String[] args) {
        System.out.println("=== Builder 模式 POC：备忘录创建 ===\n");

        // 1. 直接使用 Builder：按需组合任意字段，链式调用
        Memo study = new MemoBuilder("复习设计模式")
                .content("重点看 Builder 和 Factory")
                .tag("学习")
                .tag("课程")
                .pinned(true)
                .build();

        Memo report = new MemoBuilder("交实验报告")
                .content("已发邮件给老师")
                .tag("学习")
                .done(true)
                .build();

        System.out.println("[1] 直接使用 Builder 链式构建：");
        System.out.println(study);
        System.out.println(report);

        // 2. 通过 Director 使用预设流程
        MemoDirector director = new MemoDirector();
        Memo note = director.quickNote("记得买牛奶");
        Memo todo = director.todo("准备周五答辩", "12 月 20 日");
        Memo news = director.announcement("课程通知", "下节课带电脑，检查 POC");

        System.out.println("\n[2] 通过 Director 构建常用类型：");
        System.out.println(note);
        System.out.println(todo);
        System.out.println(news);

        // 3. 校验：非法输入在构建阶段就被拦住
        System.out.println("\n[3] 参数校验演示：");
        try {
            new MemoBuilder("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("标题为空 → " + e.getMessage());
        }
        try {
            new MemoBuilder("标签太多")
                    .tag("a").tag("b").tag("c").tag("d").tag("e").tag("f")
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("标签超过 5 个 → " + e.getMessage());
        }

        // 4. 不可变性：外部拿到的 tags 是只读的
        System.out.println("\n[4] 不可变性演示：");
        try {
            study.getTags().add("偷偷改一下");
        } catch (UnsupportedOperationException e) {
            System.out.println("修改 tags 被拒绝：UnsupportedOperationException");
        }
        System.out.println("学习备忘的标签仍是：" + study.getTags());
    }
}
