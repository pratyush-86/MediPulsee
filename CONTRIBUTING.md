# Contributing

1. Clone the repo: `git clone <repo-url>`
2. Create a feature branch from `main`: `git checkout -b feature/<short-name>`
3. Make small commits with clear messages, e.g. `Add BMI calculator to patient dashboard`
4. Run the tests before pushing: `mvn test`
5. Push the branch and open a **Pull Request** to `main`
6. At least one other teammate reviews the PR before it is merged

## Code standards
- Every class and public method has a short Javadoc comment
- One responsibility per class: model / dao / service / servlet / util
- All SQL goes through `PreparedStatement` in the DAO layer
- New logic gets a unit test in `src/test/java`
