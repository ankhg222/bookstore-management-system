-- SQL Server setup for bookstore_23110236

IF DB_ID(N'bookstore_23110236') IS NULL
BEGIN
    CREATE DATABASE [bookstore_23110236];
END
GO

USE [bookstore_23110236];
GO

-- Drop tables in FK order
IF OBJECT_ID('dbo.rating', 'U') IS NOT NULL DROP TABLE dbo.rating;
IF OBJECT_ID('dbo.book_author', 'U') IS NOT NULL DROP TABLE dbo.book_author;
IF OBJECT_ID('dbo.books', 'U') IS NOT NULL DROP TABLE dbo.books;
IF OBJECT_ID('dbo.author', 'U') IS NOT NULL DROP TABLE dbo.author;
IF OBJECT_ID('dbo.users', 'U') IS NOT NULL DROP TABLE dbo.users;
GO

-- users
CREATE TABLE dbo.users (
    id           INT IDENTITY(1,1) PRIMARY KEY,
    email        VARCHAR(50)  NOT NULL UNIQUE,
    fullname     NVARCHAR(50) NOT NULL,
    phone        INT          NULL,
    passwd       VARCHAR(32)  NOT NULL,           -- MD5 hex
    signup_date  DATETIME     NOT NULL DEFAULT GETDATE(),
    last_login   DATETIME     NULL,
    is_admin     BIT          NOT NULL DEFAULT 0
);

-- books
CREATE TABLE dbo.books (
    bookid       INT IDENTITY(1,1) PRIMARY KEY,
    isbn         INT           NULL,
    title        VARCHAR(200)  NOT NULL,
    publisher    VARCHAR(100)  NULL,
    price        DECIMAL(6,2)  NULL,
    description  VARCHAR(MAX)  NULL,              -- TEXT -> VARCHAR(MAX)
    publish_date DATE          NULL,
    cover_image  VARCHAR(100)  NULL,
    quantity     INT           NOT NULL DEFAULT 0
);

-- author
CREATE TABLE dbo.author (
    author_id     INT IDENTITY(1,1) PRIMARY KEY,
    author_name   VARCHAR(100) NOT NULL,
    date_of_birth DATE         NULL
);

-- book_author (n-n)
CREATE TABLE dbo.book_author (
    bookid    INT NOT NULL,
    author_id INT NOT NULL,
    CONSTRAINT PK_book_author PRIMARY KEY (bookid, author_id),
    CONSTRAINT FK_book_author_book  FOREIGN KEY (bookid)    REFERENCES dbo.books(bookid)   ON DELETE CASCADE,
    CONSTRAINT FK_book_author_author FOREIGN KEY (author_id) REFERENCES dbo.author(author_id) ON DELETE CASCADE
);

-- rating
CREATE TABLE dbo.rating (
    userid      INT NOT NULL,
    bookid      INT NOT NULL,
    rating      TINYINT      NULL,
    review_text VARCHAR(MAX) NULL,
    CONSTRAINT PK_rating PRIMARY KEY (userid, bookid),
    CONSTRAINT FK_rating_user FOREIGN KEY (userid) REFERENCES dbo.users(id)   ON DELETE CASCADE,
    CONSTRAINT FK_rating_book FOREIGN KEY (bookid) REFERENCES dbo.books(bookid) ON DELETE CASCADE
);
GO

INSERT INTO dbo.users (email, fullname, phone, passwd, is_admin) VALUES
('admin@bookstore.com', 'Administrator', 123456789, 'e10adc3949ba59abbe56e057f20f883e', 1),
('user1@example.com',  'Nguyen Van A', 987654321, 'e10adc3949ba59abbe56e057f20f883e', 0),
('user2@example.com',  'Tran Thi B',   555666777, 'e10adc3949ba59abbe56e057f20f883e', 0),
('user3@example.com',  'Le Van C',     111222333, 'e10adc3949ba59abbe56e057f20f883e', 0);

INSERT INTO dbo.author (author_name, date_of_birth) VALUES
('Nguyen Nhat Anh', '1955-05-07'),
('To Hoai',         '1920-09-27'),
('Nam Cao',         '1915-10-29'),
('Nguyen Du',       '1765-01-03'),
('Xuan Dieu',       '1916-02-02'),
('J.K. Rowling',    '1965-07-31'),
('George Orwell',   '1903-06-25'),
('Harper Lee',      '1926-04-28'),
('F. Scott Fitzgerald', '1896-09-24'),
('Jane Austen',         '1775-12-16');

INSERT INTO dbo.books (isbn, title, publisher, price, description, publish_date, cover_image, quantity) VALUES
(978604001, 'Toi Thay Hoa Vang Tren Co Xanh', 'NXB Tre',    89.00,  'Cau chuyen tuoi tho...', '2010-01-15', 'https://via.placeholder.com/200x300?text=Hoa+Vang', 25),
(978604002, 'De Men Phieu Luu Ky',            'NXB Kim Dong', 65.00,  'Kinh dien thieu nhi...', '2005-03-20', 'https://via.placeholder.com/200x300?text=De+Men', 30),
(978604003, 'Chi Pheo',                       'NXB Van Hoc',  45.00,  'Noi tieng cua Nam Cao', '2008-07-10', 'https://via.placeholder.com/200x300?text=Chi+Pheo', 20),
(978604004, 'Truyen Kieu',                    'NXB Van Hoc', 120.00,  'Bau vat van hoc',       '2000-01-01', 'https://via.placeholder.com/200x300?text=Truyen+Kieu', 15),
(978604005, 'Harry Potter va Hon da Phu thuy','NXB Tre',     195.00,  'Cuon dau tien...',      '2020-06-15', 'https://via.placeholder.com/200x300?text=Harry+Potter', 40),
(978604006, '1984',                           'NXB Van Hoc', 135.00,  'Dystopia kinh dien',    '2019-03-22', 'https://via.placeholder.com/200x300?text=1984', 35),
(978604007, 'Giet Con Chim Nhai',             'NXB Van Hoc', 145.00,  'Chong phan biet...',    '2018-11-10', 'https://via.placeholder.com/200x300?text=Giet+Con+Chim', 28),
(978604008, 'Gatsby Vi Dai',                  'NXB Van Hoc', 125.00,  'Giac mo My',            '2017-09-05', 'https://via.placeholder.com/200x300?text=Gatsby', 22),
(978604009, 'Kieu Hanh va Dinh Kien',         'NXB Phu Nu',  155.00,  'Lang man kinh dien',    '2021-02-14', 'https://via.placeholder.com/200x300?text=Pride+Prejudice', 33),
(978604010, 'Mat Biec',                       'NXB Tre',      95.00,  'Tinh yeu buon',         '2012-05-20', 'https://via.placeholder.com/200x300?text=Mat+Biec', 45);


INSERT INTO dbo.books (isbn, title, publisher, price, description, publish_date, cover_image, quantity) VALUES
(978604011, 'Nha Gia Kim',                'NXB Van Hoc',   89.00,  'Truyen truyen cam hung',                  '2016-01-10', 'https://via.placeholder.com/200x300?text=Nha+Gia+Kim', 20),
(978604012, 'Dac Nhan Tam',               'NXB Tre',        95.00,  'Sach ky nang kinh dien',                   '2018-03-21', 'https://via.placeholder.com/200x300?text=Dac+Nhan+Tam', 35),
(978604013, 'Quang ganh lo di va vui song','NXB Tre',       85.00,  'Ky nang song tich cuc',                    '2017-07-05', 'https://via.placeholder.com/200x300?text=Vui+Song', 28),
(978604014, 'Nha Giau Co Nha Ngheo',      'NXB Tre',       120.00,  'Quan diem ve tien bac',                    '2019-09-15', 'https://via.placeholder.com/200x300?text=Rich+Dad', 40),
(978604015, 'Tu duy nhanh va cham',       'NXB Van Hoc',  135.00,  'Tam ly hoc quyet dinh',                    '2020-01-12', 'https://via.placeholder.com/200x300?text=Fast+Slow', 18),
(978604016, 'Toi tu hoc',                 'NXB Tre',        75.00,  'Cau chuyen tu hoc thanh cong',             '2015-11-02', 'https://via.placeholder.com/200x300?text=Toi+Tu+Hoc', 22),
(978604017, 'Tuoi tre dang gia bao nhieu','NXB Tre',        99.00,  'Truyen cam hung danh cho gioi tre',        '2017-05-20', 'https://via.placeholder.com/200x300?text=Tuoi+Tre', 50),
(978604018, 'Di tim le song',             'NXB Van Hoc',   110.00,  'Sach ky nang cuoc song',                   '2016-08-30', 'https://via.placeholder.com/200x300?text=Le+Song', 26),
(978604019, 'Muon kieu yeu',              'NXB Phu Nu',     90.00,  'Chuyen tinh yeu va tam ly',                '2018-12-01', 'https://via.placeholder.com/200x300?text=Yeu', 24),
(978604020, 'Song cham',                  'NXB Van Hoa',    80.00,  'Nghe thuat cham lai giua cuoc song nhanh', '2021-04-18', 'https://via.placeholder.com/200x300?text=Song+Cham', 32);