package modelos;
import java.sql.*;
public class ConexaoSGBD {
	private static final String URL ="jdbc:postgresql://localhost:5432/StockFlow";
	private static final String usuario ="postgres";
	private static final String senha ="senha123";
	
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL, usuario, senha);
	}
	
	
}
/*
 -- Database: StockFlow

-- DROP DATABASE IF EXISTS "StockFlow";
--drop table cliente;

create table cliente (
cod_cliente serial primary key,
nome_cliente varchar not null,
cpf_cliente char(11),
email_cliente varchar
);
--insert into cliente (nome_cliente, cpf_cliente) values ('Erick', '33311122245');
create table pagamento(
cod_pagamento serial primary key,
forma_pagamento varchar,
status_pagamento varchar,
data_pagamento timestamp default current_timestamp
);
create table pedido(
cod_pedido serial primary key,
cod_cliente int,
cod_pagamento int,
data_pedido timestamp default current_timestamp,
valor_pedido real,
status_pedido varchar,
constraint fk_cod_cliente foreign key (cod_cliente) references cliente(cod_cliente),
constraint fk_cod_pagamento foreign key (cod_pagamento) references pagamento(cod_pagamento)
);

create table categoria(
cod_categoria serial primary key,
nome_categoria varchar,
descricao varchar
);

create table produto(
cod_produto serial primary key,
cod_categoria int,
nome_produto varchar,
preco_produto real,
qtd_estoque int,
constraint fk_cod_categoria foreign key (cod_categoria) references categoria(cod_categoria)
);

create table pedido_produto(
cod_pedido int,
cod_produto int,
qtd_comprada int,
constraint pk_pedido_produto primary key (cod_pedido, cod_produto),
constraint fk_cod_pedido foreign key (cod_pedido) references pedido(cod_pedido),
constraint fk_cod_produto foreign key (cod_produto) references produto(cod_produto)
);
create table fornecedor (
cod_fornecedor serial primary key,
razao_social varchar,
cnpj varchar,
telefone_fornecedor varchar,
email_fornecedor varchar
);
create table produto_fornecedor(
cod_produto int,
cod_fornecedor int,
preco_custo real,
prazo_entrega int,
constraint pk_produto_fornecedor primary key (cod_produto, cod_fornecedor),
constraint fk_cod_produto foreign key(cod_produto) references produto(cod_produto),
CONSTRAINT fk_cod_fornecedor FOREIGN key (cod_fornecedor) references fornecedor(cod_fornecedor)
);
create table funcionario(
cod_funcionario serial primary key,
nome_funcionario varchar not null,
cpf varchar not null,
cargo varchar,
senha varchar
);
alter table cliente add column telefone_cliente varchar;

create view vw_resumo_pedidos as 
select
p.cod_pedido,
c.nome_cliente,
pd.nome_produto,
pp.qtd_comprada,
p.data_pedido,
p.valor_pedido,
p.status_pedido,
pg.status_pagamento,
pg.forma_pagamento
from pedido p
inner join cliente c on c.cod_cliente = p.cod_cliente
left join pagamento pg on p.cod_pagamento = pg.cod_pagamento
left join pedido_produto pp on pp.cod_pedido = p.cod_pedido
left join produto pd on pd.cod_produto=pp.cod_produto;


CREATE PROCEDURE sp_aprovar_pedido(p_cod_pedido INT)
LANGUAGE plpgsql AS $$
BEGIN
    UPDATE Pedido pd
    SET status_pedido = 'PAGO' 
    WHERE pd.cod_pedido = p_cod_pedido;
	
	UPDATE pagamento pg
	set status_pagamento = 'PROCESSADO'
	FROM pedido pd
	WHERE pd.cod_pagamento = pg.cod_pagamento;
	
    UPDATE Produto p
    SET qtd_estoque = p.qtd_estoque - pp.qtd_comprada
    FROM Pedido_Produto pp
    WHERE p.cod_produto = pp.cod_produto
      AND pp.cod_pedido = p_cod_pedido;
END;
$$;
 * */
 