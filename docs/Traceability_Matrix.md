# Requirements Traceability Matrix (RTM) – QuickSplit

| Req ID | Requirement | Selenium Test | Cypress Test | JMeter Test | Defects Linked | Status |
|--------|-------------|---------------|--------------|-------------|----------------|--------|
| FR-01 | User Authentication | TC01 `tc01_validLogin` | CY01 invalid login | JM01 Login Load | DEF-001 | Covered |
| FR-02 | Create Expense Group | TC02 `tc02_createGroup` | – | JM02 Create Group | DEF-002 | Covered |
| FR-03 | Add Expense | TC03 `tc03_addExpense` | – | JM02 Add Expense | DEF-004 | Covered |
| FR-04 | Input Validation | TC04 `tc04_inputValidation` | CY01 (login validation) | – | DEF-003 | Covered |
| FR-05 | Edit and Delete Expense | TC05 `tc05_editAndDeleteExpense` | – | – | DEF-004 | Covered |
| FR-06 | Settle Up Balance | TC06 `tc06_settleUp` | – | JM02 Balances / JM03 Read | – | Covered |

**Non-functional:** Performance (login, write, read-spike) → JM01, JM02, JM03.
