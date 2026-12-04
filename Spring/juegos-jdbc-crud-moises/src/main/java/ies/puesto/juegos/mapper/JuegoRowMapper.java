package ies.puesto.juegos.mapper;

import ies.puesto.juegos.entity.JuegoEntity;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class JuegoRowMapper implements RowMapper<JuegoEntity> {
    @Override
    public JuegoEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
