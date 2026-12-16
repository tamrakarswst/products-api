DigitalProductTest checks that negative prices are rejected and that discounts are only accepted from 0 to 0.20, while ProductServiceTest and InMemoryProductRepositoryTest cover the service's find, add and delete behaviour and the repository's storage.

ProductRepository is mocked in ProductServiceTest, so a failure there points to the service logic or the test setup, not to real storage.

Coverage showed 77% of lines in ProductService, with findByName still untested.