package aula.tareas.mapper;

import aula.tareas.entity.TareaEntityJdbc;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class TareaRowMapperJdbc implements RowMapper<TareaEntityJdbc>{
        @Override
        public TareaEntityJdbc mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new TareaEntityJdbc(
                    rs.getLong("id"),
                    rs.getString("titulo")
            );
        }
    }

