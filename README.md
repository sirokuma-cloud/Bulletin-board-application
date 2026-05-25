# Bulletin Board Application / 簡易掲示板アプリ

Java / Spring Boot を用いて開発した、ユーザー認証付きの簡易掲示板アプリケーションです。  
投稿の作成・閲覧・編集・削除といった基本的なCRUD機能に加えて、ユーザー認証、投稿者本人のみが編集・削除できる認可制御、入力バリデーション、エラーハンドリング、UI改善を実装しています。

This is a simple bulletin board web application built with Java and Spring Boot.  
It includes CRUD functionality, user authentication, authorization, validation, error handling, and UI improvements.

---

## 目次 / Table of Contents

- [プロジェクト概要 / Project Overview](#プロジェクト概要--project-overview)
- [開発目的 / Purpose](#開発目的--purpose)
- [主な機能 / Features](#主な機能--features)
- [使用技術 / Tech Stack](#使用技術--tech-stack)
- [スクリーンショット / Screenshots](#スクリーンショット--screenshots)
- [設計・実装のポイント / Design and Implementation](#設計実装のポイント--design-and-implementation)
- [バリデーション / Validation](#バリデーション--validation)
- [エラーハンドリング / Error Handling](#エラーハンドリング--error-handling)
- [手動テスト / Manual Testing](#手動テスト--manual-testing)
- [苦労した点と解決方法 / Challenges and Solutions](#苦労した点と解決方法--challenges-and-solutions)
- [学んだこと / What I Learned](#学んだこと--what-i-learned)
- [今後の改善予定 / Future Improvements](#今後の改善予定--future-improvements)
- [実行方法 / How to Run](#実行方法--how-to-run)
- [ポートフォリオとしての評価ポイント / Portfolio Evaluation Points](#ポートフォリオとしての評価ポイント--portfolio-evaluation-points)

---

## プロジェクト概要 / Project Overview

このアプリケーションでは、ユーザーがアカウント登録・ログインを行い、掲示板に投稿を作成できます。  
投稿一覧では、投稿タイトル・本文・投稿者が表示され、ログイン中のユーザーが自分の投稿のみ編集・削除できるようにしています。

This application allows users to register, log in, create posts, view posts, and edit or delete only their own posts.

単なるCRUDアプリで終わらせず、実際のWebアプリケーションに必要となる以下の要素を意識して実装しました。

- 認証：ログインしているユーザーを識別する
- 認可：本人の投稿のみ編集・削除できるようにする
- バリデーション：不正な入力を防ぐ
- エラーハンドリング：想定外の操作でも適切なメッセージを表示する
- UI改善：ユーザーが操作しやすい画面に整える

---

## 開発目的 / Purpose

このプロジェクトは、サマーインターン選考に向けたポートフォリオとして作成しました。  
目的は、Java / Spring Boot を用いて、バックエンド開発の基礎を一通り理解し、実際に動作するWebアプリケーションとして形にすることです。

特に以下の点を重視しました。

- Spring Boot を使ったWebアプリケーション開発の理解
- MVCアーキテクチャの理解
- CRUD機能の実装
- Spring Security による認証機能の実装
- ログインユーザーと投稿データの紐付け
- 投稿者本人のみが編集・削除できる認可制御
- 入力バリデーションによるデータ不整合の防止
- エラーハンドリングによるユーザー体験の改善
- Git / GitHub を用いた開発管理

This project was created as a portfolio project for software engineering internship applications.  
The goal was to demonstrate my understanding of backend development fundamentals through a working web application.

---

## 主な機能 / Features

| 機能 / Feature | 内容 / Description |
|---|---|
| ユーザー登録 / User Registration | 新規ユーザーを登録できます |
| ログイン・ログアウト / Login and Logout | Spring Security を用いて認証を行います |
| 投稿作成 / Create Post | ログインユーザーが投稿を作成できます |
| 投稿一覧表示 / View Posts | 投稿を一覧画面で確認できます |
| 投稿編集 / Edit Post | 投稿者本人のみが投稿を編集できます |
| 投稿削除 / Delete Post | 投稿者本人のみが投稿を削除できます |
| 認可制御 / Authorization | 他ユーザーの投稿を編集・削除できないように制御しています |
| 入力チェック / Validation | 空欄や文字数超過を防ぎます |
| エラーハンドリング / Error Handling | 投稿が存在しない場合などにエラーメッセージを表示します |
| UI改善 / UI Improvement | 共通CSSを用いて画面デザインを改善しました |

---

## 使用技術 / Tech Stack

| 分類 / Category | 技術 / Technology |
|---|---|
| 言語 / Language | Java |
| フレームワーク / Framework | Spring Boot |
| セキュリティ / Security | Spring Security |
| テンプレートエンジン / Template Engine | Thymeleaf |
| データベース / Database | H2 Database |
| ORM / Data Access | Spring Data JPA |
| ビルドツール / Build Tool | Maven |
| フロントエンド / Frontend | HTML / CSS |
| バージョン管理 / Version Control | Git / GitHub |

---

## スクリーンショット / Screenshots

### 1. 投稿一覧画面 / Post List Page

投稿一覧をカード形式で表示しています。  
タイトル、本文、投稿者、編集・削除ボタンを確認できます。

The post list is displayed in a card-style layout.

![Post List Page](docs/images/post-list.png)

---

### 2. ログイン画面 / Login Page

登録済みユーザーがログインできる画面です。  
Spring Security を用いて認証処理を行っています。

Users can log in through this page.

![Login Page](docs/images/login-screen.png)

---

### 3. 新規投稿画面 / Create Post Page

ログインユーザーが新しい投稿を作成する画面です。

Logged-in users can create a new post.

![Create Post Page](docs/images/CreatePost-screen.png)

---

### 4. 別ユーザー視点の投稿一覧 / Post List From Another User's View

投稿者本人ではないユーザーには、編集・削除操作が制限されます。  
これにより、他人の投稿を変更できないようにしています。

Users cannot edit or delete posts created by other users.

![Another User View](docs/images/PostsSubjective-screen.png)

---

### 5. 必須入力バリデーション / Required Field Validation

タイトルや本文が空欄の場合、エラーメッセージを表示します。  
空の投稿が保存されないように制御しています。

Validation messages are displayed when required fields are empty.

![Required Validation](docs/images/validation-required.png)

---

### 6. 文字数制限バリデーション / Length Validation

タイトルが50文字を超えた場合、本文が500文字を超えた場合にエラーメッセージを表示します。

Validation messages are displayed when the title or content exceeds the character limit.

![Length Validation](docs/images/validation-length.png)

---

### 7. 投稿未発見時のエラーハンドリング / Post Not Found Error Handling

存在しない投稿にアクセスした場合、画面上に分かりやすいエラーメッセージを表示します。

When a post cannot be found, a clear error message is displayed.

![Post Not Found](docs/images/post-not-found.png)

---

### 8. 投稿がない場合の表示 / Empty State

投稿が存在しない場合、空の画面ではなく「まだ投稿がない」ことを示すメッセージを表示します。

When there are no posts, an empty-state message is displayed.

![No Posts](docs/images/Posts-screen.png)

---

## 設計・実装のポイント / Design and Implementation

### MVCアーキテクチャ / MVC Architecture

このアプリケーションは、MVCアーキテクチャを意識して構成しています。

This application follows the MVC architecture.

| 層 / Layer | 役割 / Responsibility |
|---|---|
| Controller | HTTPリクエストを受け取り、画面遷移や処理を制御します |
| Entity | データベースのテーブル構造を表現します |
| Repository | データベース操作を担当します |
| Service | ビジネスロジックを担当します |
| Template | Thymeleaf を用いてHTMLを動的に表示します |

責務を分けることで、コードの見通しを良くし、機能追加や修正がしやすい構成を目指しました。

---

## 認証・認可 / Authentication and Authorization

### 認証 / Authentication

Spring Security を用いて、ユーザー登録・ログイン・ログアウト機能を実装しました。  
ログインしているユーザーのみが投稿を作成・編集・削除できるようにしています。

Spring Security is used to implement user registration, login, and logout.

---

### 認可 / Authorization

投稿者本人のみが編集・削除できるように、ログインユーザーと投稿者を比較して制御しています。

Authorization is implemented so that only the author of a post can edit or delete it.

| 操作 / Operation | 権限 / Permission |
|---|---|
| 投稿作成 / Create | ログインユーザー |
| 投稿閲覧 / View | 全ユーザー |
| 投稿編集 / Edit | 投稿者本人のみ |
| 投稿削除 / Delete | 投稿者本人のみ |

この実装により、「ログインできること」と「操作してよいこと」は別であるという、認証と認可の違いを理解できました。

---

## バリデーション / Validation

フォーム入力に対して、以下のバリデーションを実装しました。

The following validation rules are implemented.

| 項目 / Field | ルール / Rule |
|---|---|
| Title | 必須 / Required |
| Title | 50文字以内 / Maximum 50 characters |
| Content | 必須 / Required |
| Content | 500文字以内 / Maximum 500 characters |

### バリデーションを追加した理由 / Why Validation Was Added

バリデーションがない場合、空の投稿や極端に長い投稿が保存されてしまいます。  
そのため、入力値を制限し、データの整合性とユーザー体験を改善しました。

Without validation, users could submit empty or excessively long posts.  
Validation improves data reliability and user experience.

---

## エラーハンドリング / Error Handling

想定外の操作やデータが存在しない場合でも、ユーザーが状況を理解できるようにエラーメッセージを表示しています。

Error handling was added so that users can understand what happened when an invalid operation occurs.

| ケース / Case | 表示内容 / Behavior |
|---|---|
| 投稿が存在しない / Post not found | `The post was not found.` と表示 |
| 投稿が0件 / No posts | `No posts yet. Create your first post!` と表示 |
| 入力値が不正 / Invalid input | 入力欄の近くにエラーメッセージを表示 |

正常系だけでなく、異常系も考慮することで、より実用的なWebアプリケーションに近づけました。

---

## UI / UX 改善 / UI and UX Improvements

共通CSSファイルを作成し、画面全体のデザインを改善しました。

A shared CSS file was added to improve the overall UI.

### 改善した画面 / Improved Pages

- 投稿一覧画面 / Post list page
- 新規投稿画面 / Create post page
- 投稿編集画面 / Edit post page
- ログイン画面 / Login page
- ユーザー登録画面 / Registration page

### 主な改善内容 / Main Improvements

- 投稿一覧をカード型UIに変更
- ボタンデザインを統一
- 入力フォームの余白と視認性を改善
- エラーメッセージを赤色で表示
- 投稿がない場合のメッセージを追加
- 画面全体のレイアウトを整理

These improvements made the application easier to read and use.

---

## 手動テスト / Manual Testing

以下の項目を手動で確認しました。

The following cases were manually tested.

| No. | テスト内容 / Test Case | 期待結果 / Expected Result | 結果 / Status |
|---|---|---|---|
| 1 | 新規ユーザー登録 | ユーザー登録できる | Passed |
| 2 | 登録済みユーザーでログイン | ログインできる | Passed |
| 3 | 正常な入力で投稿作成 | 投稿が作成される | Passed |
| 4 | タイトル未入力で投稿 | エラーメッセージが表示される | Passed |
| 5 | 本文未入力で投稿 | エラーメッセージが表示される | Passed |
| 6 | タイトル50文字超過 | エラーメッセージが表示される | Passed |
| 7 | 本文500文字超過 | エラーメッセージが表示される | Passed |
| 8 | 自分の投稿を編集 | 編集できる | Passed |
| 9 | 自分の投稿を削除 | 削除できる | Passed |
| 10 | 他人の投稿を編集・削除 | 操作できない | Passed |
| 11 | 存在しない投稿にアクセス | エラーメッセージが表示される | Passed |
| 12 | 投稿が0件の状態 | 空状態メッセージが表示される | Passed |

今後は、手動テストだけでなく、自動テストも追加する予定です。

---

## 苦労した点と解決方法 / Challenges and Solutions

### 1. ログインユーザーと投稿の紐付け

Spring Security 導入後、現在ログインしているユーザー情報を取得し、そのユーザーを投稿データに紐付ける部分で苦労しました。

解決方法として、認証情報の取得方法を確認し、投稿作成時にログイン中のユーザーを投稿者として保存するようにしました。

I had difficulty connecting the currently logged-in user with a post.  
I solved this by reviewing how Spring Security handles authentication information.

---

### 2. 投稿者本人のみ編集・削除できる制御

単にログインしているだけでは、他人の投稿も編集できてしまう可能性があります。  
そのため、投稿者とログインユーザーを比較し、本人のみが編集・削除できるように制御しました。

I implemented authorization logic so that only the post author can edit or delete the post.

---

### 3. Thymeleaf のテンプレートエラー

UI改善の途中で、Thymeleaf上で認証情報や投稿データを参照する際にエラーが発生しました。  
ControllerからViewへ渡すデータと、Thymeleaf側の式を確認しながら修正しました。

I fixed template errors by reviewing how data is passed from the controller to Thymeleaf templates.

---

### 4. バリデーション追加時のフォーム制御

バリデーションを追加した際、エラー時にフォーム画面へ戻し、適切なエラーメッセージを表示する必要がありました。  
入力欄の近くにエラーを表示することで、ユーザーが修正箇所を理解しやすいようにしました。

When adding validation, I made sure users could understand which input needed to be fixed.

---

### 5. エラーハンドリングの追加

存在しない投稿にアクセスした場合、アプリケーションが不自然な挙動をしないように、エラーメッセージを表示する処理を追加しました。

I added error handling so that the application displays a clear message when a post cannot be found.

---

## 学んだこと / What I Learned

このプロジェクトを通して、以下のことを学びました。

Through this project, I learned the following:

- Spring Boot を用いたWebアプリケーション開発の基本
- MVCアーキテクチャの役割分担
- CRUD機能の実装方法
- Spring Security による認証機能
- 投稿者本人のみが操作できる認可制御
- Entity同士のリレーション設計
- Thymeleaf を用いた動的HTMLの表示
- 入力バリデーションの重要性
- エラーハンドリングの重要性
- UI改善によるユーザー体験の向上
- Git / GitHub を用いた開発管理

特に、アプリケーションは「動けばよい」だけではなく、ユーザーが間違った操作をした場合や、想定外のデータにアクセスした場合にも適切に対応する必要があると学びました。

---

## バージョン履歴 / Version History

### v1.2 - Validation and Error Handling

バリデーションとエラーハンドリングを追加しました。

Added validation and error handling.

#### 追加内容 / Added

- タイトル必須チェック
- 本文必須チェック
- タイトル50文字以内の制限
- 本文500文字以内の制限
- 投稿が存在しない場合のエラーメッセージ
- 投稿が0件の場合の空状態メッセージ

---

### v1.1 - UI Improvement

UIを改善し、画面の見やすさと操作性を向上させました。

Improved the overall UI and readability.

#### 改善内容 / Improved

- 共通CSSファイルを追加
- 投稿一覧をカード型UIに変更
- ログイン画面のレイアウトを改善
- ユーザー登録画面のレイアウトを改善
- 投稿作成・編集フォームを改善
- ボタンデザインを統一
- 余白と視認性を改善

---

### v1.0 - Initial Release

基本機能を実装しました。

Implemented the core features of the application.

#### 実装内容 / Implemented

- ユーザー登録
- ログイン・ログアウト
- 投稿作成
- 投稿一覧表示
- 投稿編集
- 投稿削除
- ユーザーと投稿の紐付け
- 投稿者本人のみ編集・削除できる認可制御

---

## 今後の改善予定 / Future Improvements

今後は、以下の改善を行う予定です。

The next improvements are:

### 1. 自動テストの追加 / Add Automated Tests

現在は手動テストで動作確認をしています。  
今後は、以下のような自動テストを追加したいと考えています。

- 投稿作成のテスト
- バリデーションのテスト
- 認可制御のテスト
- エラーハンドリングのテスト

---

### 2. フラッシュメッセージの追加 / Add Flash Messages

投稿作成・編集・削除後に、成功メッセージを表示することで、ユーザーが操作結果を確認しやすくします。

---

### 3. 投稿検索機能の追加 / Add Search Functionality

タイトルや本文から投稿を検索できる機能を追加したいです。

---

### 4. ページネーションの追加 / Add Pagination

投稿数が増えた場合でも見やすくするために、ページネーションを追加したいです。

---

### 5. REST API 化 / Convert to REST API

今後は、バックエンドをREST APIとして分離し、Reactなどのフロントエンドと連携できる構成に発展させたいです。

---

### 6. デプロイ / Deployment

ローカル環境だけでなく、外部からアクセスできるようにデプロイしたいです。

---

## 実行方法 / How to Run

### 1. リポジトリをクローン / Clone the Repository

```bash
git clone https://github.com/sirokuma-cloud/Bulletin-board-application.git
```

### 2. プロジェクトディレクトリに移動 / Move to the Project Directory

```bash
cd Bulletin-board-application
```

### 3. アプリケーションを起動 / Run the Application

```bash
./mvnw spring-boot:run
```

### 4. ブラウザでアクセス / Open in Browser

```text
http://localhost:8080
```

---

## ディレクトリ構成 / Project Structure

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

## ポートフォリオとしての評価ポイント / Portfolio Evaluation Points

このプロジェクトでは、以下の点をアピールできます。

This project demonstrates the following skills.

| 評価ポイント / Evaluation Point | このプロジェクトで示せること / How This Project Shows It |
|---|---|
| 基本的なバックエンド開発力 | Spring BootでCRUDアプリを構築 |
| MVCの理解 | Controller, Entity, Repository, Service, Template の分離 |
| 認証の理解 | Spring Security によるログイン機能 |
| 認可の理解 | 投稿者本人のみ編集・削除可能 |
| DB設計の基礎 | User と Post のリレーション |
| 入力チェック | 必須チェック・文字数制限を実装 |
| エラーハンドリング | 投稿未発見・投稿0件に対応 |
| UI改善力 | 共通CSSとカード型レイアウトを導入 |
| 改善サイクル | v1.0 → v1.1 → v1.2 と段階的に改善 |
| ドキュメント力 | 目的・機能・苦労した点・改善予定をREADMEに整理 |

---

## このプロジェクトの意味 / Why This Project Matters

このプロジェクトは、単に「掲示板を作った」だけではなく、Webアプリケーションに必要な基本要素を段階的に実装したものです。

最初にCRUD機能を作成し、その後、認証、認可、UI改善、バリデーション、エラーハンドリングを追加しました。  
この流れを通して、アプリケーション開発では「動くものを作る」だけでなく、「安全に使えること」「分かりやすく操作できること」「想定外の操作にも対応できること」が重要だと学びました。

This project is meaningful because it shows not only that I can build a working application, but also that I can improve it step by step by considering security, usability, validation, and error handling.

---

## Repository

```text
https://github.com/sirokuma-cloud/Bulletin-board-application
```
