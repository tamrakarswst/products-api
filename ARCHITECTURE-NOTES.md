# Architecture Notes

## Layer audit

- A — Pass. No controller references a repository.
- B — Pass. ProductService uses no HTTP classes.
- C — Fixed. The product-type selection (if/else on the JSON fields) moved from ProductController.addProduct to ProductFactory, so the controller method is now one line that calls one service method.
- D — Pass. ProductService throws ProductNotFoundException, and only GlobalExceptionHandler (@RestControllerAdvice) turns it into a 404. No controller builds a 404 itself.
- E — Pass. ProductService depends on the ProductRepository interface, not InMemoryProductRepository.
- F — Pass. Constructor injection is used everywhere, with no field @Autowired and no "new" for services or repositories.
- G — Pass. Fields in the service, controller and exception handler are final collaborators. The only mutable state is the store map inside InMemoryProductRepository, which is the data itself.

## Architecture rationale

### 1. Name the architecture

The application uses a three-layer architecture. ProductController handles HTTP only and passes each request to one ProductService method. ProductService holds the business logic, and the repository layer stores the data behind the ProductRepository interface, implemented by InMemoryProductRepository. ProductFactory builds the right Product subclass from the request JSON, and GlobalExceptionHandler turns ProductNotFoundException into a 404.

### 2. Justify it with a quality

ProductService depends on the ProductRepository interface rather than a concrete class and receives it through its constructor (Dependency Injection, with the Repository pattern behind it). Coupling between the business logic and storage is therefore low. Each class has one job, which gives high cohesion: the controller never touches storage, and the service never uses HTTP classes.

### 3. Show the evidence

Figure 1 (class diagram) shows the service pointing only at the interface. Figure 2 (sequence diagram for POST /products) shows each request passing through every layer in order. ProductServiceTest replaces the repository with a Mockito mock, so the service is tested without real storage. ARCHITECTURE-NOTES.md records a seven-point layer audit, and Figure 3 is the Swagger UI screenshot of the documented endpoints.

### 4. State the trade-off

Storage is in-memory by design, to keep the focus on object-oriented design. The cost is that all data is lost when the application restarts, and it cannot scale across several servers. Moving to a database would mean writing a new ProductRepository implementation, with no change to ProductService.

## Self-audit (LO1–LO5)

| LO | Evidence | Status |
|----|----------|--------|
| LO1 | Product (abstract) with DigitalProduct and PhysicalProduct; getSummary overridden; Discountable interface; validation in setPrice | Done |
| LO2 | 201, 204 and 404 status codes; GlobalExceptionHandler; constructor injection | Done |
| LO3 | Layer audit above; ProductRepository interface; 18 tests including Mockito, but no @WebMvcTest | Not sure |
| LO4 | Architecture rationale above; TESTING-NOTES.md; sustainability and ethics points from Lecture 10 not yet written | Missing |
| LO5 | docs/diagrams (class and sequence); docs/images (Swagger); AI-use notes not yet written | Missing |

## Still to do

- Add one @WebMvcTest for ProductController (LO3), by 22 Dec 2026.
- Write the AI-use notes and the Lecture 10 sustainability and ethics points (LO4, LO5), by 23 Dec 2026.
- Fix POST for products with no type fields (plain Product is abstract) and re-check Swagger, by 24 Dec 2026.