# Bookstore 23110236

Ung dung web quan ly nha sach xay dung voi Jakarta Servlet/JSP, JPA (Hibernate) va SQL Server.

## Tinh nang chinh

- Dang ky, dang nhap, dang xuat nguoi dung.
- Xem danh sach sach, chi tiet sach.
- Khu vuc quan tri:
  - Dashboard tong quan.
  - Quan ly sach (them/sua/xoa).
  - Quan ly tac gia (them/sua/xoa).
- Co san du lieu mau de test nhanh.

## Cong nghe su dung

- Java 11
- Maven (packaging `war`)
- Jakarta Servlet 5.0, JSP 3.0, JSTL
- Hibernate ORM 6 (Jakarta Persistence 3.0)
- Microsoft SQL Server + JDBC Driver
- Apache Tomcat 10+

## Cau truc du an

```text
bookstore/
  pom.xml                                # Maven config, dependencies, plugin build WAR
  database_setup_23110236.sql            # Script tao schema + du lieu mau SQL Server
  src/
    main/
      java/
        controller/                      # Tang Presentation (Servlet)
          HomeServlet_23110236.java
          BookServlet_23110236.java
          BookDetailServlet_23110236.java
          LoginServlet_23110236.java
          RegisterServlet_23110236.java
          LogoutServlet_23110236.java
          AdminDashboardServlet_23110236.java
          AdminBookServlet_23110236.java
          AdminAuthorServlet_23110236.java
        service/                         # Tang Business, xu ly nghiep vu
          BookService_23110236.java
          AuthorService_23110236.java
          UserService_23110236.java
        dao/                             # Tang Data Access, lam viec voi JPA/EntityManager
          BookDAO_23110236.java
          AuthorDAO_23110236.java
          UserDAO_23110236.java
          RatingDAO_23110236.java
        model/                           # Entity JPA + lop khoa phuc hop
          User_23110236.java
          Book_23110236.java
          Author_23110236.java
          BookAuthor_23110236.java
          BookAuthorId_23110236.java
          Rating_23110236.java
          RatingId_23110236.java
        util/                            # Tien ich he thong
          JPAUtil_23110236.java          # Khoi tao EntityManagerFactory
          CharacterEncodingFilter_23110236.java
      resources/
        META-INF/
          persistence.xml                # Cau hinh persistence unit + DB connection
      webapp/
        index.jsp                        # Redirect ve /home
        views/
          home_23110236.jsp
          books_23110236.jsp
          book-detail_23110236.jsp
          login_23110236.jsp
          register_23110236.jsp
          admin/                         # Giao dien admin
          layout/                        # Header/Footer dung chung
        WEB-INF/
          web.xml                        # Khai bao filter + servlet mapping
          decorators/                    # Template giao dien
          sitemesh3.xml
    test/
      java/                              # Cho unit/integration test (hien dang de trong)
      resources/
  target/                                # Thu muc build sinh boi Maven
```

### Giai thich theo tang kien truc

1. Tang giao dien (Controller + JSP)
   - Servlet trong `controller` nhan HTTP request, goi service, dat du lieu vao request scope va forward sang JSP.
   - JSP trong `webapp/views` chi phu trach render giao dien, han che nghiep vu.
   - `web.xml` map URL toi cac servlet, vi du `/books`, `/login`, `/admin/books`.

2. Tang nghiep vu (Service)
   - `service` dong vai tro trung gian giua controller va DAO.
   - Xu ly rule nghiep vu: kiem tra du lieu, to chuc flow tao/sua/xoa, ket hop nhieu DAO khi can.

3. Tang truy cap du lieu (DAO)
   - `dao` lam viec truc tiep voi JPA/Hibernate de CRUD entity.
   - Tach rieng SQL/JPA query khoi controller de de bao tri, de test.

4. Tang mo hinh du lieu (Model)
   - `model` chua entity map vao bang DB (`users`, `books`, `author`, `rating`, `book_author`).
   - Cac lop `*Id` dung cho composite key trong bang lien ket N-N.

5. Tang cau hinh va ha tang (Util + Config)
   - `JPAUtil_23110236` quan ly lifecycle `EntityManagerFactory`.
   - `CharacterEncodingFilter_23110236` dam bao request/response UTF-8.
   - `persistence.xml` chua persistence-unit, thong so ket noi SQL Server, va tuy chon Hibernate.

### Luong xu ly request (vi du)

`/books` -> `BookServlet_23110236` -> `BookService_23110236` -> `BookDAO_23110236` -> Hibernate/JPA -> SQL Server -> tra du lieu nguoc lai JSP `books_23110236.jsp`.

### Quy uoc dat ten trong du an

- Hau to `_23110236` duoc gan cho lop va file JSP de dinh danh theo ma de.
- URL duoc chia 2 nhom ro rang:
  - Public: `/home`, `/books`, `/book-detail`, `/login`, `/register`.
  - Admin: `/admin`, `/admin/books`, `/admin/authors`.

## Yeu cau moi truong

- JDK 11
- Maven 3.8+
- SQL Server (khuyen nghi 2019+)
- Tomcat 10+

## Huong dan cai dat va chay

### 1) Tao database

1. Mo SQL Server Management Studio.
2. Chay script: `database_setup_23110236.sql`.
3. Script se:
   - Tao DB `bookstore_23110236` neu chua ton tai.
   - Tao bang `users`, `books`, `author`, `book_author`, `rating`.
   - Chen du lieu mau.

### 2) Kiem tra cau hinh ket noi DB

File cau hinh: `src/main/resources/META-INF/persistence.xml`

Thong so hien tai:

- URL: `jdbc:sqlserver://localhost:1433;databaseName=bookstore_23110236;encrypt=true;trustServerCertificate=true`
- User: `sa`
- Password: `1`

Neu may ban khac cau hinh, sua lai cac gia tri tren cho phu hop.

### 3) Build project

```bash
mvn clean package
```

Sau khi build thanh cong, file WAR tao ra trong thu muc `target/`.

### 4) Deploy len Tomcat

- Cach 1: Copy file WAR trong `target/` vao thu muc `webapps/` cua Tomcat, roi start Tomcat.
- Cach 2: Deploy truc tiep bang IDE (Eclipse/IntelliJ/VS Code extension).

## URL truy cap

Gia su context path la `bookstore`:

- Trang chu: `http://localhost:8080/bookstore/home`
- Dang nhap: `http://localhost:8080/bookstore/login`
- Dang ky: `http://localhost:8080/bookstore/register`
- Danh sach sach: `http://localhost:8080/bookstore/books`
- Chi tiet sach: `http://localhost:8080/bookstore/book-detail?id=<bookId>`
- Admin dashboard: `http://localhost:8080/bookstore/admin`

Goc ung dung (`/bookstore`) se tu dong redirect sang `/home`.

## Tai khoan mau

Tat ca tai khoan mau dung mat khau goc: `123456`

- Admin:
  - Email: `admin@bookstore.com`
- User:
  - `user1@example.com`
  - `user2@example.com`
  - `user3@example.com`

Luu y: Trong DB, mat khau duoc luu dang MD5.

## Luu y ky thuat

- Du an dang bo Sitemesh filter trong `web.xml` de dam bao tuong thich Tomcat 10/Jakarta.
- `hibernate.hbm2ddl.auto=update` dang bat; voi moi truong production nen can nhac doi sang `validate`.

## Tac gia
- Ho ten: Nguyen Nuoc Khang
- Email: khangnguyen2x0@gmail.com
