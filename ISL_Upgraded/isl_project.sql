-- ============================================================
-- ISL PROJECT - FINAL SQL (matches ER diagram exactly)
-- Real YouTube videos from ISH Shiksha (India's official ISL channel)
-- ============================================================

DROP DATABASE IF EXISTS isl_project;
CREATE DATABASE isl_project;
USE isl_project;

-- ============================================================
-- 1. CATEGORY TABLE
-- ============================================================
CREATE TABLE Category (
    category_id   INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(100),
    description   TEXT
);

INSERT INTO Category (category_name, description) VALUES
('Alphabets',        'ISL Alphabet A to Z signs'),
('Numbers',          'Numerical signs 0 to 100'),
('Greetings',        'Common greeting expressions'),
('Family Relations', 'Family member signs'),
('Emotions',         'Emotional expression signs'),
('Food & Drink',     'Food and beverage related signs'),
('Daily Activities', 'Common daily routine signs'),
('Body Parts',       'Human body parts signs'),
('Animals',          'Animal related signs'),
('Colors',           'Color representation signs'),
('Time',             'Time related signs'),
('Verbs/Actions',    'Action and verb signs'),
('Adjectives',       'Descriptive words'),
('Places',           'Location and place signs'),
('Education',        'School and learning signs'),
('Health',           'Health and medical signs'),
('Travel',           'Transportation and travel signs'),
('Sports',           'Sports and games signs'),
('Professions',      'Job and profession signs'),
('Weather',          'Weather condition signs');

-- ============================================================
-- 2. SIGN TABLE
-- ============================================================
CREATE TABLE Sign (
    sign_id     INT PRIMARY KEY AUTO_INCREMENT,
    sign_word   VARCHAR(100),
    description TEXT,
    category_id INT,
    FOREIGN KEY (category_id) REFERENCES Category(category_id)
);

-- ALPHABETS (sign_id 1-20)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('A', 'Make a fist with thumb resting on side of index finger', 1),
('B', 'Open hand with thumb folded, four fingers extended together', 1),
('C', 'Curved hand forming C shape', 1),
('D', 'Index finger extended upward, thumb and middle finger touch', 1),
('E', 'All fingers curled inward with thumb pointing out', 1),
('F', 'Index and middle finger extended, thumb touches ring finger', 1),
('G', 'Index and thumb extended sideways, others curled', 1),
('H', 'Index and middle finger extended horizontally', 1),
('I', 'Pinky finger extended upward', 1),
('J', 'Pinky finger extended, trace J shape in air', 1),
('K', 'Index finger up, middle finger forward, others curled', 1),
('L', 'Index finger up, thumb extended sideways forming L', 1),
('M', 'Three fingers folded over thumb from fist', 1),
('N', 'Two fingers folded over thumb from fist', 1),
('O', 'Circle made with all fingers touching thumb', 1),
('P', 'Similar to K but palm faces downward', 1),
('Q', 'Similar to G but palm faces downward', 1),
('R', 'Index and middle fingers crossed', 1),
('S', 'Closed fist with thumb over fingers', 1),
('T', 'Thumb between index and middle finger in fist', 1);

-- NUMBERS (sign_id 21-40)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('0',           'O shape with all fingers touching thumb',          2),
('1',           'Raise index finger only',                          2),
('2',           'Raise index and middle fingers',                   2),
('3',           'Raise thumb, index and middle fingers',            2),
('4',           'Raise four fingers, thumb folded',                 2),
('5',           'Open palm with all five fingers raised',           2),
('6',           'Thumb and pinky extended, others curled',          2),
('7',           'Thumb and ring finger touch, others extended',     2),
('8',           'Middle finger and thumb touch, others extended',   2),
('9',           'Index finger and thumb form circle, others up',    2),
('10',          'Thumb up with hand shake',                         2),
('20',          'L shape then close index and thumb',               2),
('30',          'Three fingers then close',                         2),
('50',          'Open hand moves forward',                          2),
('100',         'C shape then 1 hand',                              2),
('One Hundred', 'Both hands show 100',                              2),
('Thousand',    'K hand taps on open palm',                         2),
('First',       'Index finger rotates forward',                     2),
('Second',      'Middle finger rotates forward',                    2),
('Third',       'Ring finger rotates forward',                      2);

-- GREETINGS (sign_id 41-55)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Hello',           'Hand raised to head level, palm open, wave',          3),
('Good Morning',    'Circular motion near chest then point upward',        3),
('Good Afternoon',  'Hand flat at chest level, move to right side',        3),
('Good Evening',    'Hand motion downward from forehead level',            3),
('Good Night',      'Hand lowers slowly as if going to sleep',             3),
('Thank You',       'Flat hand at chin moves forward and downward',        3),
('Please',          'Circular motion of flat hand on chest',               3),
('You Are Welcome', 'Both hands open outward in welcoming motion',         3),
('Excuse Me',       'Hand wave motion in front of body',                   3),
('Sorry',           'Fist on chest rotates in circular motion',            3),
('Yes',             'Fist nods up and down like nodding head',             3),
('No',              'Index and middle fingers close on thumb quickly',     3),
('I Love You',      'Pinky, index, thumb extended simultaneously',         3),
('Congratulations', 'Both hands roll over each other forward',             3),
('Happy Birthday',  'Circular motion at chest level then point forward',   3);

-- FAMILY RELATIONS (sign_id 56-67)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Mother',      'Thumb touches chin, fingers spread open',              4),
('Father',      'Thumb touches forehead, fingers spread open',          4),
('Brother',     'Index finger at temple, move down and forward',        4),
('Sister',      'Open hand touches cheek, move down and forward',       4),
('Son',         'Baby rocking motion, then point forward for boy',      4),
('Daughter',    'Baby rocking motion, then point forward for girl',     4),
('Grandfather', 'Father sign then move hand forward twice',             4),
('Grandmother', 'Mother sign then move hand forward twice',             4),
('Aunt',        'A hand near cheek, circular motion',                   4),
('Uncle',       'U hand near forehead, circular motion',                4),
('Cousin',      'C hand near cheek, shake side to side',                4),
('Family',      'Both F hands circle outward from center',              4);

-- EMOTIONS (sign_id 68-82)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Happy',     'Flat hands brush upward on chest in circular motion',    5),
('Sad',       'Both open hands pull down from face slowly',             5),
('Angry',     'Curved fingers at face, pull outward sharply',           5),
('Scared',    'Both hands move inward toward chest quickly',            5),
('Excited',   'Alternating middle fingers brush up on chest',           5),
('Confused',  'Index finger circles at temple with head tilt',          5),
('Tired',     'Both bent hands drop down from shoulder level',          5),
('Surprised', 'Both open hands shoot up from sides quickly',            5),
('Bored',     'Index finger twists at side of nose',                    5),
('Jealous',   'Hooked index finger pulls from corner of mouth',         5),
('Proud',     'Thumb slides upward on chest',                           5),
('Shy',       'Both hands cover face and pull away',                    5),
('Calm',      'Both palms face down, push downward slowly',             5),
('Worried',   'Alternating hands circle in front of face',              5),
('Relaxed',   'Both open hands pull back toward body slowly',           5);

-- FOOD & DRINK (sign_id 83-102)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Rice',       'Pinched fingers mimic picking rice from bowl',          6),
('Bread',      'Flat hand slices downward across other palm',           6),
('Milk',       'Two fists open and close as if squeezing',              6),
('Water',      'W hand taps chin twice',                                6),
('Tea',        'T hand held like cup, sipping motion',                  6),
('Coffee',     'One fist circles over other closed fist',               6),
('Apple',      'Bent index knuckle twists on cheek',                    6),
('Orange',     'C hand squeezes at cheek repeatedly',                   6),
('Banana',     'Mime peeling banana with both hands',                   6),
('Chicken',    'Thumb and index finger peck at mouth',                  6),
('Fish',       'Flat hand wiggles forward like swimming fish',          6),
('Meat',       'Pinched fingers squeeze palm of other hand',            6),
('Vegetables', 'V hand makes side to side picking motion',              6),
('Salt',       'Alternating index and middle fingers tap each other',   6),
('Sugar',      'Index and middle fingers brush downward on chin',       6),
('Sweet',      'Index finger brushes forward off tip of tongue',        6),
('Eat',        'Flat O hand taps mouth twice',                          6),
('Drink',      'C hand tips toward mouth like holding cup',             6),
('Cook',       'Flat hand flips over on other flat palm',               6),
('Hungry',     'C hand moves down front of chest',                      6);

-- DAILY ACTIVITIES (sign_id 103-117)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Sleep',    'Head tilts onto flat hand, eyes close',                   7),
('Wake Up',  'Index fingers at eyes flick open outward',                7),
('Work',     'Both fists tap together at wrists repeatedly',            7),
('Play',     'Y hands shake side to side simultaneously',               7),
('Study',    'Flat hand wiggles fingers toward open palm',              7),
('Read',     'V hand moves down open palm as if reading page',          7),
('Write',    'Pinched fingers mime writing on open palm',               7),
('Walk',     'Two flat hands alternately move forward',                 7),
('Run',      'Hook index fingers, pull forward quickly',                7),
('Sit',      'Bent V fingers sit on flat index and middle finger',      7),
('Stand',    'V fingers stand upright on flat palm',                    7),
('Dance',    'V hand sways side to side over flat palm',                7),
('Sing',     'Open hand waves back and forth near mouth',               7),
('Bath',     'Both fists scrub up and down on chest',                   7),
('Clean',    'Flat hand wipes across other flat palm',                  7);

-- BODY PARTS (sign_id 118-135)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Head',     'Tap top of head with flat hand twice',                    8),
('Face',     'Index finger circles around face',                        8),
('Eye',      'Point to eye with index finger',                          8),
('Ear',      'Point to ear with index finger',                          8),
('Nose',     'Point to tip of nose with index finger',                  8),
('Mouth',    'Index finger circles around mouth',                       8),
('Teeth',    'Index finger taps upper teeth',                           8),
('Neck',     'Flat hand traces around neck',                            8),
('Shoulder', 'Pat shoulder with flat hand',                             8),
('Arm',      'Opposite hand runs down length of arm',                   8),
('Hand',     'Point to back of hand',                                   8),
('Finger',   'Point to each finger with opposite index',                8),
('Chest',    'Pat chest with flat hand twice',                          8),
('Stomach',  'Pat stomach area with flat hand',                         8),
('Leg',      'Pat leg with both hands',                                 8),
('Foot',     'Point down to foot',                                      8),
('Back',     'Pat lower back area with flat hand',                      8),
('Heart',    'Cross hands over heart on chest',                         8);

-- ANIMALS (sign_id 136-155)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Dog',       'Pat thigh then snap fingers',                            9),
('Cat',       'Pinched fingers pull from cheek like whiskers',          9),
('Bird',      'Index and thumb open and close at mouth like beak',      9),
('Fish',      'Flat hand wiggles forward at wrist',                     9),
('Lion',      'Curved hand pulls back over head like mane',             9),
('Tiger',     'Bent fingers claw downward from face',                   9),
('Elephant',  'Hand curves down from nose like trunk',                  9),
('Monkey',    'Hands scratch under armpits alternately',                9),
('Snake',     'Index finger winds forward like snake moving',           9),
('Cow',       'Pinky and index extend from fist at temples',            9),
('Horse',     'Index and middle finger on head flap like ears',         9),
('Pig',       'Index finger pushes up on nose repeatedly',              9),
('Rabbit',    'Both hands have two fingers up and bend forward',        9),
('Butterfly', 'Both hands clasp thumbs, fingers flutter',               9),
('Bee',       'Index finger circles then lands on arm',                 9),
('Spider',    'Crossed hands crawl forward with wiggling fingers',      9),
('Turtle',    'One hand arched over other moving thumb',                9),
('Parrot',    'Hand opens and closes at mouth like beak talking',       9),
('Frog',      'Two fingers leap forward from under chin',               9),
('Sheep',     'V fingers mime cutting wool from arm',                   9);

-- COLORS (sign_id 156-167)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Red',    'Index finger brushes downward off lips',                    10),
('Blue',   'B hand shakes slightly side to side',                       10),
('Yellow', 'Y hand shakes slightly side to side',                       10),
('Green',  'G hand shakes slightly side to side',                       10),
('Black',  'Index finger traces across forehead',                       10),
('White',  'Open hand pulls away from chest, fingers close',            10),
('Pink',   'P hand brushes down from chin twice',                       10),
('Orange', 'C hand opens and closes at chin',                           10),
('Purple', 'P hand shakes side to side',                                10),
('Brown',  'B hand slides down cheek',                                  10),
('Gray',   'Both open hands fingers interlock back and forth',          10),
('Gold',   'G hand at ear, slides down with shake',                     10);

-- TIME (sign_id 168-182)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Now',       'Y hands drop quickly downward',                          11),
('Today',     'Y hands move together downward',                         11),
('Yesterday', 'Thumb moves backward over shoulder',                     11),
('Tomorrow',  'Thumb arcs forward from cheek',                          11),
('Monday',    'M hand circles in neutral space',                        11),
('Tuesday',   'T hand circles in neutral space',                        11),
('Wednesday', 'W hand circles in neutral space',                        11),
('Thursday',  'H hand circles in neutral space',                        11),
('Friday',    'F hand circles in neutral space',                        11),
('Saturday',  'S hand circles in neutral space',                        11),
('Sunday',    'Both open hands circle outward',                         11),
('Morning',   'Bent arm rises like the sun at horizon',                 11),
('Afternoon', 'Flat forearm angles downward past mid-day',              11),
('Evening',   'Flat hand bends down at horizon level',                  11),
('Night',     'Bent hand arcs down over other flat arm',                11);

-- VERBS/ACTIONS (sign_id 183-202)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Go',         'Index fingers point forward and move away',             12),
('Come',       'Index fingers point and curl toward body',              12),
('Give',       'Flat O hand moves forward opening slightly',            12),
('Take',       'Open hand closes and pulls back toward body',           12),
('Make',       'Both fists stack and twist',                            12),
('Know',       'Flat hand taps side of forehead',                       12),
('Understand', 'Index finger flicks up from closed fist at forehead',  12),
('See',        'V hand points from eyes outward',                       12),
('Hear',       'Index finger circles toward ear',                       12),
('Feel',       'Middle finger brushes up chest',                        12),
('Love',       'Cross arms over chest',                                 12),
('Hate',       'Middle fingers flick outward from thumbs',              12),
('Want',       'Curved hands pull inward toward body',                  12),
('Need',       'Bent index finger pulls downward',                      12),
('Help',       'Flat hand lifts other closed fist upward',              12),
('Teach',      'Pinched hands move forward from forehead',              12),
('Learn',      'Open hand at chin closes as it moves to forehead',      12),
('Speak',      'Index finger circles forward from mouth',               12),
('Listen',     'Cupped hand at ear',                                    12),
('Think',      'Index finger taps temple',                              12);

-- ADJECTIVES (sign_id 203-217)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Big',    'Both C hands spread wide apart',                            13),
('Small',  'Both flat hands move close together',                       13),
('Tall',   'Flat hand raises high above head',                          13),
('Short',  'Flat hand holds low near ground',                           13),
('Long',   'Index finger traces up long arm',                           13),
('Fast',   'Bent index fingers flick forward quickly',                  13),
('Slow',   'One hand slides slowly up other hand',                      13),
('Hot',    'Curved hand pulls away from mouth quickly',                 13),
('Cold',   'Both fists shake close to body',                            13),
('Clean',  'Flat hand wipes across other palm',                         13),
('Dirty',  'Open hand under chin, fingers wiggle',                      13),
('Good',   'Flat hand at mouth moves forward and down',                 13),
('Bad',    'Flat hand at mouth flips down and away',                    13),
('New',    'Curved hand slides across open palm',                       13),
('Old',    'S hand moves down from chin like beard',                    13);

-- PLACES (sign_id 218-229)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Home',     'Bent hand moves from mouth to cheek',                     14),
('School',   'Flat hands clap together twice',                          14),
('Hospital', 'H hand draws cross on upper arm',                         14),
('Library',  'L hand circles in neutral space',                         14),
('Market',   'Bent hands swing side to side at wrists',                 14),
('Park',     'P hand brushes forward twice',                            14),
('Beach',    'B hand makes wave motion near waist',                     14),
('Mountain', 'Both fists rise to peak shape',                           14),
('River',    'R hand flows forward with wave motion',                   14),
('City',     'Bent hands touch fingertips repeatedly moving apart',     14),
('Country',  'C hand circles on upper arm then flat hand forward',      14),
('World',    'W hands circle around each other',                        14);

-- EDUCATION (sign_id 230-241)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Book',    'Both flat hands open like a book',                         15),
('Pen',     'Pinched fingers mime writing on palm',                     15),
('Paper',   'Both flat hands brush together twice',                     15),
('Class',   'C hands form shape then move apart',                       15),
('Student', 'Hand takes from open palm, moves to forehead',             15),
('Teacher', 'Pinched hands push forward from forehead',                 15),
('Test',    'Index fingers cross like X',                               15),
('Exam',    'Both X fingers move forward',                              15),
('Pass',    'P hand moves forward past other hand',                     15),
('Fail',    'Index finger traces down in failure gesture',              15),
('Grade',   'G hand shows level then number',                           15),
('Pencil',  'Pinched fingers write on palm more lightly',               15);

-- HEALTH (sign_id 242-256)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Sick',      'Middle finger taps forehead, other middle finger taps stomach', 16),
('Healthy',   'Both S hands move down from shoulders strongly',               16),
('Doctor',    'D or M hand taps wrist pulse point',                           16),
('Medicine',  'Middle finger stirs on open palm',                             16),
('Pain',      'Index fingers point together jabbing repeatedly',              16),
('Hurt',      'Index fingers jab toward each other repeatedly',               16),
('Accident',  'Both A hands crash into each other',                           16),
('Fire',      'Both hands flutter upward like flames',                        16),
('Blood',     'Index finger taps back of hand, then flows down',              16),
('Heal',      'H hand moves across body toward healthy area',                 16),
('Vaccine',   'Index finger taps upper arm twice',                            16),
('Rest',      'Both crossed arms rest on chest',                              16),
('Fever',     'Bent hand at forehead, then shake',                            16),
('Cold',      'Both fists shake near body shivering',                         16),
('Hospital',  'H hand draws plus sign on upper arm',                          16);

-- TRAVEL (sign_id 257-268)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Car',      'Both fists mime steering wheel turning',                  17),
('Train',    'H fingers rub back and forth on H fingers',               17),
('Bus',      'Both hands hold steering wheel then move forward',        17),
('Airplane', 'Y hand with index extended glides forward',               17),
('Ship',     'Flat hand rocks on other flat hand like waves',           17),
('Bicycle',  'Both fists pedal in circular alternating motion',         17),
('Walk',     'Two flat hands alternate stepping forward',               17),
('Run',      'Index fingers hook together, pull forward fast',          17),
('Fly',      'Y hand moves forward and upward',                         17),
('Jump',     'V fingers jump up off flat palm',                         17),
('Climb',    'Alternating hands grab upward like climbing',             17),
('Swim',     'Both flat hands push outward in breaststroke',            17);

-- SPORTS (sign_id 269-283)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Cricket',    'Both hands mime batting stance and swing',              18),
('Football',   'Fingers interlace then separate forward',               18),
('Basketball', 'Both hands dribble then shoot upward',                  18),
('Tennis',     'Open hand mimes forehand swing',                        18),
('Badminton',  'Open hand mimes shuttle serve upward',                  18),
('Volleyball', 'Both hands push upward like setting ball',              18),
('Hockey',     'Bent index finger pushes forward on ground',            18),
('Swimming',   'Both arms alternate freestyle stroke',                  18),
('Running',    'Index fingers hook and pull alternately fast',          18),
('Walking',    'Two fingers walk across flat palm',                     18),
('Jumping',    'V fingers jump up and down on palm',                    18),
('Cycling',    'Both fists pedal forward in circles',                   18),
('Boxing',     'Both fists punch alternately forward',                  18),
('Climbing',   'Alternating hands pull upward',                         18),
('Wrestling',  'Both hands grapple and push each other',                18);

-- PROFESSIONS (sign_id 284-298)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Doctor',      'M or D hand taps wrist checking pulse',               19),
('Teacher',     'Both pinched hands push forward from temples',        19),
('Engineer',    'E hand mimes building or measuring',                  19),
('Farmer',      'F hand moves across brow then mime plowing',          19),
('Chef',        'C hand stirs then flat hand on head like hat',        19),
('Police',      'C hand taps badge location on chest',                 19),
('Soldier',     'S hand salutes firmly at forehead',                   19),
('Driver',      'Both fists steer wheel side to side',                 19),
('Pilot',       'Y hand with index glides and tilts',                  19),
('Nurse',       'N hand taps wrist then caring motion',                19),
('Lawyer',      'L hand on flat palm like scales of justice',          19),
('Scientist',   'S hands mime experiment mixing',                      19),
('Artist',      'A hand paints in air with brush motion',              19),
('Musician',    'Both hands strum or play instrument',                 19),
('Businessman', 'B hand with briefcase motion',                        19);

-- WEATHER (sign_id 299-310)
INSERT INTO Sign (sign_word, description, category_id) VALUES
('Sunny',       'Both open hands circle and radiate outward',          20),
('Rainy',       'Both open hands flutter downward like rain',          20),
('Cloudy',      'Both C hands move side to side above head',           20),
('Windy',       'Both open hands sweep side to side strongly',         20),
('Thunder',     'Index finger zigzags then both ears covered',         20),
('Lightning',   'Index finger traces fast zigzag downward',            20),
('Fog',         'Both open hands wave slowly in front of face',        20),
('Snow',        'Both open hands flutter slowly downward',             20),
('Hot',         'Curved hand pulls sharply from mouth',                20),
('Storm',       'Both hands swirl turbulently in circles',             20),
('Rainbow',     'R hand arcs from one side to the other',              20),
('Cold',        'Both fists shake close to body shivering',            20);

-- ============================================================
-- 3. DATASET_SOURCE TABLE
-- ============================================================
CREATE TABLE Dataset_Source (
    dataset_id      INT PRIMARY KEY AUTO_INCREMENT,
    dataset_name    VARCHAR(100),
    source_platform VARCHAR(100),
    license_type    VARCHAR(50),
    year            INT
);

INSERT INTO Dataset_Source (dataset_name, source_platform, license_type, year) VALUES
('ISL Dictionary - Everyday Terms',     'ISLRTC YouTube',       'Government Open',  2023),
('ISL Comprehensive Dataset v1.0',      'Kaggle',               'Creative Commons', 2023),
('ISH Shiksha Video Series',            'YouTube - ISH Shiksha','Public Education', 2022),
('ISL Research Initiative',             'IIT Madras',           'Academic License', 2023),
('ISL Community Collection',            'GitHub',               'Open Source',      2023);

-- ============================================================
-- 4. GESTURE_MEDIA TABLE
-- ============================================================
CREATE TABLE Gesture_Media (
    media_id    INT PRIMARY KEY AUTO_INCREMENT,
    media_type  VARCHAR(50),
    media_path  TEXT,
    sign_id     INT,
    dataset_id  INT,
    FOREIGN KEY (sign_id)    REFERENCES Sign(sign_id),
    FOREIGN KEY (dataset_id) REFERENCES Dataset_Source(dataset_id)
);

INSERT INTO Gesture_Media (media_type, media_path, sign_id, dataset_id) VALUES
('video', 'https://www.youtube.com/embed/scxLw_JzUYM', 41, 3),
('video', 'https://www.youtube.com/embed/swQX2Ca4Otg', 42, 3),
('video', 'https://www.youtube.com/embed/swQX2Ca4Otg', 43, 3),
('video', 'https://www.youtube.com/embed/swQX2Ca4Otg', 45, 3),
('video', 'https://www.youtube.com/embed/kZi-Fy53CD4', 46, 3),
('video', 'https://www.youtube.com/embed/kZi-Fy53CD4', 50, 3),
('video', 'https://www.youtube.com/embed/z7Z1E4PIfK4', 55, 3),
('video', 'https://www.youtube.com/embed/d2wZuQsM1_w', 56, 3),
('video', 'https://www.youtube.com/embed/d2wZuQsM1_w', 57, 3),
('video', 'https://www.youtube.com/embed/d2wZuQsM1_w', 60, 3),
('video', 'https://www.youtube.com/embed/d2wZuQsM1_w', 61, 3),
('video', 'https://www.youtube.com/embed/8ZxRcgWP41I', 68, 3),
('video', 'https://www.youtube.com/embed/8ZxRcgWP41I', 69, 3),
('video', 'https://www.youtube.com/embed/L05M2jG1HjA', 86, 3),
('video', 'https://www.youtube.com/embed/WwZf2J0pZHA', 119, 3),
('video', 'https://www.youtube.com/embed/RrAsItuHElQ', 190, 3),
('video', 'https://www.youtube.com/embed/WwZf2J0pZHA', 197, 3),
('video', 'https://www.youtube.com/embed/WwZf2J0pZHA', 201, 3),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 1,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 2,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 3,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 4,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 5,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 6,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 7,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 8,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 9,  1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 10, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 11, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 12, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 13, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 14, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 15, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 16, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 17, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 18, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 19, 1),
('video', 'https://www.youtube.com/embed/Vj_13bdU4dU', 20, 1),
('video', 'https://www.youtube.com/embed/oCIr48Hx41o', 172, 3),
('video', 'https://www.youtube.com/embed/oCIr48Hx41o', 173, 3),
('video', 'https://www.youtube.com/embed/oCIr48Hx41o', 174, 3),
('video', 'https://www.youtube.com/embed/oCIr48Hx41o', 175, 3),
('video', 'https://www.youtube.com/embed/oCIr48Hx41o', 176, 3),
('video', 'https://www.youtube.com/embed/oCIr48Hx41o', 177, 3),
('video', 'https://www.youtube.com/embed/oCIr48Hx41o', 178, 3);

-- ============================================================
-- 5. CONTRIBUTOR TABLE
-- ============================================================
CREATE TABLE Contributor (
    contributor_id   INT PRIMARY KEY AUTO_INCREMENT,
    contributor_name VARCHAR(100),
    organization     VARCHAR(100),
    country          VARCHAR(50)
);

INSERT INTO Contributor (contributor_name, organization, country) VALUES
('Ravi Kumar',    'IIT Madras',                    'India'),
('Priya Sharma',  'ISL Research Center',           'India'),
('Amit Patel',    'ISLRTC New Delhi',              'India'),
('Anita Desai',   'Deaf Enabled Foundation',       'India'),
('Rajesh Singh',  'ISH News',                      'India'),
('Kavya Reddy',   'CSIR Hyderabad',               'India'),
('Vikram Gupta',  'TCS Accessibility Lab',         'India'),
('Neha Verma',    'Microsoft India',               'India'),
('Deepak Mishra', 'Google India',                  'India'),
('Anjali Nair',   'IBM India Research',            'India');

-- ============================================================
-- 6. SIGN_CONTRIBUTOR TABLE
-- ============================================================
CREATE TABLE Sign_Contributor (
    sign_id        INT,
    contributor_id INT,
    PRIMARY KEY (sign_id, contributor_id),
    FOREIGN KEY (sign_id)        REFERENCES Sign(sign_id),
    FOREIGN KEY (contributor_id) REFERENCES Contributor(contributor_id)
);

INSERT INTO Sign_Contributor (sign_id, contributor_id) VALUES
(1, 1), (1, 2), (2, 1), (2, 3),
(3, 2), (3, 4), (4, 1), (4, 5),
(5, 2), (5, 6), (6, 3), (6, 7),
(7, 1), (7, 8), (8, 2), (8, 9),
(9, 3), (9, 10),(10, 1),(10, 2),
(41, 2),(41, 4),(42, 1),(42, 5),
(46, 2),(46, 6),(56, 1),(56, 8),
(57, 2),(57, 9),(68, 3),(68, 10),
(69, 1),(69, 2),(86, 3),(86, 4),
(183,1),(183,5),(190,2),(190,6);

-- ============================================================
-- 7. USER TABLE
-- ============================================================
CREATE TABLE User (
    user_id   INT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(100),
    email     VARCHAR(100)
);

INSERT INTO User (user_name, email) VALUES
('student1',      'student1@example.com'),
('student2',      'student2@example.com'),
('teacher1',      'teacher1@example.com'),
('researcher1',   'researcher1@example.com'),
('admin',         'admin@example.com'),
('parent1',       'parent1@example.com'),
('learner1',      'learner1@example.com'),
('professional1', 'professional1@example.com'),
('guest_user',    'guest@example.com'),
('developer1',    'dev1@example.com');

-- ============================================================
-- 8. SEARCH_HISTORY TABLE
-- ============================================================
CREATE TABLE Search_History (
    search_id   INT PRIMARY KEY AUTO_INCREMENT,
    user_id     INT,
    search_word VARCHAR(100),
    search_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES User(user_id)
);

INSERT INTO Search_History (user_id, search_word, search_time) VALUES
(1, 'Hello',        '2024-01-01 09:00:00'),
(1, 'Mother',       '2024-01-01 09:15:00'),
(1, 'Thank You',    '2024-01-01 09:30:00'),
(2, 'Numbers',      '2024-01-02 10:00:00'),
(2, 'Family',       '2024-01-02 10:30:00'),
(3, 'Sorry',        '2024-01-03 14:00:00'),
(3, 'Happy',        '2024-01-03 14:45:00'),
(4, 'Doctor',       '2024-01-04 11:00:00'),
(5, 'Colors',       '2024-01-05 15:30:00'),
(6, 'Animals',      '2024-01-06 10:15:00'),
(1, 'Alphabet',     '2024-01-07 09:45:00'),
(2, 'Greetings',    '2024-01-07 11:20:00'),
(3, 'Monday',       '2024-01-08 14:15:00'),
(4, 'Cricket',      '2024-01-08 16:00:00'),
(5, 'Sick',         '2024-01-09 12:30:00'),
(6, 'Car',          '2024-01-09 15:45:00'),
(7, 'Work',         '2024-01-10 09:00:00'),
(8, 'Teacher',      '2024-01-10 13:30:00'),
(9, 'Love',         '2024-01-11 10:00:00'),
(10,'Help',         '2024-01-11 14:00:00');

-- ============================================================
-- VERIFICATION QUERIES
-- ============================================================
SELECT 'CATEGORIES'     AS Table_Name, COUNT(*) AS Total FROM Category      UNION ALL
SELECT 'SIGNS',          COUNT(*) FROM Sign                                  UNION ALL
SELECT 'DATASET_SOURCE', COUNT(*) FROM Dataset_Source                        UNION ALL
SELECT 'MEDIA FILES',    COUNT(*) FROM Gesture_Media                         UNION ALL
SELECT 'CONTRIBUTORS',   COUNT(*) FROM Contributor                           UNION ALL
SELECT 'SIGN_CONTRIB',   COUNT(*) FROM Sign_Contributor                      UNION ALL
SELECT 'USERS',          COUNT(*) FROM User                                  UNION ALL
SELECT 'SEARCH HISTORY', COUNT(*) FROM Search_History;

-- Signs with real video media
SELECT s.sign_word, c.category_name, gm.media_type, gm.media_path, ds.source_platform
FROM Sign s
JOIN Category c         ON s.category_id  = c.category_id
JOIN Gesture_Media gm   ON s.sign_id      = gm.sign_id
JOIN Dataset_Source ds  ON gm.dataset_id  = ds.dataset_id
ORDER BY s.sign_id;

-- Category sign counts
SELECT c.category_name, COUNT(s.sign_id) AS total_signs
FROM Category c
LEFT JOIN Sign s ON c.category_id = s.category_id
GROUP BY c.category_name
ORDER BY total_signs DESC;

-- Top searches  (FIXED: was Search_Historyx``)
SELECT search_word, COUNT(*) AS search_count
FROM Search_History
GROUP BY search_word
ORDER BY search_count DESC
LIMIT 10;
