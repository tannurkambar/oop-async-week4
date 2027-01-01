Feature             | Inheritance (IS-A)            | Composition (Strong HAS-A)      | Aggregation (Weak HAS-A)
--------------------|-------------------------------|---------------------------------|---------------------------------
Relationship        | Parent-child class hierarchy  | Whole owns part (exclusive)     | Whole uses part (shared)
Java Keyword / Form | extends                       | Field inside class (often final)| Field passed via setter/ctor
Lifecycle           | Subclass is part of type      | Part cannot exist without whole | Parts survive independently
Coupling            | Tight coupling                | Tight-to-moderate coupling      | Loose coupling
Code Reuse          | Reuses fields & methods       | Delegates work to owned object  | Shares existing objects
Example (Dorm)      | Student extends Person        | Room owns Lock/KeyCard         | Dormitory has Resident objects
