package com.novapay.banking.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.novapay.banking.dto.TransferRequest;
import com.novapay.banking.NovaPayApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = NovaPayApplication.class)
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class BankingIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void healthEndpointShouldReturnUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void versionEndpointShouldReturnApplicationVersion() throws Exception {
        mockMvc.perform(get("/api/v1/version"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.application").value("NovaPay Banking API"))
                .andExpect(jsonPath("$.version").value("1.0.2"));
    }

    @Test
    void balanceEndpointShouldReturnAccountBalance() throws Exception {
        mockMvc.perform(get("/api/v1/accounts/1001/balance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountId").value("1001"))
                .andExpect(jsonPath("$.currency").value("INR"))
                .andExpect(jsonPath("$.balance").value(10000.00));
    }

    @Test
    void transferEndpointShouldCompleteTransferAndUpdateBalances() throws Exception {
        Map<String, Object> request = Map.of(
                "fromAccountId", "1001",
                "toAccountId", "1002",
                "amount", new BigDecimal("1000.00")
        );

        mockMvc.perform(post("/api/v1/transfers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.transactionId").isNotEmpty())
                .andExpect(jsonPath("$.status").value("SUCCESS"));

        mockMvc.perform(get("/api/v1/accounts/1001/balance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(9000.00));

        mockMvc.perform(get("/api/v1/accounts/1002/balance"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance").value(6000.00));
    }

    @Test
    void invalidTransferShouldReturnBadRequest() throws Exception {
        Map<String, Object> request = Map.of(
                "fromAccountId", "1001",
                "toAccountId", "1002",
                "amount", new BigDecimal("0.00")
        );

        mockMvc.perform(post("/api/v1/transfers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownAccountShouldReturnNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/accounts/9999/balance"))
                .andExpect(status().isNotFound());
    }
}
