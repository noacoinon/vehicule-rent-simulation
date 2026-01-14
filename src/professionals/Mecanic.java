package professionals;

import controlcenters.ControlCenter;
import exceptions.NoBrokenVehicleException;
import exceptions.WrongObservableTypeException;
import helpers.Observable;
import helpers.Observer;
import vehicles.Vehicle;
import vehicles.vehiclestates.StolenState;

public class Mecanic implements Professional {

    /** The Vehicle this Mecanic is currently repairing */
    private Vehicle currentVehicle;
    /** The maximum number of rounds the repairing process can take */
    private int maxRounds;
    /** The number of rounds this Mecanic has already spent repairing */
    private int currentRounds;

    /**
     * Constructor of this Mecanic class
     * @param o
     */
    public Mecanic() {
        this.currentVehicle = null;
        this.maxRounds = 3;
        this.currentRounds = 0;
    }

    /**
     * @return this Mecanic's current Vehicle
     */
    public Vehicle getCurrentVehicle() {
        return this.currentVehicle;
    }

    /**
     * Update method called when the ControlCenter notifies this Mecanic
     * @param o the Observable that notifies this Mecanic
     */
    @Override
    public void update(Observable o) {
        if (o != ControlCenter.getInstance()) {
            return;
        }
        if (this.currentVehicle != null) {
            this.executeAction();
            return;
        }
        if (ControlCenter.getInstance().hasBrokenVehicles()) {
            try {
                this.currentVehicle = ControlCenter.getInstance().getOneBrokenVehicle();
            } catch (NoBrokenVehicleException e) {
                System.err.println(e.getMessage());
            } if (this.currentVehicle != null) { // If a vehicle was assigned
                this.currentRounds = 0;
                var station = ControlCenter.getInstance().getStationOfVehicle(this.currentVehicle);
                if (station != null) {
                    System.out.println("  🔧 Mechanic started repairing " + this.currentVehicle.getDescription() + " (station " + station.getId() + ")");
                } else {
                    System.out.println("  🔧 Mechanic started repairing " + this.currentVehicle.getDescription());
                }
            }
        }
    }

    /**
     * Notify the ControlCenter that this Mecanic has finished repairing a vehicle
     * @param o the Observer to notify
     */
    @Override
    public void notify(Observer o) {
        try { ControlCenter.getInstance().update(this); } catch (WrongObservableTypeException e) {}
    }

    /**
     * Execute the action of this Mecanic for one round
     */
    @Override
    public void executeAction() {
        if (this.currentVehicle.getState() instanceof StolenState) {
            System.out.println("  🚨 Mechanic's vehicle stolen during repair: " + this.currentVehicle.getDescription());
            this.currentVehicle = null;
            return;
        }
        this.currentRounds++;
        if (this.currentRounds > this.maxRounds) {
            System.out.println("  ✓ Mechanic finished repairing " + this.currentVehicle.getDescription() + " (" + this.currentRounds + " rounds)");
            this.notify(ControlCenter.getInstance());
            this.currentVehicle = null;
            return;
        }
        int random = (int) Math.floor(Math.random() * 4);
        if(random == 0) {
            System.out.println("  ✓ Mechanic finished repairing " + this.currentVehicle.getDescription() + " (" + this.currentRounds + " rounds)");
            this.notify(ControlCenter.getInstance());
            this.currentVehicle = null;
        }
    }

}
