import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * 备忘录的本地存储：全部数据保存成一个文本文件，一行一条。
 */
public class MemoStore {

    private final Path file;

    public MemoStore(String fileName) {
        this.file = Paths.get(fileName);
    }

    public String getPath() {
        return file.toAbsolutePath().toString();
    }

    /** 从文件读取全部备忘，文件不存在时返回空列表。 */
    public List<Memo> load() {
        List<Memo> memos = new ArrayList<>();
        if (!Files.exists(file)) {
            return memos;
        }
        try {
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                Memo memo = Memo.fromLine(line);
                if (memo != null) {
                    memos.add(memo);
                }
            }
        } catch (IOException e) {
            System.out.println("读取数据失败：" + e.getMessage());
        }
        return memos;
    }

    /** 把全部备忘写回文件，每次操作后调用一次，保证不丢数据。 */
    public void save(List<Memo> memos) {
        List<String> lines = new ArrayList<>();
        for (Memo memo : memos) {
            lines.add(memo.toLine());
        }
        try {
            Files.write(file, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("保存失败：" + e.getMessage());
        }
    }
}
