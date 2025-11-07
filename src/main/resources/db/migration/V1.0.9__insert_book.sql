INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Lập Trình Cơ Bản với JavaScript', '2021-06-15', 'Tiếng Việt', '1st Edition', 12, publisher_id
FROM publishers WHERE name = 'Nhà sách Tri thức mới';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Deep Learning: A Modern Approach', '2019-11-05', 'English', '2nd Edition', 5, publisher_id
FROM publishers WHERE name = 'Thư viện Ánh Dương';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Clean Code: A Handbook of Agile Software Craftsmanship', '2008-08-11', 'English', '1st Edition', 8, publisher_id
FROM publishers WHERE name = 'Thư viện Ánh Dương';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Hướng Dẫn Odoo Cho Người Mới', '2023-02-20', 'Tiếng Việt', '1st Edition', 20, publisher_id
FROM publishers WHERE name = 'Bookland Việt Nam';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Design Patterns: Elements of Reusable Object-Oriented Software', '1994-10-21', 'English', '1st Edition', 4, publisher_id
FROM publishers WHERE name = 'Thư viện Ánh Dương';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Database System Concepts', '2017-09-01', 'English', '6th Edition', 7, publisher_id
FROM publishers WHERE name = 'Nhà sách Hòa Bình';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Ngôn Ngữ Lập Trình C# cho Ứng Dụng Doanh Nghiệp', '2020-03-10', 'Tiếng Việt', '2nd Edition', 15, publisher_id
FROM publishers WHERE name = 'Nhà sách Tri thức mới';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Introduction to Algorithms', '2009-07-31', 'English', '3rd Edition', 6, publisher_id
FROM publishers WHERE name = 'Nhà sách Hòa Bình';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'UX/UI Design: Principles and Best Practices', '2022-05-12', 'English', '1st Edition', 10, publisher_id
FROM publishers WHERE name = 'Tủ sách Xanh Lá';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Bí Quyết Quản Lý Dự Án', '2018-12-03', 'Tiếng Việt', '1st Edition', 9, publisher_id
FROM publishers WHERE name = 'Bookland Việt Nam';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Advanced Machine Learning with Python', '2024-01-15', 'English', '1st Edition', 3, publisher_id
FROM publishers WHERE name = 'Thư viện Ánh Dương';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Hướng Dẫn Triển Khai MongoDB', '2021-09-27', 'Tiếng Việt', '1st Edition', 11, publisher_id
FROM publishers WHERE name = 'Nhà sách Tri thức mới';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Web Performance Optimization', '2016-04-18', 'English', '1st Edition', 2, publisher_id
FROM publishers WHERE name = 'Tủ sách Xanh Lá';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Kỹ Thuật Kiểm Thử Phần Mềm', '2015-06-30', 'Tiếng Việt', '2nd Edition', 14, publisher_id
FROM publishers WHERE name = 'Bookland Việt Nam';

INSERT INTO books(title, publication, language, edition, quantity, publisher_id)
SELECT 'Practical Cloud Security', '2020-10-22', 'English', '1st Edition', 6, publisher_id
FROM publishers WHERE name = 'Thư viện Bình Minh';
