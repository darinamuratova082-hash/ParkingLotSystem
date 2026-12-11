package model;

import java.time.LocalDateTime;

public interface Billable {

    double calculateFee(LocalDateTime exitTime);

}
