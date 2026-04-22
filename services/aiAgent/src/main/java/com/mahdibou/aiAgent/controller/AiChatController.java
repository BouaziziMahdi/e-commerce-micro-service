package com.mahdibou.aiAgent.controller;

import com.mahdibou.aiAgent.dto.ChatRequest;
import com.mahdibou.aiAgent.security.CurrentUser;
import com.mahdibou.aiAgent.security.CurrentUserService;
import com.mahdibou.aiAgent.service.AiChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.mahdibou.aiAgent.dto.ChatResponse;
@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiChatController {

    private final AiChatService aiChatService;
    private final CurrentUserService currentUserService;


    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request,
                             Authentication authentication) {
        CurrentUser currentUser = currentUserService.fromAuthentication(authentication);
        return aiChatService.chat(request.message(), currentUser);
    }
}