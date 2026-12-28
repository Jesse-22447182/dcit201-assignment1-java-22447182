
\
- **Name & Student ID:** [Jesse Dylan Baffour Kyei] \'97 22447182\
- **Repo:** https://github.com/[your-username]/dcit201-assignment1-java-22447182\
\
## Run\
- `question1`: `javac *.java && java WalletTest`\
- `question2`: `javac *.java && java VehicleTest`\
- `question3`: `javac *.java && java PayrollTest`\
- `question4`: `javac *.java && java NotificationTest`\
\
## Answers\
- **Q1 (`setBalance` / `getPin` / `public balance`):** No `setBalance()` so rules (PIN, `DAILY_LIMIT`, transaction count) can't be bypassed; no `getPin()` so PINs aren't leaked; public `balance` lets callers corrupt or drain funds without checks or audit logs.\
- **Q2 (Hierarchy & `getRegistrationNumber`):** `Vehicle` -> `Trotro`, `Taxi`, `IntercityBus` -> `VipBus`. Overriding `getRegistrationNumber()` fails (`overridden method is final`) because it protects the ID from being spoofed.\
- **Q3 (Polymorphism):** Overloaded `calculateBonus` is compile-time; overridden `calculatePay`/`getRole`/`toString` is runtime. `Employee[]` prints each role via dynamic dispatch at runtime.\
- **Q4 (Abstraction):** `new Notification(...)` fails (`Notification is abstract; cannot be instantiated`). `Notification` is an abstract class for shared state/template logic; `Schedulable` is an interface for optional capability.\
\
## AI Usage\
Used Gemini to draft code, tests, and README structure; reviewed and saved in the repo.}