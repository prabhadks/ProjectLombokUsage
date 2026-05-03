# Project Lombok Usage in Java Automation Frameworks

This project demonstrates how Project Lombok can be used to reduce boilerplate code in Java automation frameworks.

## Covered Lombok Annotations

- `@Getter`
- `@Setter`
- `@Data`
- `@ToString`
- `@EqualsAndHashCode`
- `@NonNull`
- `@Builder`

## Examples Included

- Employee test data model using `@Data`
- Excluding fields from `toString()`, `equals()`, and `hashCode()`
- Organization model using `@Builder`
- Copying and modifying objects using `toBuilder = true`

## Build and Run Tests

```bash
mvn clean test
```

## Purpose

This project is created as a supporting example for a Medium article on using Project Lombok in Java automation frameworks.