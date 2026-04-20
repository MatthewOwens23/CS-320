# CS-320 Portfolio Reflection

# How can I ensure that my code, program, or software is functional and secure?

I ensure that my code is functional and secure through thorough unit testing and input validation. In this course, I created JUnit tests that directly mapped to each requirement, including constraints such as field length, null values, and unique IDs. I tested both valid and invalid inputs to confirm that the system behaves correctly and handles errors properly. This included using exception testing to ensure invalid data is rejected.

Security is supported through strict input validation. Ensuring that fields cannot be null, limiting character lengths, and enforcing proper formats (such as a 10-digit phone number) helps prevent unexpected behavior or vulnerabilities. Additionally, achieving over 80% test coverage across all services increased confidence that most of the code was executed and verified. Combining strong validation with comprehensive testing helps ensure both functionality and security.

# How do I interpret user needs and incorporate them into a program?

I interpret user needs by translating requirements into clear, testable conditions. Instead of focusing only on implementation, I break down what the user expects the system to accomplish and turn those expectations into specific rules. For example, if a requirement states that a contact ID must be unique and no longer than 10 characters, I implement that rule in the code and create tests to verify it.

User needs are incorporated by aligning each feature with its requirement and ensuring traceability between requirements and test cases. In my projects, every constraint such as non-null fields, maximum lengths, and valid dates was tied to a unit test. This approach helps the final program reflect user expectations while ensuring all requirements are validated systematically.
# How do I approach designing software?

I approach software design by breaking problems into smaller, manageable components and focusing on clarity and maintainability. I separate functionality into classes, such as contact, task, and appointment services, which makes the system easier to understand and test. Each class is responsible for a specific role, following design principles like separation of concerns.

I also design with testing in mind. Before or during implementation, I consider how each requirement will be verified. This results in cleaner, more structured code that is easier to debug and maintain. I use techniques such as boundary value analysis and equivalence partitioning to guide both design and testing decisions.
Overall, my approach focuses on building reliable, maintainable software by combining structured design with thorough testing practices.
