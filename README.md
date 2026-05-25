# Bulletin Board Application

## 1. Project Summary

This is a simple bulletin board web application built with **Java / Spring Boot**.

The application allows users to register, log in, create posts, view posts, edit their own posts, and delete their own posts.  
In addition to basic CRUD functionality, I implemented **authentication, authorization, validation, error handling, and UI improvements** to make the application closer to a practical web service.

このアプリケーションは、Java / Spring Boot を用いて開発した簡易掲示板アプリです。  
単なるCRUDアプリではなく、ユーザー認証、投稿者本人のみが編集・削除できる認可制御、入力バリデーション、エラーハンドリング、UI改善まで実装しています。

---

## 2. Purpose of This Project

The purpose of this project is to demonstrate my ability to build a basic backend web application while understanding the flow of a real service.

I focused on the following points:

- Building a working CRUD application from scratch
- Understanding MVC architecture
- Implementing user authentication and authorization
- Designing relationships between users and posts
- Preventing invalid input with validation
- Handling user-facing errors properly
- Improving the UI so that the application is easier to use
- Managing the project with Git and GitHub

This project was developed as a portfolio project for software engineering internship applications.

---

## 3. Demo Screenshots

### Post List Page

Users can view all posts in a card-style layout.  
Each post displays the title, content, author, and action buttons.

![Post List Page](docs/images/post-list.png)

---

### Create Post Page - Required Validation

If the user submits an empty form, validation messages are displayed.

![Required Validation](docs/images/validation-required.png)

---

### Create Post Page - Length Validation

If the title or content exceeds the character limit, validation messages are displayed.

![Length Validation](docs/images/validation-length.png)

---

### Error Handling - Post Not Found

When a post cannot be found, the application shows a clear error message instead of causing an unexpected failure.

![Post Not Found](docs/images/post-not-found.png)

---

## 4. Main Features

| Feature | Description |
|---|---|
| User Registration | Users can create an account |
| Login / Logout | Users can log in and log out using Spring Security |
| Create Post | Logged-in users can create posts |
| View Posts | Users can view a list of posts |
| Edit Post | Only the author of a post can edit it |
| Delete Post | Only the author of a post can delete it |
| Authorization Control | Prevents users from modifying posts created by others |
| Input Validation | Prevents empty or overly long input |
| Error Handling | Displays user-friendly messages for invalid operations |
| UI Improvement | Improves readability and usability with shared CSS |

---

## 5. Tech Stack

| Category | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Security | Spring Security |
| Template Engine | Thymeleaf |
| Database | H2 Database |
| ORM / Data Access | Spring Data JPA |
| Build Tool | Maven |
| Frontend | HTML / CSS |
| Version Control | Git / GitHub |

---

## 6. Application Design

### MVC Architecture

This application follows the MVC architecture.

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Entity | Represents database tables |
| Repository | Handles database access |
| Service | Contains business logic |
| Template | Renders dynamic HTML using Thymeleaf |

By separating responsibilities, the code becomes easier to understand, maintain, and extend.

---

## 7. Authentication and Authorization

### Authentication

Spring Security is used for user registration and login.

Users need to log in before creating, editing, or deleting posts.

### Authorization

Authorization is implemented so that users can only edit or delete posts they created.

This means:

- A logged-in user can create a post
- The author of a post can edit or delete that post
- Other users cannot edit or delete someone else's post

This helped me understand the difference between:

| Concept | Meaning |
|---|---|
| Authentication | Verifying who the user is |
| Authorization | Controlling what the user is allowed to do |

---

## 8. Validation

Input validation was added to prevent invalid data from being submitted.

### Validation Rules

| Field | Rule |
|---|---|
| Title | Required |
| Title | Maximum 50 characters |
| Content | Required |
| Content | Maximum 500 characters |

### Why I Added Validation

Without validation, users could submit empty posts or extremely long text.  
By adding validation, the application becomes more reliable and easier to use.

Validation also improves the user experience because users can immediately understand what needs to be fixed.

---

## 9. Error Handling

Basic error handling was implemented to prevent confusing behavior.

### Implemented Error Handling

| Case | Behavior |
|---|---|
| Post does not exist | Shows an error message: `The post was not found.` |
| No posts exist | Shows an empty-state message |
| Invalid form input | Shows validation messages near the input fields |

### Why This Matters

A practical application should not only work when the user follows the correct flow.  
It should also handle invalid input and unexpected cases in a user-friendly way.

Through this improvement, I learned the importance of designing for both normal cases and error cases.

---

## 10. UI / UX Improvements

The UI was improved using a shared CSS file.

### Improved Pages

- Post list page
- Create post page
- Edit post page
- Login page
- Registration page

### Main Improvements

- Added card-style layout for posts
- Improved spacing and readability
- Unified button design
- Improved form layout
- Added visible validation messages
- Added user-friendly error and empty-state messages

These changes made the application easier to understand and use.

---

## 11. Development Process

This project was developed step by step.

### Step 1: Basic CRUD Implementation

First, I implemented basic post creation, reading, updating, and deletion.

### Step 2: User Registration and Login

Next, I added user registration and login using Spring Security.

### Step 3: User-Post Relationship

I connected each post with the user who created it.

### Step 4: Authorization

I added logic so that only the author of a post can edit or delete it.

### Step 5: UI Improvement

I improved the design using a shared CSS file and card-style layouts.

### Step 6: Validation and Error Handling

Finally, I added validation rules and basic error handling to make the application more reliable.

---

## 12. What I Focused On

### 1. Making the Application Work End-to-End

I focused on creating a complete flow:

Register → Login → Create Post → View Post → Edit Post → Delete Post

This helped me understand how different parts of a web application connect with each other.

---

### 2. Understanding Backend Logic, Not Only UI

Although I improved the UI, the main focus of this project was backend development.

I especially focused on:

- Controller logic
- Entity relationships
- Authentication
- Authorization
- Validation
- Error handling

---

### 3. Improving the Application After Initial Completion

After creating the first working version, I continued improving it.

I added:

- Better UI
- Validation
- Error handling
- Clearer README documentation

This shows that I can identify weaknesses in an application and improve it step by step.

---

## 13. Technical Challenges and Solutions

### Challenge 1: Connecting Logged-in Users With Posts

One challenge was connecting the currently logged-in user with a newly created post.

To solve this, I reviewed how Spring Security manages authentication information and used the logged-in user's information when saving posts.

### Challenge 2: Restricting Edit and Delete Operations

Another challenge was preventing users from editing or deleting posts created by other users.

To solve this, I checked the relationship between the logged-in user and the post author before allowing edit or delete operations.

### Challenge 3: Fixing Thymeleaf Template Errors

During UI improvements, I encountered template errors related to authentication information and post data.

To solve this, I reviewed how data is passed from the controller to Thymeleaf templates and fixed the expressions used in the templates.

### Challenge 4: Adding Validation Without Breaking the Existing Flow

After implementing CRUD functionality, I added validation to the create/edit form.

I needed to make sure that validation errors were displayed properly and that users could correct their input without losing the form flow.

### Challenge 5: Handling Missing Data

When a post could not be found, the application needed to show a clear message instead of causing unexpected behavior.

I added basic error handling so that users can understand what happened.

---

## 14. What I Learned

Through this project, I learned:

- How to build a basic web application using Spring Boot
- How MVC architecture works in a real application
- How to implement CRUD functionality
- How to use Spring Security for authentication
- How to implement authorization based on ownership
- How to connect users and posts through entity relationships
- How to use Thymeleaf to render dynamic pages
- How validation improves reliability and user experience
- How error handling improves application stability
- How UI improvements make an application easier to use
- How to manage development history with Git and GitHub

---

## 15. Manual Testing

I manually tested the following cases.

| Test Case | Expected Result | Status |
|---|---|---|
| Register a new user | User can create an account | Passed |
| Log in with registered user | User can log in | Passed |
| Create a post with valid input | Post is created | Passed |
| Submit empty title | Validation message is shown | Passed |
| Submit empty content | Validation message is shown | Passed |
| Submit title over 50 characters | Validation message is shown | Passed |
| Submit content over 500 characters | Validation message is shown | Passed |
| Edit own post | Post can be edited | Passed |
| Delete own post | Post can be deleted | Passed |
| Access non-existing post | Error message is shown | Passed |
| Display empty post list | Empty-state message is shown | Passed |

---

## 16. Version History

### v1.2 - Validation and Error Handling

Implemented validation and basic error handling.

#### Added

- Required validation for title
- Required validation for content
- Maximum length validation for title
- Maximum length validation for content
- Error message when a post is not found
- Empty-state message when there are no posts

#### Validation Rules

| Field | Rule |
|---|---|
| Title | Required / 50 characters or less |
| Content | Required / 500 characters or less |

---

### v1.1 - UI Improvement

Improved the overall UI and readability.

#### Added / Improved

- Shared CSS file
- Card-style post list
- Improved form design
- Better button styling
- Better spacing and layout
- Improved login and registration pages

---

### v1.0 - Initial Release

Implemented the core features of the application.

#### Added

- User registration
- Login / logout
- Create posts
- View posts
- Edit posts
- Delete posts
- User-post relationship
- Authorization so only authors can edit or delete their own posts

---

## 17. How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/sirokuma-cloud/Bulletin-board-application.git
```

### 2. Move to the Project Directory

```bash
cd Bulletin-board-application
```

### 3. Run the Application

```bash
./mvnw spring-boot:run
```

### 4. Open in Browser

```text
http://localhost:8080
```

---

## 18. Project Structure

```text
src
└── main
    ├── java
    │   └── com.example.board
    │       ├── controller
    │       ├── entity
    │       ├── repository
    │       ├── service
    │       └── BoardApplication.java
    │
    └── resources
        ├── templates
        │   ├── index.html
        │   ├── createPost.html
        │   ├── editPost.html
        │   ├── login.html
        │   └── register.html
        │
        ├── static
        │   └── css
        │       └── style.css
        │
        └── application.properties
```

---

## 19. Future Improvements

The next improvements I plan to make are:

### 1. Add Automated Tests

I plan to add automated tests for:

- Post creation
- Validation
- Authorization
- Error handling

This will make the application more reliable and easier to maintain.

### 2. Add Flash Messages

After creating, editing, or deleting a post, I plan to show success messages to improve user experience.

### 3. Add Search Functionality

Users will be able to search posts by title or content.

### 4. Add Pagination

If the number of posts increases, pagination will make the post list easier to use.

### 5. Improve Security

I plan to further review password handling, access control, and security settings.

### 6. Deploy the Application

I plan to deploy the application so that it can be accessed publicly.

### 7. Convert to REST API

As a next step, I would like to separate the backend and frontend by converting part of the application into a REST API.

---

## 20. Portfolio Evaluation Points

This project demonstrates the following skills for software engineering internship selection:

| Evaluation Point | How This Project Shows It |
|---|---|
| Basic backend development | CRUD functionality with Spring Boot |
| Understanding of MVC | Controller, Entity, Repository, Service, and Template structure |
| Authentication | User registration and login using Spring Security |
| Authorization | Only authors can edit or delete their own posts |
| Database relationship design | Posts are connected to users |
| Validation | Invalid input is prevented |
| Error handling | Missing data and empty states are handled |
| UI improvement | Layout and readability were improved |
| Iterative development | Features were improved across versions |
| Documentation | README explains purpose, features, process, and future improvements |

---

## 21. Why This Project Is Meaningful

This project is meaningful because it shows that I can build and improve a web application step by step.

At first, I implemented basic CRUD functionality.  
Then, I added authentication and authorization.  
After that, I improved the UI and added validation and error handling.

This process helped me understand that software development is not only about making something work once, but also about improving reliability, usability, and maintainability.

---

## 22. Repository

GitHub Repository:

```text
https://github.com/sirokuma-cloud/Bulletin-board-application
```
