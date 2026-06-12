package com.example.passify.extensions.scheduling;

import com.example.passify.visa_application.service.VisaApplicationService;
import com.example.passify.travel_alert.service.TravelAlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledTasks {

    @Autowired
    private VisaApplicationService visaApplicationService;

    @Autowired
    private TravelAlertService travelAlertService;

    @Scheduled(cron = "0 0 0 * * *")
    public void expireOldApplications() {
        visaApplicationService.expireOldApplications();
    }

    @Scheduled(cron = "0 0 0 * * *")
    public void deactivateExpiredAlerts() {
        travelAlertService.deactivateExpiredAlerts();
    }
}
