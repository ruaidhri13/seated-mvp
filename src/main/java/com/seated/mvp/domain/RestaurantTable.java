package com.seated.mvp.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantTable {

    @Id
    private Integer id; // The table number

    private Integer capacity; // Max seats

    @Enumerated
    private TableState state;

    private Integer partySize; // How many people are actually sitting there

    private Instant stateSince; // Timestamp of the last change (for timers)
}