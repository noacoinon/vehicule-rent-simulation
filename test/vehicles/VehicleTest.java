package test.vehicles;

import vehicles.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public abstract class VehicleTest {

    protected Vehicle vehicle;

    public abstract Vehicle createVehicle();

    @BeforeEach
    public void init(){
        this.vehicle = createVehicle();
    }

}