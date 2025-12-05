package com.example.banking.infrastructure.driven.jdbc;

import com.example.banking.domain.model.Client;
import com.example.banking.domain.model.Client.Id;
import com.example.banking.domain.model.Client.Name;
import com.example.banking.domain.port.ClientRepository;
import com.example.banking.domain.usecase.ListClients;
import com.github.f4b6a3.ulid.Ulid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcClientRepository implements ClientRepository {
    private final NamedParameterJdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(JdbcClientRepository.class);

    public JdbcClientRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Client> MAPPER = (rs, rowNum) -> {
        Id id = Client.Id.from(rs.getString("id"));
        Name first = new Client.Name(rs.getString("firstname"));
        Name last = new Client.Name(rs.getString("lastname"));
        return new Client(id, first, last);
    };


    @Override
    public List<Client> findAll() {
        logger.info("Finding all clients");
        String sql = "SELECT id, firstname, lastname FROM clients";
        return jdbcTemplate.query(sql, MAPPER);
    }

    @Override
    public Client add(Client client) {
        String sql = """
            INSERT INTO clients(id, firstname, lastname)
            VALUES (:id, :firstName, :lastName)
        """;

        MapSqlParameterSource params = new MapSqlParameterSource()
            .addValue("id", client.id().id().toString())
            .addValue("firstName", client.firstName().value())
            .addValue("lastName", client.lastName().value());

        jdbcTemplate.update(sql, params);

        return client;
    }

    @Override
    public boolean existsBy(Name lastName, Name firstName) {
        String sql = """
            SELECT COUNT(1)
            FROM clients
            WHERE firstname = :firstName
              AND lastname = :lastName
        """;

        MapSqlParameterSource params = new MapSqlParameterSource()
            .addValue("firstName", firstName.value())
            .addValue("lastName", lastName.value());

            Integer count = jdbcTemplate.queryForObject(sql, params, Integer.class);
            return count != null && count > 0;
    }

    @Override
    public boolean existsBy(Id clientId) {
        String sql = """
            SELECT COUNT(1)
            FROM clients
            WHERE id = :id
        """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", clientId.id().toString());

        Integer count = jdbcTemplate.queryForObject(sql, params, Integer.class);
        return count != null && count > 0;
    }
}
