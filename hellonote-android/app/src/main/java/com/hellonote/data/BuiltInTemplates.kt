package com.hellonote.data

object BuiltInTemplates {
    val all = listOf(
        TemplateEntity(
            id = "meeting",
            name = "Meeting",
            bulletCount = 5,
            focusHint = "action items, decisions, key facts, attendees, next steps",
            accentColor = 0xFF6C63FF,
            iconName = "Groups",
            isBuiltIn = true,
            createdAt = 0L
        ),
        TemplateEntity(
            id = "code_review",
            name = "Code Review",
            bulletCount = 5,
            focusHint = "changes made, issues found, APIs affected, concerns, required fixes",
            accentColor = 0xFF00D4AA,
            iconName = "Code",
            isBuiltIn = true,
            createdAt = 1L
        ),
        TemplateEntity(
            id = "email",
            name = "Email",
            bulletCount = 4,
            focusHint = "main request, deadline, sender intent, key information",
            accentColor = 0xFF6C63FF,
            iconName = "Email",
            isBuiltIn = true,
            createdAt = 2L
        )
    )
}
