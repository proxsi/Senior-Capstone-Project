import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * Java 版备忘录（控制台程序）。
 * 功能：新建、查看、搜索、完成标记、置顶、编辑、删除，数据保存到本地文件。
 */
public class MemoApp {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final MemoStore STORE = new MemoStore("memos.tsv");
    private static final List<Memo> MEMOS = new ArrayList<>();

    public static void main(String[] args) {
        MEMOS.addAll(STORE.load());

        System.out.println("=== Java 备忘录 ===");
        System.out.println("数据文件：" + STORE.getPath());
        System.out.println("当前共 " + MEMOS.size() + " 条备忘");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("请选择操作（0-7）：");
            switch (choice) {
                case 1:
                    addMemo();
                    break;
                case 2:
                    listMemos("");
                    break;
                case 3:
                    searchMemos();
                    break;
                case 4:
                    toggleDone();
                    break;
                case 5:
                    togglePinned();
                    break;
                case 6:
                    editMemo();
                    break;
                case 7:
                    deleteMemo();
                    break;
                case 0:
                    STORE.save(MEMOS);
                    System.out.println("已保存，再见。");
                    running = false;
                    break;
                default:
                    System.out.println("无效的选项，请输入 0-7。");
            }
        }
        SCANNER.close();
    }

    // ---------- 菜单 ----------

    private static void printMenu() {
        System.out.println();
        System.out.println("1. 新建备忘     2. 查看全部     3. 搜索");
        System.out.println("4. 完成/取消完成  5. 置顶/取消置顶  6. 编辑");
        System.out.println("7. 删除备忘     0. 退出");
    }

    // ---------- 各功能 ----------

    private static void addMemo() {
        String title = readLine("标题（必填）：");
        if (title.isEmpty()) {
            System.out.println("标题不能为空，已取消。");
            return;
        }
        String content = readLine("内容（可留空）：");
        String tags = readLine("标签（用逗号分隔，可留空）：");

        Memo memo = Memo.create(nextId(), title, content, tags);
        MEMOS.add(memo);
        STORE.save(MEMOS);
        System.out.println("已新建：#" + memo.getId() + " " + memo.getTitle());
    }

    private static void searchMemos() {
        String keyword = readLine("搜索关键字：");
        if (keyword.isEmpty()) {
            System.out.println("关键字为空，已显示全部。");
        }
        listMemos(keyword);
    }

    private static void listMemos(String keyword) {
        List<Memo> result = new ArrayList<>();
        for (Memo memo : MEMOS) {
            if (memo.matches(keyword)) {
                result.add(memo);
            }
        }

        if (result.isEmpty()) {
            System.out.println(MEMOS.isEmpty() ? "还没有备忘，先新建一条吧。" : "没有匹配的备忘。");
            return;
        }

        sort(result);
        System.out.println("--- 共 " + result.size() + " 条 ---");
        for (Memo memo : result) {
            printMemo(memo);
        }
    }

    private static void toggleDone() {
        Memo memo = requireMemo("输入要标记的备忘编号：");
        if (memo == null) {
            return;
        }
        memo.setDone(!memo.isDone());
        memo.touch();
        STORE.save(MEMOS);
        System.out.println(memo.isDone() ? "已标记完成：" + memo.getTitle() : "已恢复为待办：" + memo.getTitle());
    }

    private static void togglePinned() {
        Memo memo = requireMemo("输入要置顶的备忘编号：");
        if (memo == null) {
            return;
        }
        memo.setPinned(!memo.isPinned());
        MEMOS.remove(memo);
        MEMOS.add(memo);        // 保持列表顺序不影响，排序时以 pinned 为准
        memo.touch();
        STORE.save(MEMOS);
        System.out.println(memo.isPinned() ? "已置顶：" + memo.getTitle() : "已取消置顶：" + memo.getTitle());
    }

    private static void editMemo() {
        Memo memo = requireMemo("输入要编辑的备忘编号：");
        if (memo == null) {
            return;
        }
        System.out.println("（直接回车表示保持不变）");

        String title = readLine("新标题 [" + memo.getTitle() + "]：");
        if (!title.isEmpty()) {
            memo.setTitle(title);
        }

        String content = readLine("新内容 [" + memo.getContent() + "]：");
        if (!content.isEmpty()) {
            memo.setContent(content);
        }

        String tags = readLine("新标签 [" + memo.getTags() + "]：");
        if (!tags.isEmpty()) {
            memo.setTags(tags);
        }

        memo.touch();
        STORE.save(MEMOS);
        System.out.println("已保存修改：#" + memo.getId() + " " + memo.getTitle());
    }

    private static void deleteMemo() {
        Memo memo = requireMemo("输入要删除的备忘编号：");
        if (memo == null) {
            return;
        }
        String answer = readLine("确定删除「" + memo.getTitle() + "」吗？(y/N)：");
        if (!answer.equalsIgnoreCase("y")) {
            System.out.println("已取消删除。");
            return;
        }
        MEMOS.remove(memo);
        STORE.save(MEMOS);
        System.out.println("已删除：" + memo.getTitle());
    }

    // ---------- 工具方法 ----------

    /** 读取编号并查找备忘，找不到时给出提示并返回 null。 */
    private static Memo requireMemo(String prompt) {
        int id = readInt(prompt);
        for (Memo memo : MEMOS) {
            if (memo.getId() == id) {
                return memo;
            }
        }
        System.out.println("没有编号为 #" + id + " 的备忘。");
        return null;
    }

    private static int nextId() {
        int max = 0;
        for (Memo memo : MEMOS) {
            if (memo.getId() > max) {
                max = memo.getId();
            }
        }
        return max + 1;
    }

    /** 置顶优先 → 未完成优先 → 更新时间倒序。 */
    private static void sort(List<Memo> memos) {
        memos.sort(new Comparator<Memo>() {
            @Override
            public int compare(Memo a, Memo b) {
                if (a.isPinned() != b.isPinned()) {
                    return a.isPinned() ? -1 : 1;
                }
                if (a.isDone() != b.isDone()) {
                    return a.isDone() ? 1 : -1;
                }
                return Long.compare(b.getUpdatedAt(), a.getUpdatedAt());
            }
        });
    }

    private static void printMemo(Memo memo) {
        StringBuilder head = new StringBuilder();
        head.append("#").append(memo.getId()).append("  ");
        if (memo.isPinned()) {
            head.append("[置顶] ");
        }
        head.append(memo.getTitle());
        if (memo.isDone()) {
            head.append("  (已完成)");
        }
        System.out.println(head);

        if (!memo.getContent().isEmpty()) {
            System.out.println("      " + memo.getContent());
        }
        if (!memo.getTags().isEmpty()) {
            System.out.println("      标签：" + memo.getTags());
        }
        System.out.println("      " + memo.formatTime());
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            return "";
        }
        return SCANNER.nextLine().trim();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (true) {
            if (!SCANNER.hasNextLine()) {
                return 0;       // 输入结束，当作退出
            }
            String line = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("请输入数字：");
            }
        }
    }
}
