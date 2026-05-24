package com.bank.bankledgerservice.repository;

import com.bank.bankledgerservice.dto.request.TransferRequest;
import com.bank.bankledgerservice.dto.response.CategoryAnalyticsResponse;
import com.bank.bankledgerservice.dto.response.ExpenseWithReceiverResponse;
import com.bank.bankledgerservice.dto.response.IncomingTransactionResponse;
import com.bank.bankledgerservice.exception.AccountNotFoundException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class JdbcTransactionRepository implements TransactionRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcTransactionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<ExpenseWithReceiverResponse> getExpensesWithReceiverNames(Long senderAccountId) {
        String sql = """
                select t.id, t.amount, t.category, u_rec.name as receiver_name, t.transaction_date from transactions t
                join accounts acc_rec on acc_rec.id = t.receiver_account_id join users u_rec on acc_rec.user_id = u_rec.id where t.sender_account_id = ?
                """;
        List<ExpenseWithReceiverResponse> result = jdbcTemplate.query(sql, (rs, rowNum) -> new ExpenseWithReceiverResponse(
                rs.getLong("id"), rs.getBigDecimal("amount"), rs.getString("category"),
                rs.getString("receiver_name"), rs.getTimestamp("transaction_date").toLocalDateTime()), senderAccountId);
        if(result.isEmpty()) throw new AccountNotFoundException("Account not found");
        return result;
    }

    @Override
    public List<CategoryAnalyticsResponse> getCategoryAnalytics(Long senderAccountId) {
        String sql = """
                select category, sum(amount) as total_spent, count(*) as operations_count from transactions where sender_account_id = ? group by category having sum(amount) > 2000
                """;
        List<CategoryAnalyticsResponse> result =  jdbcTemplate.query(sql, (rs, rowNum) -> new CategoryAnalyticsResponse(
                rs.getString("category"), rs.getBigDecimal("total_spent"), rs.getLong("operations_count")), senderAccountId);
        if (result.isEmpty()) { throw new AccountNotFoundException("Account not found"); }
        return result;
    }

    @Override
    public List<IncomingTransactionResponse> getIncomingWithRunningTotal(Long receiverAccountId) {
        String sql = """
                select id, amount, category, transaction_date, sum(amount) over (partition by receiver_account_id order by transaction_date) as running_total 
                from transactions where receiver_account_id = ?
                """;
        List<IncomingTransactionResponse> result =  jdbcTemplate.query(sql, (rs, rowNum) -> new IncomingTransactionResponse(
                rs.getLong("id"), rs.getBigDecimal("amount"), rs.getString("category"),
                rs.getTimestamp("transaction_date").toLocalDateTime(),
                rs.getBigDecimal("running_total")), receiverAccountId);
        if(result.isEmpty()) throw new AccountNotFoundException("Account not found");
        return result;
    }

    @Override
    public void transfer(TransferRequest transferRequest) {
        String sql = """
                INSERT INTO transactions (sender_account_id, receiver_account_id, amount, category, description, transaction_date) VALUES (?, ?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(sql, transferRequest.senderAccountId(), transferRequest.receiverAccountId(), transferRequest.amount(), transferRequest.category(), transferRequest.description(), LocalDateTime.now());
    }
}
