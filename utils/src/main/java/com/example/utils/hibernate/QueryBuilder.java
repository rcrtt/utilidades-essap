package com.example.utils.hibernate;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class QueryBuilder {

    private final List<String> partes = new ArrayList<>();
    private final MapSqlParameterSource parametros = new MapSqlParameterSource();

    public QueryBuilder add(String sentence) {
        partes.add(sentence);
        return this;
    }

    public QueryBuilder addIf(Supplier<Boolean> condition, String sentence) {
        if (condition.get()) {
            partes.add(sentence);
        }
        return this;
    }

    public QueryBuilder paramIf(String key, Object value) {
        if (value != null) {
            parametros.addValue(key, value);
        }
        return this;
    }

    public <T> List<T> buildAndFetch(NamedParameterJdbcTemplate jdbc,
                                     RowMapper<T> rowMapper) {
        String sql = String.join(" ", partes);
        return jdbc.query(sql, parametros, rowMapper);
    }

    public <T> List<T> buildAndFetch(NamedParameterJdbcTemplate jdbc,
                                     RowMapper<T> rowMapper,
                                     int pageNumber, int pageSize) {
        partes.add(" LIMIT :pageSize OFFSET :pageOffset");
        parametros.addValue("pageSize", pageSize);
        parametros.addValue("pageOffset", pageNumber * pageSize);

        String sql = String.join(" ", partes);
        return jdbc.query(sql, parametros, rowMapper);
    }

    public <T> T buildAndFetchOne(NamedParameterJdbcTemplate jdbc, Class<T> type) {
        String sql = String.join(" ", partes);
        return jdbc.queryForObject(sql, parametros, type);
    }
}
