# Day 12 — Spring Design Patterns

## Dependency Injection (DI) and IoC
DI supplies dependencies to a class instead of the class creating them with `new`. IoC is the broader principle of handing object creation and wiring to the framework. DI is a common way to implement IoC. DIP is a SOLID principle: depend on abstractions.

```java
@Service
class OrderService {
    private final OrderRepository repository;

    OrderService(OrderRepository repository) {
        this.repository = repository;
    }
}
```
Spring creates and injects the repository bean. Common annotations include `@Component`, `@Service`, and `@Repository`.

## Proxy Pattern
A proxy stands in front of a target object and intercepts/enhances calls.

```java
@Service
class PaymentService {
    @Transactional
    public void makePayment() {
        // Update payment and order
    }
}
```
Conceptually, Spring's proxy starts a transaction, invokes the target method, then commits or rolls back.

Spring examples: `@Transactional`, `@Cacheable`, `@Async`, Spring AOP.

Interview traps:
- Proxy-based advice generally applies to calls that pass through the proxy.
- Self-invocation (one method calling another on `this`) usually bypasses the proxy.
- Spring commonly uses JDK dynamic proxies or CGLIB proxies.

## Template Method and Spring Template APIs
GoF Template Method defines an algorithm skeleton in a base class and lets subclasses customize selected steps.

Spring template classes encapsulate repetitive infrastructure work and let application code provide task-specific callbacks.

```java
@Repository
class UserRepository {
    private final JdbcTemplate jdbcTemplate;

    UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public User findById(Long id) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM users WHERE id = ?",
            (rs, rowNum) -> new User(
                rs.getLong("id"),
                rs.getString("name")
            ),
            id
        );
    }
}
```
`JdbcTemplate` handles much of the JDBC plumbing, while the application supplies SQL and row mapping. Other examples: `TransactionTemplate` and `RestTemplate` (a template-style API).

Nuance: Spring template classes use callback-based customization; they are not necessarily textbook subclass-based GoF Template Method implementations.

## Repository Pattern
A repository abstracts data access so business logic does not need to know storage/query implementation details.

```java
@Repository
interface UserRepository extends JpaRepository<User, Long> {
}
```

```java
@Service
class UserService {
    private final UserRepository repository;

    UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User getUser(Long id) {
        return repository.findById(id).orElseThrow();
    }
}
```
Spring Data examples: `CrudRepository`, `JpaRepository`, `MongoRepository`. Spring Data provides implementations through runtime infrastructure/proxies for standard CRUD operations.

## Quick comparison

| Pattern/concept | Purpose | Spring example |
|---|---|---|
| DI / IoC | Supply dependencies; framework manages wiring | Constructor injection |
| Proxy | Intercept or enhance method calls | `@Transactional` |
| Template APIs | Encapsulate repetitive infrastructure work | `JdbcTemplate` |
| Repository | Abstract data access | `JpaRepository` |

## Interview-ready summary
“Spring uses dependency injection to manage and wire beans, proxies to implement features such as transactions and caching, template APIs to reduce repetitive infrastructure code, and repositories to abstract data access. These patterns keep application code modular and focused on business logic.”

## Interview checks
1. What is the difference between DI, IoC and DIP?
2. Why can self-invocation bypass `@Transactional`?
3. What repetitive work does `JdbcTemplate` handle?
4. What does Spring Data provide for a `JpaRepository` interface?

## Suggested Git branch
`day-12/spring-patterns`

## Suggested package
`day12.springpatterns`
