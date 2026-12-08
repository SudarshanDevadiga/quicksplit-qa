# Defect Report – QuickSplit v1.0

| ID | Title | Module | Severity | Priority | Status |
|----|-------|--------|----------|----------|--------|
| DEF-001 | API endpoints do not verify the login token | Authentication | High | High | Open |
| DEF-002 | Duplicate member names accepted in a group | Create Group | Medium | Medium | Open |
| DEF-003 | Scientific notation (e.g. `1e3`) accepted as an amount | Input Validation | Low | Low | Open |
| DEF-004 | Expense description rendered as raw HTML (XSS) | Add/Edit Expense | High | High | Open |

---
### DEF-001 – API endpoints do not verify the login token
- **Environment:** Chrome (latest), Windows/Linux, QuickSplit v1.0, `http://localhost:3000`
- **Steps to reproduce:**
  1. Without logging in, run `curl http://localhost:3000/api/groups`
- **Expected:** `401 Unauthorized`
- **Actual:** `200 OK` with all group data returned
- **Linked requirement / test:** FR-01 / TC01, JM01
- **Evidence:** attach curl output / screenshot

### DEF-002 – Duplicate member names accepted
- **Steps:** Login → Create Group with members `Alice,Alice,Bob` → Add expense paid by Alice
- **Expected:** Validation error “Member names must be unique”
- **Actual:** Group is created; Alice's balance is calculated incorrectly (counted twice in the split)
- **Linked:** FR-02 / TC02

### DEF-003 – Scientific notation accepted as amount
- **Steps:** Add expense with amount `1e3`
- **Expected:** Error “Amount must be a valid number”
- **Actual:** Saved as 1000
- **Linked:** FR-04 / TC04

### DEF-004 – Stored XSS in expense description
- **Steps:** Add expense with description `<img src=x onerror=alert(1)>`
- **Expected:** Text is displayed literally
- **Actual:** HTML is interpreted and the script executes
- **Linked:** FR-03, FR-05 / TC03, TC05

> Add any new defects you find while running the suite (e.g. a failing TC with its Extent screenshot) in the same format.
