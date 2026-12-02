package org.example.discord2.dto;
import java.time.Instant;

import java.util.List;

public record MessageFeedItemDto(
        Long id,
        String text,
        Long channelId,
        String channelName,
        Long senderId,
        String senderDisplayName,
        String senderTagName,
        String senderAvatarUrl,
        List<AttachmentItem> attachments,
        Instant createdAt
) {
    public record AttachmentItem(
            Long id,
            String dataTypeName,
            String fileUrl,
            String fileName,
            Long fileSize
    ) {}
}
