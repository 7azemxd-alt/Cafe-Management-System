DROP database if exists FamilyNetworkDB;
CREATE DATABASE IF NOT EXISTS FamilyNetworkDB;
USE FamilyNetworkDB;
CREATE TABLE Person (
    PersonID INT PRIMARY KEY AUTO_INCREMENT,
    FirstName VARCHAR(50) NOT NULL,
    LastName VARCHAR(50) NOT NULL,
    Gender ENUM('Male', 'Female') NOT NULL,
    BirthDate DATE,
    Phone VARCHAR(20),
    Email VARCHAR(100)
);


CREATE TABLE Family (
    FamilyID INT PRIMARY KEY AUTO_INCREMENT,
    FamilyName VARCHAR(100) NOT NULL,
    CreationDate DATE NOT NULL
);

CREATE TABLE Address (
    AddressID INT PRIMARY KEY AUTO_INCREMENT,
    Street VARCHAR(100),
    City VARCHAR(50),
    ZipCode VARCHAR(20),
    State VARCHAR(50),
    Country VARCHAR(50)
);

CREATE TABLE Relationship (
    RelationshipID INT PRIMARY KEY AUTO_INCREMENT,
    Type VARCHAR(50) NOT NULL
);

CREATE TABLE Knows (
    PersonID1 INT,
    PersonID2 INT,
    PRIMARY KEY (PersonID1, PersonID2),
    FOREIGN KEY (PersonID1) REFERENCES Person(PersonID),
    FOREIGN KEY (PersonID2) REFERENCES Person(PersonID)
);


CREATE TABLE MemberOf (
    PersonID INT,
    FamilyID INT,
    PRIMARY KEY (PersonID, FamilyID),
    FOREIGN KEY (PersonID) REFERENCES Person(PersonID),
    FOREIGN KEY (FamilyID) REFERENCES Family(FamilyID)
);


CREATE TABLE HasAddress (
    FamilyID INT,
    AddressID INT,
    FOREIGN KEY (FamilyID) REFERENCES Family(FamilyID),
    FOREIGN KEY (AddressID) REFERENCES Address(AddressID)
);

ALTER TABLE Knows
ADD COLUMN RelationshipID INT,
ADD FOREIGN KEY (RelationshipID) REFERENCES Relationship(RelationshipID);

CREATE TABLE PersonRelationships (
    RelationshipID INT AUTO_INCREMENT PRIMARY KEY,
    PersonID1 INT NOT NULL,
    PersonID2 INT NOT NULL,
    RelationshipTypeID INT NOT NULL,
    StartDate DATE,
    EndDate DATE,
    FOREIGN KEY (PersonID1) REFERENCES Person(PersonID),
    FOREIGN KEY (PersonID2) REFERENCES Person(PersonID),
    FOREIGN KEY (RelationshipTypeID) REFERENCES Relationship(RelationshipID),
    CHECK (PersonID1 <> PersonID2)
);

ALTER TABLE Person
MODIFY COLUMN Phone VARCHAR(30);

ALTER TABLE Address
CHANGE COLUMN ZipCode PostalCode VARCHAR(15);

ALTER TABLE Family
ADD COLUMN FamilyNickname VARCHAR(100);


UPDATE Person 
SET Email = 'memo@gmail.com', Phone = '01223456789'
WHERE PersonID = 1;


UPDATE Family
SET FamilyName = 'Ibrahim-Shebl Family'
WHERE FamilyID = 1;


UPDATE Address
SET Street = '20th Street', City = 'Suez'
WHERE AddressID = 1;

DELETE FROM PersonRelationships
WHERE PersonID1 = 1 AND PersonID2 = 6;

DELETE FROM MemberOf
WHERE PersonID = 1 AND FamilyID = 1;

DELETE FROM HasAddress
WHERE FamilyID = 1 AND AddressID = 1;

INSERT INTO Person (FirstName, LastName, Gender, BirthDate, Phone, Email)
VALUES 
('Moamen', 'Hisham', 'Male', '2007-08-10', '12444457890', 'memo@gmail.com'),
('Mohamed', 'Ali', 'Male', '2009-09-10', '223567890', 'mohamed@gmail.com'),
('Ali', 'Ibrahim', 'Male', '1945-12-23', '1784225421', 'ali@gmail.com'),
('Hazem', 'Hisham', 'Male', '2006-08-05', '0987654321', 'hazem@gmail.com'),
('Hisham', 'Ibrahim', 'Male', '1979-06-21', '0854576211131', 'hisham@gmail.com'),
('Ibrahim', 'Mohamed', 'Male', '1940-11-17', '12726545421', 'ibrahim@gmail.com')
;

INSERT INTO Family (FamilyName, CreationDate,FamilyNickname)
VALUES
('Ibrahims Family', '1945-11-17','Shebl')
;

INSERT INTO Address (Street, City, PostalCode, State, Country)
VALUES 
('52str', 'BourTawfik', '12345', 'Suez', 'Egypt')
;

INSERT INTO Relationship (Type)
VALUES 
('Siblings'),
('Father'),
('Uncle'),
('Son'),
('Cousin'),
('Grandfather'),
('Nephew')
;

INSERT INTO MemberOf (PersonID, FamilyID)
VALUES 
(1, 1), 
(2, 1),
(3, 1), 
(4, 1),
(5, 1), 
(6, 1)
;

INSERT INTO HasAddress (FamilyID, AddressID)
VALUES (1, 1)
;

INSERT INTO Knows (PersonID1, PersonID2)
VALUES (1, 2), (1, 3),(1, 4), (1, 5),(1, 6),
(2, 1), (2, 3),(2, 4), (2, 5),(2, 6),
(3, 2), (3, 1),(3, 4), (3, 5),(3, 6),
(4, 2), (4, 1),(4, 3), (4, 5),(4, 6), 
(5, 2), (5, 1),(5, 3), (5, 4),(5, 6), 
(6, 2), (6, 1),(6, 3), (6, 4),(6, 5)
;

INSERT INTO PersonRelationships (PersonID1, PersonID2, RelationshipTypeID)
VALUES 
(1, 2, 7), 
(1, 3, 3), 
(1, 4, 1),
(1, 5, 2), 
(1, 6, 6), 
(3, 5, 1),
(6, 3, 1);

SELECT * FROM Person;

SELECT p.FirstName, p.LastName, f.FamilyName
FROM Person p
JOIN MemberOf m ON p.PersonID = m.PersonID
JOIN Family f ON m.FamilyID = f.FamilyID;

SELECT f.FamilyName, COUNT(m.PersonID) AS MemberCount
FROM Family f
JOIN MemberOf m ON f.FamilyID = m.FamilyID
GROUP BY f.FamilyID;

SELECT 
    p1.FirstName AS Person1FirstName,
    p1.LastName AS Person1LastName,
    p2.FirstName AS Person2FirstName,
    p2.LastName AS Person2LastName,
    r.Type AS RelationshipType
FROM 
    PersonRelationships pr
JOIN 
    Person p1 ON pr.PersonID1 = p1.PersonID
JOIN 
    Person p2 ON pr.PersonID2 = p2.PersonID
JOIN 
    Relationship r ON pr.RelationshipTypeID = r.RelationshipID;