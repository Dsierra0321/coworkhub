INSERT INTO incidents (reserva_id, type, description, created_at)
SELECT id, 'EQUIPMENT', 'Proyector defectuoso', fin
FROM reserva
WHERE id = 2
AND NOT EXISTS (
    SELECT 1 FROM incidents WHERE reserva_id = 2
);

INSERT INTO incidents (reserva_id, type, description, created_at)
SELECT id, 'NOISE', 'Ruido exterior', fin
FROM reserva
WHERE id = 3
AND NOT EXISTS (
    SELECT 1 FROM incidents WHERE reserva_id = 3
);
