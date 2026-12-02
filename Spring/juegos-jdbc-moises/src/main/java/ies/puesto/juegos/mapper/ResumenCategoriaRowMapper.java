package ies.puesto.juegos.mapper;

import ies.puesto.juegos.model.ResumenCategoria;
import org.springframework.jdbc.core.RowMapper;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

final public class ResumenCategoriaRowMapper implements RowMapper<ResumenCategoria> {
    @Override
    public ResumenCategoria mapRow(ResultSet rs, int rowNum) {
        try {
            return new ResumenCategoria(rs.getString("categoria"), rs.getLong("total"));
        } catch (SQLException e) {
            throw new IllegalArgumentException("Error en RowMapper"); //
        }

    }

}
