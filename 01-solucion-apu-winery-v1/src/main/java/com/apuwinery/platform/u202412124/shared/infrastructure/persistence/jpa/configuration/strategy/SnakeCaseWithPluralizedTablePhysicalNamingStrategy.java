package com.apuwinery.platform.u202412124.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import static io.github.encryptorcode.pluralize.Pluralize.pluralize;

/**
 * Physical naming strategy that converts every database object name to snake_case
 * and pluralizes table names (e.g. {@code WineBatch} becomes {@code wine_batches}).
 * The {@code PersistenceEntity} suffix of persistence entity classes is removed.
 *
 * @author Juan Diego Flores Rios
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {

    private static final String PERSISTENCE_ENTITY_SUFFIX = "PersistenceEntity";

    @Override
    public Identifier toPhysicalCatalogName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(identifier);
    }

    @Override
    public Identifier toPhysicalSchemaName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(identifier);
    }

    /**
     * Converts a table name to plural snake_case.
     *
     * @param identifier      the logical identifier
     * @param jdbcEnvironment the JDBC environment
     * @return the physical identifier
     */
    @Override
    public Identifier toPhysicalTableName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(toPlural(removeSuffix(identifier)));
    }

    @Override
    public Identifier toPhysicalSequenceName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(identifier);
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return toSnakeCase(identifier);
    }

    private Identifier removeSuffix(Identifier identifier) {
        if (identifier == null) return null;
        var name = identifier.getText();
        if (name.endsWith(PERSISTENCE_ENTITY_SUFFIX))
            name = name.substring(0, name.length() - PERSISTENCE_ENTITY_SUFFIX.length());
        return Identifier.toIdentifier(name, identifier.isQuoted());
    }

    private Identifier toSnakeCase(Identifier identifier) {
        if (identifier == null) return null;
        var newName = identifier.getText()
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase();
        return Identifier.toIdentifier(newName, identifier.isQuoted());
    }

    private Identifier toPlural(Identifier identifier) {
        if (identifier == null) return null;
        var text = identifier.getText();
        var snake = text.replaceAll("([a-z0-9])([A-Z])", "$1_$2").toLowerCase();
        var lastUnderscore = snake.lastIndexOf('_');
        var plural = lastUnderscore < 0
                ? pluralize(snake)
                : snake.substring(0, lastUnderscore + 1) + pluralize(snake.substring(lastUnderscore + 1));
        return Identifier.toIdentifier(plural, identifier.isQuoted());
    }
}
