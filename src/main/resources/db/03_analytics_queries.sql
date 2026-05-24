SELECT * FROM transactions;

--#1: Вписка всех расходов с именами получателей [JOIN]. Показать историю списаний со счета №1 (Алмаз), выведя сумму, категорию и ФИО человека, к-рый получил эти деньги.
select t.id, t.amount, t.category, u_rec.name as receiver_name, t.transaction_date from transactions t
    join accounts acc_rec on acc_rec.id = t.receiver_account_id join users u_rec on u_rec.id = acc_rec.user_id where t.sender_account_id = 1;

--№2: Агрерированная аналитика трат по категориям [GROUP BY + HAVING]. Посчитать ск-ко всего денег ушло по каждой категории со счета №1, и вывести только те категории, где суммарные траты превысили 2000 сомов (финтех-аналитика для графиков в прилложении)
select category, sum(amount) as total_spent, count(*) as operations_count from transactions where sender_account_id = 1
                                                                                            group by category having sum(amount) > 2000;

--№3: Текущий балаонс и общая сумма входящих переводах (Аналитическое окно). Вывести список всех транзакций, где счет №1 был получателем, и в отдельной колонке выводить нарастающий итог (сколько денег суммарно пришло на счет к моменту этой операции)
select id, amount, category, transaction_date, sum(amount) over (partition by receiver_account_id order by transaction_date) as running_total from transactions where receiver_account_id = 1;