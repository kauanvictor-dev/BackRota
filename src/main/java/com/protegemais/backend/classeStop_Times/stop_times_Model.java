package com.protegemais.backend.classeStop_Times;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "stop_times")
@Getter
@Setter

public class stop_times_Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String trip_id;

    @Column
    private String arrival_time;

    @Column
    private String departure_time;

    @Column
    private String stop_id;

    @Column
    private String stop_sequence;

    @Column
    private String pickup_type;

    @Column
    private String drop_off_type;

    public stop_times_Model() {}

    public stop_times_Model(String trip_id, String arrival_time, String departure_time,
        String stop_id, String stop_sequence, String pickup_type,String drop_off_type) {

        this.trip_id = trip_id;
        this.arrival_time = arrival_time;
        this.departure_time = departure_time;
        this.stop_id = stop_id;
        this.stop_sequence = stop_sequence;
        this.pickup_type = pickup_type;
        this.drop_off_type = drop_off_type;
    }

}