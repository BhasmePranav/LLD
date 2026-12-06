# SRP Mandatory Checklist

- A class should have only one primary responsibility.
- A class should change for only one reason.
- Separate employee data from business operations.
- Move salary logic into a salary-calculation class.
- Move payslip formatting/output into a payslip class.
- Move database operations into a persistence/database class.
- Do not mix calculation, printing, persistence, and validation in one class.
- Keep each method focused on one clear task.
- Do not store temporary calculation values in instance variables.
- Separate independent policies that may change independently.
- Use constructor orchestration only to coordinate responsibilities.
- Ask: “What is this class responsible for?”
- Ask: “If this requirement changes, which class will change?”
