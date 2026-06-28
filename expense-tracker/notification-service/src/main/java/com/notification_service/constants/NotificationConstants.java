package com.notification_service.constants;

public class NotificationConstants {
	
    // Kafka Topics
    public static final String SPEND_ALERT_TOPIC   = "spend-alerts";
    public static final String MONTHLY_REPORT_TOPIC = "monthly-report";

    // Consumer Group
    public static final String GROUP_ID = "notification-group";

    // WhatsApp Message Templates
    public static final String ALERT_MESSAGE_TEMPLATE =
        "🚨 *Daily Limit Alert!*\n" +
        "User: %s\n" +
        "Today's Spend: ₹%.2f\n" +
        "Daily Limit: ₹%.2f\n" +
        "Exceeded by: ₹%.2f\n" +
        "Please control your expenses! 💸";

 // Add this template
    public static final String MONTHLY_REPORT_TEMPLATE =
        "📊 *Monthly Expense Report*\n" +
        "━━━━━━━━━━━━━━━━━━\n" +
        "👤 User     : %s\n" +
        "📅 Month    : %s\n" +
        "💸 Total    : ₹%.2f\n" +
        "🔢 Txns     : %d\n" +
        "━━━━━━━━━━━━━━━━━━\n" +
        "🍔 Food         : ₹%.2f\n" +
        "🛒 Shopping     : ₹%.2f\n" +
        "🚗 Travel       : ₹%.2f\n" +
        "🎬 Entertainment: ₹%.2f\n" +
        "🏥 Health       : ₹%.2f\n" +
        "📦 Others       : ₹%.2f\n" +
        "━━━━━━━━━━━━━━━━━━\n" +
        "Stay on budget next month! 💪";
}
