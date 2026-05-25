# Bulletin Board Application

Java / Spring Bootで開発した、ユーザー認証・認可機能付きの掲示板アプリケーションです。  
投稿の作成・閲覧・編集・削除に加え、ログインユーザーと投稿者を紐付け、投稿者本人のみが編集・削除できる権限制御を実装しました。

---

## Overview

This is a bulletin board web application built with Java and Spring Boot.

Users can register, log in, create posts, view posts, edit their own posts, and delete their own posts.  
The application also includes authentication and authorization features using Spring Security.

このアプリケーションは、Java / Spring Bootを用いて開発した掲示板アプリです。  
単なるCRUD機能だけでなく、ユーザー登録・ログイン機能、投稿者本人のみが編集・削除できる認可制御、ユーザーと投稿のリレーション設計を実装しています。

---

## Purpose

このプロジェクトは、バックエンド開発の基礎を実装レベルで理解することを目的に制作しました。

特に、以下の点を重点的に学習・実装しました。

- Java / Spring Bootを用いたWebアプリケーション開発
- MVCアーキテクチャに基づいた設計
- Spring Securityを用いたユーザー認証
- ログインユーザーと投稿データの紐付け
- 投稿者本人のみ編集・削除できる認可制御
- Thymeleafを用いた画面表示と条件分岐
- Git / GitHubを用いたバージョン管理
- UI改善による操作性・視認性の向上

---

## Tech Stack

| Category | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Security | Spring Security |
| Template Engine | Thymeleaf |
| Database | H2 Database / MySQL |
| Build Tool | Maven |
| Version Control | Git / GitHub |
| Frontend | HTML / CSS |

---

## Features

### User Features

- User registration
- User login / logout
- Create posts
- View post list
- Edit own posts
- Delete own posts

### Authentication and Authorization Features

- Only logged-in users can create posts
- Each post is linked to the user who created it
- Only the author of a post can edit or delete it
- Edit and delete buttons are displayed only to the post author
- Unauthorized operations are restricted at the controller level

### UI Features

- Card-style post list
- Improved login page layout
- Improved registration page layout
- Improved post creation and edit forms
- Shared CSS file for consistent design

---

## Key Implementation Points

### 1. Authentication with Spring Security

Spring Securityを用いて、ユーザー登録・ログイン・ログアウト機能を実装しました。  
ログイン状態に応じて表示内容や操作可能な機能を制御しています。

### 2. User and Post Relationship

UserエンティティとPostエンティティの関係を設計し、各投稿がどのユーザーによって作成されたものかを管理できるようにしました。

これにより、投稿データとユーザー情報を紐付け、投稿者本人のみが操作できる仕組みを実装しています。

### 3. Authorization Control

投稿者本人のみが編集・削除できるように、Controller側でログインユーザーと投稿者を比較する処理を実装しました。

また、Thymeleaf側でも条件分岐を行い、投稿者本人の場合のみ編集・削除ボタンを表示するようにしています。

### 4. UI/UX Improvement

Version 1.1では、共通CSSファイルを追加し、ログイン画面、ユーザー登録画面、投稿一覧画面、投稿フォームのデザインを改善しました。

投稿一覧はカード型UIに変更し、情報の見やすさと操作性を高めました。

---

### v1.2 - Validation and Error Handling Improvement

- Added validation for post title and content
- Prevented empty title and empty content from being submitted
- Added maximum length validation for title and content
- Displayed validation error messages on create and edit forms
- Improved handling of non-existing post IDs
- Improved handling of unauthorized edit and delete operations
- Added basic validation tests for post forms

## Screenshots

### Post List

![Post List](docs/images/Posts-screen.png)

### Login

![Login](docs/images/login-screen.png)

### Create Account / New Post Form

![Create Account](docs/images/CreateAccount-screen.png)

### Post List from Another User's View

![Another User View](docs/images/PostsSubjective-screen.png)

---

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/sirokuma-cloud/Bulletin-board-application.git
```

### 2. Move to the project directory

```bash
cd Bulletin-board-application
```

### 3. Run the application

```bash
./mvnw spring-boot:run
```

### 4. Open in browser

After starting the application, open the following URL in your browser.

```text
http://localhost:8080
```

---

## Development Challenges

開発中に特に苦労した点は、Spring Security導入後のログインユーザー情報と投稿者情報の紐付けです。

当初は、Thymeleaf上でログインユーザーと投稿者を比較する処理においてエラーが発生しました。  
そのため、認証情報の取得方法、UserエンティティとPostエンティティのリレーション、ControllerからViewへ渡すデータの扱いを見直しました。

最終的には、Controller側でログインユーザーと投稿者を比較して権限制御を行い、Thymeleaf側では投稿者本人の場合のみ編集・削除ボタンを表示する形に修正しました。

また、UI改善時にはテンプレート表示エラーが発生したため、Thymeleafの式、認証情報の扱い、テンプレートの参照関係を確認しながら原因を切り分けて修正しました。

この経験を通じて、単に機能を実装するだけでなく、エラーの原因を特定し、認証・認可・画面表示の関係を理解しながら修正する重要性を学びました。

---

## What I Learned

この開発を通じて、以下の内容を実装レベルで学びました。

- Spring Bootを用いたWebアプリケーションの基本構成
- MVCアーキテクチャにおけるController、Repository、Entity、Viewの役割
- Spring Securityによる認証機能の実装
- ログインユーザーに応じた認可制御
- UserとPostのリレーション設計
- Thymeleafでの条件分岐と画面制御
- GitHubを用いたソースコード管理
- UI改善によるユーザー体験の向上
- エラー発生時に原因を切り分けて修正するデバッグ経験
- 実装した内容をREADMEで整理し、他者に伝わる形でまとめる重要性

---

## Version History

### v1.1 - UI Improvement

- Added a shared CSS file for consistent design
- Improved login and registration page layout
- Redesigned the post list using a card-style UI
- Improved form design for creating and editing posts
- Fixed template rendering issues caused by UI updates

### v1.0 - Initial Release

- Implemented user registration and login
- Implemented CRUD functionality for posts
- Added authorization so only authors can edit or delete their own posts
- Connected users and posts through entity relationships

---

## Future Improvements

今後は、以下の改善を行う予定です。

- Add form validation for post creation and editing
- Improve error handling for invalid operations
- Add unit tests and controller tests
- Improve exception handling for unauthorized access
- Add database setup instructions for MySQL
- Add Docker support for easier setup
- Deploy the application so it can be accessed online
- Convert the application to REST API architecture
- Separate frontend and backend using React
- Improve security settings and password validation

---

## Repository

GitHub: https://github.com/sirokuma-cloud/Bulletin-board-application
