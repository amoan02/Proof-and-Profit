# Module 5 – Project Progress and Version Changelog

**Developer:** Amanda Moan  
**University:** Saint Leo University  
**Course:** COM-437 – Android App Development  
**Application:** Proof & Profit  
**Project Activity Submission:** 3  
**Version:** 0.3.0  

## Project Overview

Proof & Profit is an Android application designed to help home bakers and small bakery owners manage customer orders, ingredient expenses, baking schedules, and profits.

As a small bakery owner, I understand the challenges of balancing production schedules, customer requests, and business expenses. My goal is to create an application that simplifies these responsibilities while providing an organized and accessible user experience.

## Updated Project Outline

### 1. Business Objectives
- Improve daily bakery operations.
- Simplify customer order management.
- Track ingredient and production expenses.
- Calculate estimated business profits.
- Organize baking schedules and customer pickups.

### 2. Application Design
- User-friendly dashboard.
- Consistent navigation between screens.
- Clear and readable interface.
- Organized order and expense information.
- Accessible design for users with different levels of technical experience.

### 3. Application Architecture

The proposed application architecture separates the user interface from data management and business calculations. This approach will make the application easier to maintain, test, and expand.

Android Developers (n.d.-a) explains that separating application responsibilities supports reliability and maintainability.

### 4. Database Development

The proposed database will include:

- Customer information.
- Customer orders.
- Product names and prices.
- Ingredient and packaging expenses.
- Baking and pickup schedules.

Room is being considered for local data storage because it provides structured database management within Android applications (Android Developers, n.d.-b).

### 5. Business Calculations

The application will calculate estimated profit using the following formula:

**Estimated Profit = Total Revenue - Recorded Expenses**

For example, if a bakery earns $200 in sales and records $75 in expenses, the estimated profit would be $125.

## Changes Made During Module 5

During this module, my focus was expanding the original project outline and establishing a more detailed development plan.

The current documentation updates include:

- Expanded application feature descriptions.
- Refined application architecture.
- Identified proposed database tables and data fields.
- Established revenue and expense calculation requirements.
- Developed a functional testing plan.
- Added a version changelog.
- Updated project documentation to prepare for future development.

These changes provide a clearer direction for implementing the application and evaluating its functionality before the final submission.

## Version Changelog

| Version | Status | Description |
|---|---|---|
| 0.1.0 | Previous | Established the business concept, target audience, and initial project outline. |
| 0.2.0 | Previous | Developed the initial wireframe, dashboard layout, and navigation plan. |
| 0.3.0 | Current | Expanded documentation, architecture planning, database requirements, and testing plans. |
| 0.4.0 | Future | Implement order management, expense tracking, and local database functionality. |
| 0.5.0 | Future | Test application functionality, improve usability, and resolve programming errors. |
| 1.0.0 | Final | Complete application development and prepare for Module 8 submission. |

## Application Testing Plan

| Feature | Expected Outcome |
|---|---|
| Customer order entry | Order information is recorded accurately. |
| Expense tracking | Ingredient and packaging expenses are recorded correctly. |
| Profit calculation | Revenue minus expenses produces the correct result. |
| Navigation | Users can move between application screens. |
| Input validation | Missing or incorrect information produces an appropriate message. |
| Data storage | Saved information remains available after restarting the application. |

## Future Development

### Module 6
- Develop core application functionality.
- Implement customer order entry.
- Explore customer communication and pickup reminders.

### Module 7
- Continue database implementation.
- Test application functionality.
- Resolve identified programming errors.
- Push updated application code to GitHub.
- Update the README and project documentation.

### Module 8
- Complete final application testing.
- Review application usability.
- Finalize project documentation.
- Submit the completed Android application.

## Conclusion

The development of Proof & Profit continues to demonstrate how technology can address everyday business challenges. This module has helped me better understand the importance of application architecture, organized data management, and maintaining documentation throughout the development process.

Moving forward, my goal is to implement the planned features and develop a reliable application that supports the daily responsibilities of small bakery owners.

## Project Repository

[Proof & Profit GitHub Repository](https://github.com/amoan02/Proof-and-Profit)

[Project README](https://github.com/amoan02/Proof-and-Profit#readme)

## References

Android Developers. (n.d.-a). *Guide to app architecture*.  
https://developer.android.com/topic/architecture

Android Developers. (n.d.-b). *Save data in a local database using Room*.  
https://developer.android.com/training/data-storage/room

GitHub. (n.d.). *Hello World*. GitHub Docs.  
https://docs.github.com/en/get-started/start-your-journey/hello-world
