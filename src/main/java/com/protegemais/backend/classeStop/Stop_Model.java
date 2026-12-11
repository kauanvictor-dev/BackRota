package com.protegemais.backend.classeStop;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "stop")
public class Stop_Model {
  
   @Id

   @Column
    private String stop_id;

    @Column
    private String stop_name;

    @Column
    private Double stop_lat;

    @Column
    private Double stop_lon;

    @Column
    private String stop_url;

    @Column
    private Integer location_type;

    @Column
    private String parent_station;

    public Stop_Model() {}

    public Stop_Model(String stop_name, Double stop_lat, Double stop_lon, String stop_url, Integer location_type, String parent_station) {
        this.stop_name = stop_name;
        this.stop_lat = stop_lat;
        this.stop_lon = stop_lon;
        this.stop_url = stop_url;
        this.location_type = location_type;
        this.parent_station = parent_station;
    }

    
public String getStop_id() {
    return stop_id;
}

public void setStop_id(String stop_id) {
    this.stop_id = stop_id;
}

public String getStop_name() {
    return stop_name;
}

public void setStop_name(String stop_name) {
    this.stop_name = stop_name;
}

public Double getStop_lat() {
    return stop_lat;
}

public void setStop_lat(Double stop_lat) {
    this.stop_lat = stop_lat;
}

public Double getStop_lon() {
    return stop_lon;
}

public void setStop_lon(Double stop_lon) {
    this.stop_lon = stop_lon;
}

public String getStop_url() {
    return stop_url;
}

public void setStop_url(String stop_url) {
    this.stop_url = stop_url;
}

public Integer getLocation_type() {
    return location_type;
}

public void setLocation_type(Integer location_type) {
    this.location_type = location_type;
}

public String getParent_station() {
    return parent_station;
}

public void setParent_station(String parent_station) {
    this.parent_station = parent_station;
}


}
