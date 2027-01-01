insert into question (id, question_level_id, text)
VALUES (1, 1, 'What is 12 + 8?'),
       (2, 1, 'What is 7 × 6?'),
       (3, 1, 'What is 45 - 19?'),
       (4, 1, 'What is 81 ÷ 9?'),
       (5, 1, 'What is half of 36?'),
       (6, 2, 'What is 15% of 200?'),
       (7, 2,
        'What is the next number in the sequence: 2, 4, 8, 16, ...?'),
       (8, 1, 'How many sides does a hexagon have?'),
       (9, 2, 'What is 3/4 of 20?'),
       (10, 1,
        'What is the perimeter of a square with sides of 5 cm?');

insert into answer (question_id, answer_order, text, is_correct)
VALUES (1, 1, '18', false),
                    (1, 2, '20', true),
                    (1, 3, '22', false),
                    (1, 4, '24', false),

                    (2, 1, '36', false),
                    (2, 2, '42', true),
                    (2, 3, '48', false),
                    (2, 4, '49', false),

                    (3, 1, '24', false),
                    (3, 2, '25', false),
                    (3, 3, '26', true),
                    (3, 4, '27', false),

                    (4, 1, '7', false),
                    (4, 2, '8', false),
                    (4, 3, '9', true),
                    (4, 4, '10', false),

                    (5, 1, '16', false),
                    (5, 2, '18', true),
                    (5, 3, '20', false),
                    (5, 4, '22', false),

                    (6, 1, '15', false),
                    (6, 2, '20', false),
                    (6, 3, '25', false),
                    (6, 4, '30', true),

                    (7, 1, '24', false),
                    (7, 2, '30', false),
                    (7, 3, '32', true),
                    (7, 4, '36', false),

                    (8, 1, '5', false),
                    (8, 2, '6', true),
                    (8, 3, '7', false),
                    (8, 4, '8', false),

                    (9, 1, '10', false),
                    (9, 2, '12', false),
                    (9, 3, '15', true),
                    (9, 4, '18', false),

                    (10, 1, '10 cm', false),
                    (10, 2, '15 cm', false),
                    (10, 3, '20 cm', true),
                    (10, 4, '25 cm', false);


