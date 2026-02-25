package com.autobilltracker.services.serviceImpl;
import com.autobilltracker.exceptions.custom.BadRequestException;
import com.autobilltracker.repository.NotificationRepository;
import com.autobilltracker.util.AutoBillTrackerUtil;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.autobilltracker.services.NotificationService;
import com.autobilltracker.entities.Notification;

import java.time.LocalDate;
import java.util.List;
import java.time.LocalDateTime;


@Lazy
@Service
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final AutoBillTrackerUtil autoBillTrackerUtil;

    public NotificationServiceImpl(@Lazy NotificationRepository notificationRepository,
                                   @Lazy AutoBillTrackerUtil autoBillTrackerUtil) {
        this.notificationRepository = notificationRepository;
        this.autoBillTrackerUtil = autoBillTrackerUtil;
    }


    /***********************************************************************************************************************/
    @Override
    public Notification createNotification(Long userId, Long subscriptionId, Long nextBillingDateEpoch, String template, String subscriptionName, String timeZone) {
        if (userId == null || subscriptionId == null || nextBillingDateEpoch == null) {
            throw new BadRequestException("Invalid notification input");
        }
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setSubscriptionId(subscriptionId);
        notification.setNotificationDate(nextBillingDateEpoch);
        notification.setMessage(resolveMessage(template,subscriptionName,autoBillTrackerUtil.convertEpoochToDate(nextBillingDateEpoch,timeZone)));
        notification.setSent(false);
        return notificationRepository.save(notification);
    }

    private String resolveMessage(String template, String subscriptionName, LocalDate billingDate) {
        return template
                .replace("{SUBSCRIPTION_NAME}", subscriptionName)
                .replace("{BILLING_DATE}", billingDate.toString());
    }

    /***********************************************************************************************************************/
    @Override
    public List<Notification> getUserNotifications(Long userId) {
        // Implementation here
        return null;
    }
    /***********************************************************************************************************************/
    @Override
    public List<Notification> getPendingNotifications(Long userId) {
        // Implementation here
        return null;
    }
    /***********************************************************************************************************************/
    @Override
    public Notification markAsSent(Long id) {
        // Implementation here
        return null;
    }
    /***********************************************************************************************************************/
    @Override
    public void deleteOldNotifications(LocalDateTime beforeDate) {
        // Implementation here
    }

}
