package id.co.bni.it_asset_api.repository;

import id.co.bni.it_asset_api.dto.AssetSummaryResponse;
import id.co.bni.it_asset_api.model.Asset;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

@Repository
public class AssetRepository {

    private final JdbcTemplate jdbcTemplate;

    public AssetRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Asset> assetRowMapper = (rs, rowNum) -> new Asset(
            rs.getLong("ID"),
            rs.getString("NAME"),
            rs.getString("STATUS")
    );

    public List<Asset> findAll() {
        String sql = "SELECT ID, NAME, STATUS FROM IT_ASSET ORDER BY ID";
        return jdbcTemplate.query(sql, assetRowMapper);
    }

    public Optional<Asset> findById(Long id) {
        String sql = "SELECT ID, NAME, STATUS FROM IT_ASSET WHERE ID = ?";
        return jdbcTemplate.query(sql, assetRowMapper, id).stream().findFirst();
    }

    public AssetSummaryResponse getSummary() {
        String sql = """
                SELECT
                    COALESCE(SUM(CASE WHEN STATUS = 'UP' THEN 1 ELSE 0 END), 0) AS UP_COUNT,
                    COALESCE(SUM(CASE WHEN STATUS = 'DOWN' THEN 1 ELSE 0 END), 0) AS DOWN_COUNT,
                    COUNT(*) AS TOTAL_COUNT
                FROM IT_ASSET
                """;
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> new AssetSummaryResponse(
                rs.getLong("UP_COUNT"),
                rs.getLong("DOWN_COUNT"),
                rs.getLong("TOTAL_COUNT")
        ));
    }

    public Asset save(String name, String status) {
        String sql = "INSERT INTO IT_ASSET (NAME, STATUS) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            // Wajib sebutkan kolom {"ID"} agar Oracle mengembalikan angka ID, bukan ROWID
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"ID"});
            ps.setString(1, name);
            ps.setString(2, status);
            return ps;
        }, keyHolder);

        Number generatedId = keyHolder.getKey();
        Long id = (generatedId != null) ? generatedId.longValue() : null;
        return new Asset(id, name, status);
    }

    public int update(Long id, String name, String status) {
        String sql = "UPDATE IT_ASSET SET NAME = ?, STATUS = ? WHERE ID = ?";
        return jdbcTemplate.update(sql, name, status, id);
    }

    public int deleteById(Long id) {
        String sql = "DELETE FROM IT_ASSET WHERE ID = ?";
        return jdbcTemplate.update(sql, id);
    }
}