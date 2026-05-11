INSERT INTO drones (drone_id, model, owner_name, owner_contact, status, created_at)
SELECT 'UAV-1001', '大疆 Mavic 3', '张强', '13800001111', 'ACTIVE', '2026-05-10 08:10:00'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM drones WHERE drone_id = 'UAV-1001');

INSERT INTO drones (drone_id, model, owner_name, owner_contact, status, created_at)
SELECT 'UAV-1002', '大疆 Air 3', '李娜', '13800002222', 'ACTIVE', '2026-05-10 09:15:00'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM drones WHERE drone_id = 'UAV-1002');

INSERT INTO drones (drone_id, model, owner_name, owner_contact, status, created_at)
SELECT 'UAV-1003', '极飞 P100', '王浩', '13800003333', 'INACTIVE', '2026-05-09 14:20:00'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM drones WHERE drone_id = 'UAV-1003');

INSERT INTO airspaces (name, type, polygon_json, description, created_at)
SELECT '市中心禁飞区', 'FORBIDDEN', '[[116.334,39.882],[116.394,39.882],[116.394,39.932],[116.334,39.932]]', '用于城市核心区管控。', '2026-05-09 10:00:00'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM airspaces WHERE name = '市中心禁飞区');

INSERT INTO airspaces (name, type, polygon_json, description, created_at)
SELECT '北部限飞区', 'LIMITED', '[[116.350,39.944],[116.455,39.944],[116.455,40.010],[116.350,40.010]]', '限制高度与航线的过渡空域。', '2026-05-09 10:10:00'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM airspaces WHERE name = '北部限飞区');

INSERT INTO airspaces (name, type, polygon_json, description, created_at)
SELECT '测试可飞区', 'ALLOWED', '[[116.250,39.820],[116.470,39.820],[116.470,39.875],[116.250,39.875]]', '允许测试和演示飞行。', '2026-05-09 10:20:00'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM airspaces WHERE name = '测试可飞区');

INSERT INTO flight_logs (drone_id, start_time, end_time, duration, area_id, status)
SELECT 'UAV-1001', '2026-05-11 08:00:00', '2026-05-11 08:18:00', 1080, 3, 'COMPLETED'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM flight_logs
    WHERE drone_id = 'UAV-1001' AND start_time = '2026-05-11 08:00:00' AND end_time = '2026-05-11 08:18:00'
);

INSERT INTO flight_logs (drone_id, start_time, end_time, duration, area_id, status)
SELECT 'UAV-1002', '2026-05-11 09:05:00', '2026-05-11 09:16:00', 660, 2, 'COMPLETED'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM flight_logs
    WHERE drone_id = 'UAV-1002' AND start_time = '2026-05-11 09:05:00' AND end_time = '2026-05-11 09:16:00'
);

INSERT INTO flight_logs (drone_id, start_time, end_time, duration, area_id, status)
SELECT 'UAV-1003', '2026-05-11 09:30:00', '2026-05-11 09:38:00', 480, 1, 'ABORTED'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM flight_logs
    WHERE drone_id = 'UAV-1003' AND start_time = '2026-05-11 09:30:00' AND end_time = '2026-05-11 09:38:00'
);

INSERT INTO flight_logs (drone_id, start_time, end_time, duration, area_id, status)
SELECT 'UAV-1001', '2026-05-11 11:20:00', '2026-05-11 11:35:00', 900, 2, 'COMPLETED'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM flight_logs
    WHERE drone_id = 'UAV-1001' AND start_time = '2026-05-11 11:20:00' AND end_time = '2026-05-11 11:35:00'
);

INSERT INTO flight_logs (drone_id, start_time, end_time, duration, area_id, status)
SELECT 'UAV-1002', '2026-05-11 12:10:00', '2026-05-11 12:22:00', 720, 3, 'COMPLETED'
FROM DUAL
WHERE NOT EXISTS (
    SELECT 1 FROM flight_logs
    WHERE drone_id = 'UAV-1002' AND start_time = '2026-05-11 12:10:00' AND end_time = '2026-05-11 12:22:00'
);

INSERT INTO realtime_positions (drone_id, latitude, longitude, altitude, speed, heading, timestamp, is_valid)
SELECT 'UAV-1001', 39.900, 116.360, 128.5, 12.4, 45, '2026-05-11 13:10:00', 1
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM realtime_positions WHERE drone_id = 'UAV-1001' AND timestamp = '2026-05-11 13:10:00');

INSERT INTO realtime_positions (drone_id, latitude, longitude, altitude, speed, heading, timestamp, is_valid)
SELECT 'UAV-1002', 39.955, 116.410, 96.2, 8.1, 88, '2026-05-11 13:11:00', 1
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM realtime_positions WHERE drone_id = 'UAV-1002' AND timestamp = '2026-05-11 13:11:00');

INSERT INTO realtime_positions (drone_id, latitude, longitude, altitude, speed, heading, timestamp, is_valid)
SELECT 'UAV-1003', 39.860, 116.315, 70.0, 5.5, 120, '2026-05-11 13:12:00', 1
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM realtime_positions WHERE drone_id = 'UAV-1003' AND timestamp = '2026-05-11 13:12:00');

INSERT INTO realtime_positions (drone_id, latitude, longitude, altitude, speed, heading, timestamp, is_valid)
SELECT 'UAV-1001', 39.889, 116.380, 132.0, 11.7, 53, '2026-05-11 13:13:00', 1
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM realtime_positions WHERE drone_id = 'UAV-1001' AND timestamp = '2026-05-11 13:13:00');

INSERT INTO realtime_positions (drone_id, latitude, longitude, altitude, speed, heading, timestamp, is_valid)
SELECT 'UAV-1002', 39.969, 116.442, 103.0, 9.8, 93, '2026-05-11 13:14:00', 1
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM realtime_positions WHERE drone_id = 'UAV-1002' AND timestamp = '2026-05-11 13:14:00');
