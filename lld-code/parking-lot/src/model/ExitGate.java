package model;

import enums.GateType;
import enums.PaymentMode;
import service.ParkingLot;

import java.time.LocalDateTime;

public class ExitGate extends Gate {
    public ExitGate(String id) {
        super(id);
    }


    @Override
    protected GateType getType() {
        return GateType.EXIT;
    }

    public void unParkVehicle(String ticketId, LocalDateTime exitTime, PaymentMode paymentMode) {
        ParkingLot.getInstance().unParkVehicle(ticketId, exitTime, paymentMode);
    }
}
