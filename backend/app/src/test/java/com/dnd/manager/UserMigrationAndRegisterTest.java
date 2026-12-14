package com.dnd.manager;

import com.dnd.manager.Dto.UserRegisterRequest;
import com.dnd.manager.model.User;
import com.dnd.manager.repository.UserRepository;
import com.dnd.manager.service.RegisterService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional // автоматично видалить тестового користувача після завершення тесту
class UserMigrationAndRegisterTest {

    @Autowired
    private RegisterService registerService;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveUserIntoMigratedTable() {
        // Підставте поля відповідно до вашого UserRegisterRequest
        UserRegisterRequest request = new UserRegisterRequest();
        request.setUsername("test_hero");
        request.setName("Aragorn");
        request.setEmail("aragorn@middleearth.com");
        request.setPassword("StrongPass123!");

        registerService.create(request);

        User savedUser = userRepository.findAll().stream()
                .filter(u -> "test_hero".equals(u.getUsername()))
                .findFirst()
                .orElse(null);

        assertNotNull(savedUser, "Користувач має зберегтися в таблицю User");
        assertNotNull(savedUser.getId(), "PostgreSQL має згенерувати ID");
        assertEquals("aragorn@middleearth.com", savedUser.getEmail());
        assertNotEquals("StrongPass123!", savedUser.getPassword(), "Пароль має бути захешований");
    }
}