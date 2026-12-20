# CS 320: Software Testing, Automation, and Quality Assurance Portfolio

This repository showcases my work from CS 320, including the back-end **Contact Service** (`Contact.java`, `ContactService.java`, `ContactTest.java`, `ContactServiceTest.java`) from Project One and my **Summary and Reflections Report** from Project Two. Together, these artifacts demonstrate requirements-driven JUnit 5 unit testing, defensive programming, and quality assurance practices.

---

## Portfolio Reflection

### How can I ensure that my code, program, or software is functional and secure?
To ensure my software is both functional and secure, I combine defensive programming with thorough automated testing. Functionally, I write JUnit unit tests that verify normal "happy path" behavior alongside boundary conditions and invalid inputs—such as checking exact character limits, null values, and strict formatting rules like a 10-digit phone number. From a security and data-integrity standpoint, I validate all inputs before they are stored, make critical identifiers immutable (such as declaring `contactId` as `private final` with no setter), and throw exceptions immediately on invalid data so corrupted records can never enter the system. Pairing high code coverage with static reviews and regular regression testing ensures that new changes never silently break existing functionality.

### How do I interpret user needs and incorporate them into a program?
I start by breaking down customer requirements into a concrete checklist of functional rules, constraints, and edge cases before writing any code. Each requirement maps directly to a class attribute, validation rule, or service operation. For example, when the specification required unique contact IDs, non-null fields, and updates limited to specific attributes, I translated those rules directly into constructor/setter guards and dedicated `ContactService` methods. I then write test cases directly from that requirements checklist rather than from memory, which helps eliminate developer bias and guarantees that the finished program solves what the user actually asked for.

### How do I approach designing software?
I approach software design by prioritizing modularity, clarity, and maintainability. I separate data models (like `Contact`) from business logic and storage management (like `ContactService`) so each class has a single, clear responsibility. I also choose efficient data structures—such as using a `HashMap` keyed by ID for constant-time $O(1)$ lookups, additions, and deletions—and extract repeated validation checks into private helper methods to avoid duplicated code. Designing with testability in mind from the very beginning makes the code easier to verify, refactor, and scale without accumulating technical debt.

