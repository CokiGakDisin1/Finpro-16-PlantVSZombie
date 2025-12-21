-- Insert sample players with coins and diamonds
INSERT INTO players (username, created_at, coins, diamonds, total_games_played) VALUES
('player1', NOW(), 1500, 25, 10),
('player2', NOW(), 3200, 50, 25),
('player3', NOW(), 500, 5, 3);

-- Insert sample achievements
INSERT INTO achievements (achievement_key, name, description, icon_path) VALUES
('first_game', 'First Game', 'Play your first game', '/icons/first_game.png'),
('zombie_slayer', 'Zombie Slayer', 'Kill 100 zombies', '/icons/zombie_slayer.png'),
('survivor', 'Survivor', 'Survive 60 seconds', '/icons/survivor.png'),
('coin_collector', 'Coin Collector', 'Collect 500 coins', '/icons/coin_collector.png');

-- Insert sample unlockable plants
INSERT INTO unlockable_plants (plant_key, name, description, unlock_cost, icon_path) VALUES
('ice_melon', 'Ice Melon', 'Freezes zombies with icy melons', 50, '/icons/ice_melon.png'),
('tall_nut', 'Tall-nut', 'Tall plant that blocks zombies', 75, '/icons/tall_nut.png'),
('laser_bean', 'Laser Bean', 'Shoots laser at zombies', 100, '/icons/laser_bean.png'),
('cactus', 'Cactus', 'Shoots spikes at zombies', 60, '/icons/cactus.png'),
('cobcannon', 'Cob Cannon', 'Launches twin cob missiles', 120, '/icons/cobcannon.png'),
('doom_shroom', 'Doom Shroom', 'Creates a huge explosion and crater', 0, '/icons/doom_shroom.png'),
('cat_tail', 'Cat Tail', 'Homing spikes from the water', 0, '/icons/cat_tail.png');

-- Insert sample game sessions for player1
INSERT INTO game_sessions (player_id, time_survived, zombies_killed, coins_collected, played_at) VALUES
(1, 120, 15, 300, NOW() - INTERVAL '2' DAY),
(1, 180, 25, 450, NOW() - INTERVAL '1' DAY),
(1, 150, 20, 400, NOW());

-- Insert sample game sessions for player2
INSERT INTO game_sessions (player_id, time_survived, zombies_killed, coins_collected, played_at) VALUES
(2, 240, 40, 600, NOW() - INTERVAL '3' DAY),
(2, 200, 35, 550, NOW() - INTERVAL '2' DAY),
(2, 300, 50, 700, NOW() - INTERVAL '1' DAY),
(2, 220, 38, 620, NOW());

-- Insert player achievements
INSERT INTO player_achievements (player_id, achievement_id, unlocked_at) VALUES
(1, 1, NOW() - INTERVAL '10' DAY),
(1, 3, NOW() - INTERVAL '5' DAY),
(2, 1, NOW() - INTERVAL '20' DAY),
(2, 2, NOW() - INTERVAL '15' DAY),
(2, 3, NOW() - INTERVAL '10' DAY),
(2, 4, NOW() - INTERVAL '5' DAY);

-- Insert unlocked plants for players
INSERT INTO player_unlocked_plants (player_id, plant_id, unlocked_at) VALUES
(1, 1, NOW() - INTERVAL '7' DAY),
(1, 2, NOW() - INTERVAL '3' DAY),
(2, 1, NOW() - INTERVAL '18' DAY),
(2, 2, NOW() - INTERVAL '15' DAY),
(2, 3, NOW() - INTERVAL '10' DAY),
(2, 4, NOW() - INTERVAL '5' DAY);
