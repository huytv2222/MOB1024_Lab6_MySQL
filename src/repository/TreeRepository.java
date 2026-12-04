package repository;

import entity.Tree;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Bài 4 – Repository cho bảng tree: làm Y HỆT StudentRepository.
 * Cho SV tự code trước, giảng viên chữa sau. Điểm khác duy nhất: cột parent_id cho phép NULL (node gốc).
 *
 * Bảng: tree(node_id INT AUTO_INCREMENT PK, node_name VARCHAR(100) NOT NULL, parent_id INT NULL, level INT NOT NULL)
 */
public class TreeRepository {

    /**
     * TODO (DEMO Bài 4):
     *   return new Tree(rs.getInt("node_id"), rs.getString("node_name"),
     *                   rs.getObject("parent_id", Integer.class),   // NULL -> null (getInt sẽ trả 0)
     *                   rs.getInt("level"));
     */
    private Tree mapRow(ResultSet rs) throws SQLException {
        // TODO: ánh xạ 1 dòng -> Tree
        return null;
    }

    /** TODO (DEMO Bài 4): SELECT node_id, node_name, parent_id, level FROM tree ORDER BY level, parent_id, node_id */
    public List<Tree> getAll() {
        List<Tree> list = new ArrayList<>();
        // TODO
        System.out.println("(Bài 4 – TreeRepository.getAll() chưa cài đặt)");
        return list;
    }

    /** TODO (DEMO Bài 4): SELECT ... WHERE node_id = ?  – không thấy trả về null */
    public Tree getById(int id) {
        // TODO
        return null;
    }

    /**
     * Lấy các node con trực tiếp của 1 node – Main dùng để in cây đệ quy.
     * TODO (DEMO Bài 4): SELECT ... WHERE parent_id = ? ORDER BY node_id
     */
    public List<Tree> getChildren(int parentId) {
        List<Tree> list = new ArrayList<>();
        // TODO
        return list;
    }

    /**
     * TODO (DEMO Bài 4): INSERT INTO tree (node_name, parent_id, level) VALUES (?, ?, ?)
     *   parent_id có thể null -> ps.setObject(2, t.getParentId(), Types.INTEGER);
     *   lấy id mới bằng RETURN_GENERATED_KEYS như StudentRepository.insert
     */
    public int insert(Tree t) {
        // TODO
        System.out.println("(Bài 4 – TreeRepository.insert() chưa cài đặt)");
        return -1;
    }

    /** TODO (DEMO Bài 4): UPDATE tree SET node_name = ?, parent_id = ?, level = ? WHERE node_id = ? */
    public boolean update(Tree t) {
        // TODO
        return false;
    }

    /** TODO (DEMO Bài 4): DELETE FROM tree WHERE node_id = ? */
    public boolean delete(int id) {
        // TODO
        return false;
    }

    /**
     * Bài 5 – AI sinh: đếm số node theo từng level.
     * TODO (DEMO Bài 5):
     *   SELECT level, COUNT(*) AS total FROM tree GROUP BY level ORDER BY level
     *   while (rs.next()) result.put(rs.getInt("level"), rs.getInt("total"));
     *   Hỏi SV: vì sao dùng LinkedHashMap? (giữ đúng thứ tự level mà SQL đã sắp)
     */
    public Map<Integer, Integer> countByLevel() {
        Map<Integer, Integer> result = new LinkedHashMap<>();
        // TODO
        System.out.println("(Bài 5 – countByLevel() chưa cài đặt)");
        return result;
    }
}
