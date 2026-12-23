import java.util.ArrayList;
import java.util.List;

/**
 * 建造者（Builder）：一步一步拼装出一条 Memo。
 * 每个可选字段都有默认值，只有标题是必填项。
 */
public class MemoBuilder {

    // 包内可见，供 Memo 的构造方法读取
    final String title;
    String content = "";
    final List<String> tags = new ArrayList<String>();
    boolean pinned = false;
    boolean done = false;

    /** 标题是唯一必填项，在创建 Builder 时就先校验。 */
    public MemoBuilder(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        this.title = title.trim();
    }

    public MemoBuilder content(String content) {
        this.content = content == null ? "" : content.trim();
        return this;
    }

    /** 添加一个标签：自动去空白、去重。 */
    public MemoBuilder tag(String tag) {
        if (tag == null) {
            return this;
        }
        String t = tag.trim();
        if (!t.isEmpty() && !tags.contains(t)) {
            tags.add(t);
        }
        return this;
    }

    public MemoBuilder pinned(boolean pinned) {
        this.pinned = pinned;
        return this;
    }

    public MemoBuilder done(boolean done) {
        this.done = done;
        return this;
    }

    /** 最后一步：统一校验并产出不可变的 Memo。 */
    public Memo build() {
        if (tags.size() > 5) {
            throw new IllegalStateException("标签最多 5 个，当前 " + tags.size() + " 个");
        }
        return new Memo(this);
    }
}
