create table users(
                      id bigint generated always as identity primary key, --GENERATED ALWAYS AS IDENTITY означает что PostgreSQL сам автоматически будет давать id при каждом INSERT
                      name varchar(100) not null,
                      inn varchar(14) unique not null,
                      email varchar(100) unique not null,
                      created_at timestamp default current_timestamp,
                      is_active boolean default TRUE
);

create table accounts(
                         id bigint generated always as identity primary key,
                         user_id bigint not null,
                         account_number varchar(16) unique not null, --16-digit bank-checking account
                         balance numeric(18, 2) default 00.0, --18 — общее количество значащих цифр (до + после запятой)/
    --2 — из них сколько идут после запятой
                         currency varchar(5) default 'KGS', --валюта
                         created_at timestamp default current_timestamp,
                         status varchar default 'ACTIVE', -- 'closed', 'active', 'blocked'
    --constraint fk_account_user foreign key (user_id) references users(id) on delete cascade
    --on delete cascade - означает, если главная таблица удалится, то зависимая тоже удалится, но в реальных банках пользователей не удаляют физически, а просто помечают как неактивными
    --ON DELETE SET NULL -> user_id в счетах станет NULL, но такое тоже не вариант, так как сумма денеге в бухгалтерии может потеряться
                         constraint fk_account_user foreign key (user_id) references users(id) on delete restrict --ON DELETE RESTRICT ->Ошибка — нельзя удалить, пока есть счета
);

create table transactions(
                             id bigint generated always as identity primary key,
                             sender_account_id bigint not null, --who sent the money
                             receiver_account_id bigint not null, -- who got the money
                             amount numeric(18, 2) not null,
                             category varchar(50) not null, --'PROP_REVENUE', 'GROCERIES', 'CAFE', 'UTILITIES'
                             description text,
                             transaction_date timestamp default current_timestamp,
                             constraint fk_sender foreign key (sender_account_id) references accounts(id),
                             constraint fk_receiver foreign key (receiver_account_id) references accounts(id)
);