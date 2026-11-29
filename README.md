# Proof & Profit
## Android Application Development – Module 5
**Developer:** Amanda Moan  
**University:** Saint Leo University  
**Course:** COM-437 – Android App Development  
**Project Activity Submission:** 3  
**Current Version:** 0.3.0  

## Project Overview

Proof & Profit is an Android application designed to help home bakers and small bakery owners manage customer orders, ingredient expenses, baking schedules, and profits in one convenient location.

As a small bakery owner, I understand the challenges of managing customer orders while tracking expenses and maintaining profitability. The purpose of this application is to simplify daily business operations through an organized, accessible, and user-friendly platform.

## Project Objectives

- Simplify customer order management.
- Track ingredient and production expenses.
- Calculate estimated revenue and profits.
- Organize baking schedules and customer pickup dates.
- Provide a user-friendly dashboard.
- Reduce the need for handwritten records and multiple spreadsheets.

## Target Audience

The intended users of Proof & Profit include:

- Home bakers
- Cottage bakery owners
- Small bakery businesses
- Independent food entrepreneurs

## Application Features

The following features represent the planned functionality of the application:

### Dashboard
- Display upcoming customer orders.
- Provide an overview of revenue and expenses.
- Display estimated profits.
- Highlight upcoming baking and pickup dates.

### Order Management
- Add new customer orders.
- Record customer contact information.
- Track product quantities and prices.
- Update order status.
- Organize customer pickup dates.

### Expense Tracking
- Record ingredient costs.
- Track packaging expenses.
- Calculate estimated production costs.

### Profit Calculator
- Calculate total sales revenue.
- Subtract recorded business expenses.
- Display estimated profits.

### Baking Schedule
- Organize upcoming orders.
- Track production deadlines.
- Plan customer pickups.

## Module 5 Project Progress

During this module, my focus has been on refining the project outline and developing a more organized approach to application architecture, database requirements, and business functionality.

The updated project plan identifies the information necessary to manage customer orders, ingredient expenses, and profit calculations. These improvements will help establish a foundation for implementing the application's core features.

A well-organized application architecture can improve reliability, maintainability, and scalability by separating the user interface from application data and business logic (Android Developers, n.d.-a).

## Application Architecture

Proof & Profit is planned around two primary application layers:

### User Interface Layer
Responsible for displaying information, managing navigation, and receiving user input.

### Data Layer
Responsible for managing customer orders, ingredient expenses, and other business records.

Separating these responsibilities will make the application easier to maintain, test, and update as additional features are introduced.

## Database Planning

The proposed database will organize information into the following categories:

| Category | Data Fields |
|---|---|
| Customers | Customer ID, name, phone number |
| Orders | Order ID, product, quantity, price, pickup date |
| Expenses | Expense ID, ingredient, quantity, cost |
| Products | Product ID, product name, selling price |
| Schedule | Order ID, baking date, pickup date |

Room is being considered for local database management because it provides an abstraction layer over SQLite and supports structured data storage within Android applications (Android Developers, n.d.-b).

## Version Changelog

### Version 0.1.0 – Previous Development
- Established the business concept.
- Identified the target audience.
- Created the initial project outline.
- Identified the primary application features.

### Version 0.2.0 – Previous Development
- Developed the initial application wireframe.
- Established the dashboard layout.
- Planned navigation between application screens.
- Identified order management and financial tracking requirements.

### Version 0.3.0 – Current Module 5 Update
- Expanded the project outline.
- Updated project documentation.
- Refined application architecture requirements.
- Identified proposed database tables and fields.
- Established profit calculation requirements.
- Developed a functional testing plan.
- Added a version changelog to track development.

### Version 0.4.0 – Future Development
- Implement customer order entry.
- Develop local database functionality.
- Implement expense tracking.
- Develop automated profit calculations.
- Test navigation and user input.
- Identify and correct programming errors.

### Version 1.0.0 – Final Release
- Complete core application functionality.
- Conduct final application testing.
- Resolve identified errors.
- Update GitHub documentation.
- Prepare the final program for Module 8 submission.

## Testing Plan

The following tests are planned to evaluate application functionality:

| Test | Expected Result |
|---|---|
| Add customer order | Order information is saved correctly |
| Enter ingredient expense | Expense is recorded accurately |
| Calculate profit | Revenue minus expenses is calculated correctly |
| Navigate between screens | Selected screens open correctly |
| Submit incomplete information | Appropriate validation message appears |
| Restart application | Previously saved information remains available |

For example, if a bakery generates $200 in sales and records $75 in expenses, the application should display an estimated profit of $125.

## Development Timeline

| Module | Development Focus |
|---|---|
| Module 1 | Business concept and project outline |
| Module 2 | Application planning and code structure |
| Module 3 | Android development environment |
| Module 4 | Application design and navigation |
| Module 5 | Architecture, database planning, and documentation |
| Module 6 | Core functionality and communication features |
| Module 7 | Testing, code updates, and GitHub submission |
| Module 8 | Final application submission |

## Development Tools

- Android Studio
- Android SDK
- Java
- XML
- SQLite / Room (planned)
- Git
- GitHub

## Future Improvements

Future versions of Proof & Profit may include:

- Customer pickup reminders.
- Automated ingredient inventory tracking.
- Recipe cost calculations.
- Monthly sales reports.
- Exportable financial summaries.
- Optional cloud backup.

These features may provide additional value as the application develops beyond its initial release.

## Conclusion

The development of Proof & Profit has helped me understand how application design, architecture, and database management work together to support business operations.

As a small bakery owner, I believe this application could provide a practical solution to many of the challenges associated with managing a growing business. My focus moving forward will be implementing the core features, testing application functionality, and preparing the final program for Module 8.

## Project Links

**GitHub Repository:**  
https://github.com/amoan02/Proof-and-Profit

**Project Wiki:**  
https://github.com/amoan02/Proof-and-Profit/wiki

## References

Android Developers. (n.d.-a). *Guide to app architecture*.  
https://developer.android.com/topic/architecture

Android Developers. (n.d.-b). *Save data in a local database using Room*.  
https://developer.android.com/training/data-storage/room

GitHub. (n.d.). *Hello World*. GitHub Docs.  
https://docs.github.com/en/get-started/start-your-journey/hello-world
