import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * 一条备忘录。
 * 字段顺序固定，方便保存成一行文本。
 */
public class Memo {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private int id;
    private String title;
    private String content;
    private String tags;        // 用逗号分隔，例如：学习,作业
    private boolean done;       // 是否已完成
    private boolean pinned;     // 是否置顶
    private long updatedAt;     // 最后修改时间（毫秒）

    public Memo(int id, String title, String content, String tags,
                boolean done, boolean pinned, long updatedAt) {
        this.id = id;
        this.title = safe(title);
        this.content = safe(content);
        this.tags = safe(tags);
        this.done = done;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
    }

    /** 新建一条备忘：默认未完成、未置顶。 */
    public static Memo create(int id, String title, String content, String tags) {
        return new Memo(id, title, content, tags, false, false, System.currentTimeMillis());
    }

    private static String safe(String s) {
        return s == null ? "" : s.trim();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getTags() {
        return tags;
    }

    public boolean isDone() {
        return done;
    }

    public boolean isPinned() {
        return pinned;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setTitle(String title) {
        this.title = safe(title);
    }

    public void setContent(String content) {
        this.content = safe(content);
    }

    public void setTags(String tags) {
        this.tags = safe(tags);
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }

    /** 更新最后修改时间。 */
    public void touch() {
        this.updatedAt = System.currentTimeMillis();
    }

    /** 关键字匹配标题、内容或标签（忽略大小写）。 */
    public boolean matches(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return true;
        }
        String k = keyword.trim().toLowerCase();
        return title.toLowerCase().contains(k)
                || content.toLowerCase().contains(k)
                || tags.toLowerCase().contains(k);
    }

    public String formatTime() {
        return TIME_FORMAT.format(
                LocalDateTime.ofInstant(Instant.ofEpochMilli(updatedAt), ZoneId.systemDefault()));
    }

    /** 转成一行文本，字段之间用制表符分隔。 */
    public String toLine() {
        return id + "\t" + escape(title) + "\t" + escape(content) + "\t" + escape(tags)
                + "\t" + done + "\t" + pinned + "\t" + updatedAt;
    }

    /** 从一行文本还原，格式不对返回 null。 */
    public static Memo fromLine(String line) {
        String[] parts = line.split("\t", -1);
        if (parts.length != 7) {
            return null;
        }
        try {
            return new Memo(
                    Integer.parseInt(parts[0]),
                    unescape(parts[1]),
                    unescape(parts[2]),
                    unescape(parts[3]),
                    Boolean.parseBoolean(parts[4]),
                    Boolean.parseBoolean(parts[5]),
                    Long.parseLong(parts[6]));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\")
                .replace("\t", "\\t")
                .replace("\n", "\\n")
                .replace("\r", "");
    }

    private static String unescape(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' && i + 1 < s.length()) {
                char next = s.charAt(++i);
                if (next == 'n') {
                    sb.append('\n');
                } else if (next == 't') {
                    sb.append('\t');
                } else {
                    sb.append(next);    // \\ 等未知转义按字面处理
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
