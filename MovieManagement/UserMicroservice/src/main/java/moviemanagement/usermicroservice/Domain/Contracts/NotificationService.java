package moviemanagement.usermicroservice.Domain.Contracts;

import moviemanagement.usermicroservice.Domain.User;

public interface NotificationService {
    void sendSmsNotification(User user, String message);
}
