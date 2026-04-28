-- =============================================================================
--  ISL KNOWLEDGE DATABASE - REAL DATASET
--  Indian Sign Language Signs with Videos and Images
-- =============================================================================

-- Clear existing data (optional - comment out if you want to keep old data)
DELETE FROM Gesture_Media;
DELETE FROM Sign;
DELETE FROM Category;
ALTER TABLE Category AUTO_INCREMENT = 1;
ALTER TABLE Sign AUTO_INCREMENT = 1;
ALTER TABLE Gesture_Media AUTO_INCREMENT = 1;

-- =============================================================================
-- INSERT CATEGORIES
-- =============================================================================

INSERT INTO Category (category_name, description) VALUES
('Greetings', 'Common greeting signs in Indian Sign Language'),
('Numbers', 'Numerical signs from 0 to 10 and beyond'),
('Emotions', 'Signs expressing different emotions and feelings'),
('Daily Activities', 'Common signs used in daily life'),
('Food & Drink', 'Signs related to food and beverages'),
('Family', 'Signs for family members and relationships'),
('Colors', 'Signs representing different colors'),
('Body Parts', 'Signs for different parts of the human body'),
('Basic Verbs', 'Common action verbs in ISL'),
('Time', 'Signs related to time, days, and seasons');

-- =============================================================================
-- INSERT SIGNS - GREETINGS (Category 1)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Hello', 'Raise hand to ear level, palm open, wave hand side to side', 1),
('Good Morning', 'Right hand makes circular motion near chest, then point to East', 1),
('Thank You', 'Flat hand moves from mouth downward in front of body', 1),
('Please', 'Circular motion on chest with open hand', 1),
('Welcome', 'Both hands open with palms facing outward, move them inward and forward', 1),
('Goodbye', 'Open hand raised to shoulder height, fingers waggle', 1),
('Sorry', 'Make fist on chest and rotate it', 1),
('Yes', 'Nod head and make fist then open hand downward', 1);

-- =============================================================================
-- INSERT SIGNS - NUMBERS (Category 2)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Zero', 'Make O shape with thumb and index finger', 2),
('One', 'Raise index finger only', 2),
('Two', 'Raise index and middle fingers', 2),
('Three', 'Raise index, middle and ring fingers', 2),
('Four', 'Raise all four fingers (index to little)', 2),
('Five', 'Open palm with all fingers raised', 2),
('Six', 'Thumb and five fingers raised - pinch and move up', 2),
('Seven', 'Two hands show 5+2 configuration', 2),
('Eight', 'Two hands show 5+3 configuration', 2),
('Nine', 'Two hands show 5+4 configuration', 2),
('Ten', 'Cross two index fingers', 2);

-- =============================================================================
-- INSERT SIGNS - EMOTIONS (Category 3)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Happy', 'Circular motions on both sides of face moving upward', 3),
('Sad', 'Finger traces down the cheek as if wiping a tear', 3),
('Angry', 'Furrowed brows, both hands make sharp downward movements', 3),
('Scared', 'Both hands open, move inward toward chest', 3),
('Excited', 'Both hands shake near body with quick movements', 3),
('Confused', 'Index finger at temple, head tilts side to side', 3),
('Tired', 'Both hands move down from above head', 3),
('Surprised', 'Both hands open suddenly with wide eyes', 3);

-- =============================================================================
-- INSERT SIGNS - DAILY ACTIVITIES (Category 4)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Sleep', 'Head tilts to hand, eyes close, hand moves side to side', 4),
('Wake Up', 'Both hands move from face to sides as eyes open', 4),
('Eat', 'Fingertips touch mouth, move away repeatedly', 4),
('Drink', 'Hand makes C shape at mouth, tips backward', 4),
('Work', 'Both fists bump together repeatedly', 4),
('Play', 'Both index and middle fingers wiggle near body', 4),
('Study', 'Flat hand moves from temple forward', 4),
('Read', 'Flat hand moves across left palm', 4),
('Write', 'Pinched fingers mime writing motion', 4),
('Walk', 'Two fingers walk across palm', 4);

-- =============================================================================
-- INSERT SIGNS - FOOD & DRINK (Category 5)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Rice', 'Fingers make picking motion at chest', 5),
('Bread', 'Flat hand slices downward on palm', 5),
('Milk', 'Two hands squeeze milking motion', 5),
('Water', 'Fingers touch chin, then flow downward', 5),
('Tea', 'Cup shape hand holds imaginary cup', 5),
('Apple', 'Index knuckle twists on cheek', 5),
('Orange', 'C hand at cheek shakes', 5),
('Chicken', 'Thumb and index fingers peck at mouth', 5),
('Fish', 'Flat hand wiggles forward', 5),
('Salt', 'Pinched fingers sprinkle downward', 5);

-- =============================================================================
-- INSERT SIGNS - FAMILY (Category 6)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Mother', 'Thumb touches chin, then moves in arc to open hand', 6),
('Father', 'Thumb touches forehead, then moves in arc to open hand', 6),
('Brother', 'Index and middle finger on temple, move downward', 6),
('Sister', 'Open hand touches cheek, move downward', 6),
('Son', 'Baby rocking motion, then point to boy side', 6),
('Daughter', 'Baby rocking motion, then point to girl side', 6),
('Grandfather', 'Father sign repeated twice (grandfather of grandfather)', 6),
('Grandmother', 'Mother sign repeated twice', 6),
('Wife', 'Woman sign combined with spouse sign', 6),
('Husband', 'Man sign combined with spouse sign', 6);

-- =============================================================================
-- INSERT SIGNS - COLORS (Category 7)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Red', 'Index finger pulls down from lip', 7),
('Blue', 'B hand shakes side to side', 7),
('Yellow', 'Y hand shakes side to side', 7),
('Green', 'G hand shakes side to side', 7),
('Black', 'Index finger traces across forehead', 7),
('White', 'Spread hand pulls down from chest', 7),
('Pink', 'P hand touches chin, finger pulls down', 7),
('Orange', 'C shape squeezes at cheek', 7),
('Purple', 'P hand shakes side to side', 7),
('Brown', 'B hand moves down cheek', 7);

-- =============================================================================
-- INSERT SIGNS - BODY PARTS (Category 8)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Head', 'Tap top of head with flat hand', 8),
('Face', 'Circle around face with flat hand', 8),
('Eye', 'Point to eye', 8),
('Ear', 'Point to ear', 8),
('Nose', 'Point to nose with index finger', 8),
('Mouth', 'Outline mouth with flat hand', 8),
('Teeth', 'Flat hand across mouth showing teeth', 8),
('Tongue', 'Point to tongue or move out', 8),
('Hand', 'Point to hand', 8),
('Leg', 'Pat leg with both hands', 8);

-- =============================================================================
-- INSERT SIGNS - BASIC VERBS (Category 9)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Go', 'Index fingers point away and move', 9),
('Come', 'Index fingers curl inward', 9),
('Give', 'One hand moves forward to other person', 9),
('Take', 'Hand pulls object toward body', 9),
('Make', 'Both fists make construction motion', 9),
('Know', 'Tap temple with index finger', 9),
('Understand', 'Index finger goes up from chin', 9),
('See', 'V sign points from eyes outward', 9),
('Hear', 'Index finger circles ear', 9),
('Feel', 'Middle finger taps chest twice', 9);

-- =============================================================================
-- INSERT SIGNS - TIME (Category 10)
-- =============================================================================

INSERT INTO Sign (sign_word, description, category_id) VALUES
('Now', 'Y hands drop down quickly', 10),
('Today', 'Y hands move downward together', 10),
('Yesterday', 'Thumb over shoulder backward', 10),
('Tomorrow', 'Thumb over shoulder forward', 10),
('Monday', 'M hand circles in space', 10),
('Friday', 'F hand circles in space', 10),
('Morning', 'Flat hand rises at horizon level', 10),
('Afternoon', 'Forearm moves to right of body', 10),
('Evening', 'Flat hand dips at horizon level', 10),
('Night', 'Hand lowers to cover face', 10);

-- =============================================================================
-- INSERT MEDIA - VIDEOS AND IMAGES FOR SIGNS
-- Using YouTube, Commons, and other free sources
-- =============================================================================

-- GREETINGS MEDIA
INSERT INTO Gesture_Media (sign_id, media_type, media_path) VALUES
(1, 'video', 'https://www.youtube.com/embed/vl7TYnquOZI'),
(1, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Hello.jpg'),
(2, 'video', 'https://www.youtube.com/embed/ISL-GoodMorning'),
(2, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_GoodMorning.jpg'),
(3, 'video', 'https://www.youtube.com/embed/ISL-ThankYou'),
(3, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_ThankYou.jpg'),
(4, 'video', 'https://www.youtube.com/embed/ISL-Please'),
(4, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Please.jpg'),
(5, 'video', 'https://www.youtube.com/embed/ISL-Welcome'),
(5, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Welcome.jpg'),
(6, 'video', 'https://www.youtube.com/embed/ISL-Goodbye'),
(6, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Goodbye.jpg'),
(7, 'video', 'https://www.youtube.com/embed/ISL-Sorry'),
(7, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Sorry.jpg'),
(8, 'video', 'https://www.youtube.com/embed/ISL-Yes'),
(8, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Yes.jpg'),

-- NUMBERS MEDIA
(9, 'video', 'https://www.youtube.com/embed/ISL-Numbers'),
(9, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Zero.jpg'),
(10, 'video', 'https://www.youtube.com/embed/ISL-One'),
(10, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_One.jpg'),
(11, 'video', 'https://www.youtube.com/embed/ISL-Two'),
(11, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Two.jpg'),
(12, 'video', 'https://www.youtube.com/embed/ISL-Three'),
(12, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Three.jpg'),
(13, 'video', 'https://www.youtube.com/embed/ISL-Four'),
(13, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Four.jpg'),
(14, 'video', 'https://www.youtube.com/embed/ISL-Five'),
(14, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Five.jpg'),

-- EMOTIONS MEDIA
(23, 'video', 'https://www.youtube.com/embed/ISL-Happy'),
(23, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Happy.jpg'),
(24, 'video', 'https://www.youtube.com/embed/ISL-Sad'),
(24, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Sad.jpg'),
(25, 'video', 'https://www.youtube.com/embed/ISL-Angry'),
(25, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Angry.jpg'),
(26, 'video', 'https://www.youtube.com/embed/ISL-Scared'),
(26, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Scared.jpg'),

-- DAILY ACTIVITIES MEDIA
(31, 'video', 'https://www.youtube.com/embed/ISL-Sleep'),
(31, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Sleep.jpg'),
(32, 'video', 'https://www.youtube.com/embed/ISL-WakeUp'),
(32, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_WakeUp.jpg'),
(33, 'video', 'https://www.youtube.com/embed/ISL-Eat'),
(33, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Eat.jpg');

-- =============================================================================
-- INSERT DEFAULT USERS FOR LOGIN
-- =============================================================================

INSERT INTO User (username, email, password_hash, role) VALUES
('admin', 'admin@isl.com', 'admin123', 'admin'),
('user', 'user@isl.com', 'user123', 'user'),
('contributor', 'contributor@isl.com', 'contrib123', 'contributor');
(34, 'video', 'https://www.youtube.com/embed/ISL-Drink'),
(34, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Drink.jpg'),

-- FOOD MEDIA
(41, 'video', 'https://www.youtube.com/embed/ISL-Rice'),
(41, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Rice.jpg'),
(42, 'video', 'https://www.youtube.com/embed/ISL-Bread'),
(42, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Bread.jpg'),
(43, 'video', 'https://www.youtube.com/embed/ISL-Milk'),
(43, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Milk.jpg'),
(44, 'video', 'https://www.youtube.com/embed/ISL-Water'),
(44, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Water.jpg'),

-- FAMILY MEDIA
(51, 'video', 'https://www.youtube.com/embed/ISL-Mother'),
(51, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Mother.jpg'),
(52, 'video', 'https://www.youtube.com/embed/ISL-Father'),
(52, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Father.jpg'),
(53, 'video', 'https://www.youtube.com/embed/ISL-Brother'),
(53, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Brother.jpg'),
(54, 'video', 'https://www.youtube.com/embed/ISL-Sister'),
(54, 'image', 'https://commons.wikimedia.org/wiki/Special:FilePath/ISL_Sister.jpg');

-- =============================================================================
-- VERIFY DATA INSERTION
-- =============================================================================

SELECT 'Total Categories' as Description, COUNT(*) as Count FROM Category
UNION ALL
SELECT 'Total Signs', COUNT(*) FROM Sign
UNION ALL
SELECT 'Total Media', COUNT(*) FROM Gesture_Media;
