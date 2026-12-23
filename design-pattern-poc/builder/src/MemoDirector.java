/**
 * 指挥者（Director）：封装常见的建造流程。
 * 调用方只要说“我要一个待办”，不用关心每一步怎么拼。
 */
public class MemoDirector {

    /** 随手记：只有标题。 */
    public Memo quickNote(String title) {
        return new MemoBuilder(title).build();
    }

    /** 待办事项：带截止说明和“待办”标签。 */
    public Memo todo(String title, String dueDate) {
        return new MemoBuilder(title)
                .content("截止日期：" + dueDate)
                .tag("待办")
                .build();
    }

    /** 置顶公告：置顶 + 重要标签。 */
    public Memo announcement(String title, String content) {
        return new MemoBuilder(title)
                .content(content)
                .tag("重要")
                .pinned(true)
                .build();
    }
}
