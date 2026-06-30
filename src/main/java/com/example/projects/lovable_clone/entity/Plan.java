package com.example.projects.lovable_clone.entity;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults( level = AccessLevel.PRIVATE)
public class Plan {

    String name;

    String stripePriceId;

    Integer maxProjects, maxTokensPerDay, maxpreviews;

    Boolean unlimitedAi;

    Boolean active;

}
