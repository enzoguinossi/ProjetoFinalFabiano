USE projeto_final;

INSERT INTO Cliente (nome, cidade, celular, email) VALUES
    ('Enzo Guinossi', 'Teresópolis', '21999990001', 'enzo@email.com'),
    ('Thiago Rocha', 'Teresópolis', '21999990002', 'thiago.rocha@email.com'),
    ('Ruan Nogueira', 'Teresópolis', '21999990003', 'ruan.nogueira@email.com'),
    ('Fabiano Javacoder', 'Teresópolis', '21999990004', 'fabiano.faetec@email.com'),
    ('Gabriel Carrijo', 'Teresópolis', '21999990005', 'clarencio@email.com'),
    ('Diego', 'Teresópolis', '21999990006', 'diego@email.com'),
    ('Jeff', 'Teresópolis', '21999990007', 'jeff@email.com'),
    ('Mariana Oliveira', 'Petrópolis', '21999990008', 'mariana@email.com'),
    ('Lucas Martins', 'Nova Friburgo', '21999990009', 'lucas@email.com'),
    ('Fernanda Souza', 'Teresópolis', '21999990010', 'fernanda@email.com'),
    ('Carlos Henrique', 'Guapimirim', '21999990011', 'carlos@email.com'),
    ('Juliana Lima', 'Magé', '21999990012', 'juliana@email.com'),
    ('Eduardo Gomes', 'Rio de Janeiro', '21999990013', 'eduardo@email.com'),
    ('Patrícia Rocha', 'Niterói', '21999990014', 'patricia@email.com'),
    ('Ricardo Silva', 'Teresópolis', '21999990015', 'ricardo@email.com');
INSERT INTO Garcom (nome, telefone, cpf, salario, turno) VALUES
    ('Ana Pereira', '21988880001', '12345678901', 2500.00, 'MANHA'),
    ('Pedro Costa', '21988880002', '98765432101', 2500.00, 'NOITE'),
    ('Julio Andrade', '21988880003', '11122233344', 2600.00, 'MANHA'),
    ('Camila Ferreira', '21988880004', '22233344455', 2600.00, 'TARDE'),
    ('Rafael Mendes', '21988880005', '33344455566', 2700.00, 'NOITE');
INSERT INTO Mesa (quantidadeLugares, setor, status) VALUES
    (2, 'Salão Interno', 'LIVRE'),
    (4, 'Salão Interno', 'LIVRE'),
    (6, 'Varanda', 'LIVRE'),
    (4, 'Varanda', 'LIVRE'),
    (2, 'VIP', 'LIVRE'),
    (8, 'Salão Interno', 'OCUPADA'),
    (6, 'VIP', 'OCUPADA'),
    (4, 'Área Externa', 'LIVRE'),
    (2, 'Área Externa', 'LIVRE'),
    (10, 'Eventos', 'LIVRE');

UPDATE Mesa SET status = 'OCUPADA' WHERE status = 'RESERVADA';

-- PRATOS
INSERT INTO Prato (nome, descricao, tipo, preco) VALUES
    ('Bruschetta', 'Pão italiano com tomate, manjericão e azeite', 'ENTRADA', 28.00),
    ('Carpaccio', 'Carne bovina fatiada com parmesão', 'ENTRADA', 36.00),
    ('Salada Caesar', 'Alface, frango, parmesão e croutons', 'ENTRADA', 30.00),

    ('Filé à Parmegiana', 'Filé mignon empanado com queijo e molho', 'PRATOPRINCIPAL', 65.00),
    ('Risoto de Camarão', 'Risoto cremoso com camarões', 'PRATOPRINCIPAL', 78.00),
    ('Lasanha Bolonhesa', 'Lasanha tradicional', 'PRATOPRINCIPAL', 55.00),
    ('Salmão Grelhado', 'Salmão com legumes', 'PRATOPRINCIPAL', 82.00),
    ('Hambúrguer Artesanal', 'Blend bovino com batatas', 'PRATOPRINCIPAL', 48.00),

    ('Suco de Laranja', 'Suco natural de laranja', 'BEBIDA', 12.00),
    ('Refrigerante', 'Lata 350ml', 'BEBIDA', 8.00),
    ('Água Mineral', '500ml', 'BEBIDA', 6.00),
    ('Coca-Cola 600ml', 'Garrafa', 'BEBIDA', 10.00),

    ('Petit Gâteau', 'Bolo de chocolate com sorvete', 'SOBREMESA', 32.00),
    ('Pudim', 'Pudim de leite condensado', 'SOBREMESA', 18.00),
    ('Cheesecake', 'Cheesecake de frutas vermelhas', 'SOBREMESA', 27.00);

-- PEDIDOS
INSERT INTO Pedido (data, status, cliente_id, garcom_id, mesa_id) VALUES
    ('2026-06-10', 'PENDENTE', 1, 1, 2),
    ('2026-06-10', 'ATENDIDO', 2, 2, 4),
    ('2026-06-11', 'PENDENTE', 3, 3, 1),
    ('2026-06-11', 'ATENDIDO', 4, 4, 3),
    ('2026-06-12', 'ATENDIDO', 5, 5, 5),
    ('2026-06-12', 'PENDENTE', 6, 2, 8),
    ('2026-06-13', 'PENDENTE', 7, 1, 9),
    ('2026-06-13', 'ATENDIDO', 8, 3, 10),
    ('2026-06-14', 'ATENDIDO', 9, 4, 6),
    ('2026-06-14', 'PENDENTE', 10, 5, 7);

-- ITENS DOS PEDIDOS
INSERT INTO ItemPedido (pedido_id, prato_id, quantidade, precoUnitario, subtotal) VALUES
    (1,1,2,28.00,56.00),
    (1,9,2,12.00,24.00),
    (1,4,1,65.00,65.00),

    (2,4,2,65.00,130.00),
    (2,13,2,32.00,64.00),

    (3,2,1,36.00,36.00),
    (3,5,1,78.00,78.00),
    (3,10,2,8.00,16.00),

    (4,3,1,30.00,30.00),
    (4,7,2,82.00,164.00),
    (4,11,2,6.00,12.00),

    (5,6,2,55.00,110.00),
    (5,14,2,18.00,36.00),

    (6,8,2,48.00,96.00),
    (6,12,2,10.00,20.00),

    (7,4,1,65.00,65.00),
    (7,9,1,12.00,12.00),
    (7,13,1,32.00,32.00),

    (8,5,2,78.00,156.00),
    (8,14,2,18.00,36.00),

    (9,7,1,82.00,82.00),
    (9,10,2,8.00,16.00),

    (10,8,3,48.00,144.00),
    (10,15,3,27.00,81.00);