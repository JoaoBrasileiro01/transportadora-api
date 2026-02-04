-- =========================
-- DADOS INICIAIS (SEED)
-- =========================

-- Caminhões
INSERT INTO caminhoes (id, modelo, placa) VALUES (1, 'Volvo FH', 'ABC1D23')
    ON CONFLICT (id) DO NOTHING;

INSERT INTO caminhoes (id, modelo, placa) VALUES (2, 'Scania R450', 'DEF4G56')
    ON CONFLICT (id) DO NOTHING;

INSERT INTO caminhoes (id, modelo, placa) VALUES (3, 'VW Delivery 9180', 'ZZZ1Z99')
    ON CONFLICT (id) DO NOTHING;

INSERT INTO caminhoes (id, modelo, placa) VALUES (4, 'Mercedes Atego', 'QWE7R89')
    ON CONFLICT (id) DO NOTHING;

INSERT INTO caminhoes (id, modelo, placa) VALUES (5, 'Volvo VM', 'HJK2L34')
    ON CONFLICT (id) DO NOTHING;

-- Motoristas
INSERT INTO motoristas (id, nome, cnh) VALUES (1, 'João Brasileiro', '12345678900')
    ON CONFLICT (id) DO NOTHING;
