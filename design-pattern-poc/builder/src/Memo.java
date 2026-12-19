import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 产品（Product）：一条不可变的备忘录。
 * 只能通过 MemoBuilder 创建，创建后所有字段都不能再改。
 */
public final class Memo {

    private final String title;       // 必填
    private final String content;     // 可选，默认 ""
    private final List<String> tags;  // 可选，默认空
    private final boolean pinned;     // 可选，默认 false
    private final boolean done;       // 可选，默认 false

    /** 包内可见的构造方法：只允许 MemoBuilder 调用。 */
    Memo(MemoBuilder builder) {
        this.title = builder.title;
        this.content = builder.content;
        this.tags = Collections.unmodifiableList(new ArrayList<String>(builder.tags));
        this.pinned = builder.pinned;
        this.done = builder.done;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(pinned ? "[置顶] " : "")
                .append(title)
                .append(done ? " (已完成)" : "");
        if (!content.isEmpty()) {
            sb.append("\n    内容：").append(content);
        }
        if (!tags.isEmpty()) {
            sb.append("\n    标签：").append(String.join(", ", tags));
        }
        return sb.toString();
    }
}
