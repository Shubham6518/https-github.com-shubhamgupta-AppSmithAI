package com.example.projects.lovable_clone.entity;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults( level = AccessLevel.PRIVATE)
public class Subscription {

    Long Id;
    User user;
    Plan plan;

    Subscription status;

    String stripeCustomerId, stripeSubscription;

    Instant currentPeriodStart, currentPeriodEnd, cancelPeriodEnd;
    Boolean cancelAtPeriodEnd = false;

    Instant createdAt, updatedAt;
}
