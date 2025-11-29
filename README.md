# LeetCode Practice Workspace (Java)

This workspace is designed to help you practice algorithm problems with guided learning using **Java**.

## Project Setup

This is a **Maven** project with JUnit 5 for testing.

### Prerequisites
- Java 17 or higher
- Maven 3.6+ (or use your IDE's built-in Maven)

### Building the Project
```bash
mvn clean compile
```

### Running Tests
```bash
mvn test
```

### Running a Specific Test
```bash
mvn test -Dtest=TwoSumTest
```

## Directory Structure

```
leetcode-practice/
├── pom.xml                           # Maven configuration
├── src/
│   ├── main/java/problems/           # Your solution classes
│   │   └── TwoSum.java               # Example: solution class
│   └── test/java/problems/           # JUnit test classes
│       └── TwoSumTest.java           # Example: test class
├── notes/                            # Problem descriptions & notes
│   └── two_sum_notes.md              # Problem constraints, examples, approach
└── explanations/                     # Post-solve analysis
    └── two_sum_explanation.md        # Deep dive, complexity, patterns
```

## Workflow

1. **Setup** - Create problem notes in `notes/` with constraints and examples
2. **Solve** - Write your solution class in `src/main/java/problems/`
3. **Test** - Create JUnit tests in `src/test/java/problems/` and run with `mvn test`
4. **Learn** - Review detailed explanations in `explanations/`

## Naming Conventions

- **Solution classes**: PascalCase (e.g., `TwoSum.java`, `ValidParentheses.java`)
- **Test classes**: `<ProblemName>Test.java` (e.g., `TwoSumTest.java`)
- **Notes**: snake_case (e.g., `two_sum_notes.md`)
- **Explanations**: snake_case (e.g., `two_sum_explanation.md`)

## Quick Start Example

See the example problem structure:
- Solution: `src/main/java/problems/TwoSum.java`
- Tests: `src/test/java/problems/TwoSumTest.java`
- Notes: `notes/two_sum_notes.md`

Happy coding! 🚀
