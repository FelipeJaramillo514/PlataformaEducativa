This package contains implementations of the required GoF patterns in the educational platform context.

- Factory Method: Create heterogeneous learning resources (video, article, quiz) via creators in `factory/`. Solves the need to instantiate complex objects without coupling client code to concrete classes.
- Prototype: Deep clone course templates with lessons to quickly create new offerings without rebuilding complex graphs (`prototype/`). Demonstrates performance and simplicity benefits when duplicating aggregates.
- Facade: `LearningFacade` simplifies multi-step workflows like enrollment, course duplication, publishing and material rendering by exposing a single API over several services and patterns.
- Mediator: `ClassroomMediator` decouples Student, Instructor and Notifier components, centralizing message routing for questions/answers and notifications.

