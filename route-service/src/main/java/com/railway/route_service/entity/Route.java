package com.railway.route_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "routes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long routeId;

    @Column(nullable = false)
    private String routeName;

    @Column(nullable = false)
    private Long sourceStationId;

    @Column(nullable = false)
    private Long destinationStationId;

    @Column(nullable = false)
    private Double totalDistance;
}