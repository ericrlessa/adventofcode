package com.javatorontochallenge.day7;

public class Instruction {

    public interface Operation{};
    public record Coordinate(Integer latitude, Integer longitude){};
    public record AT(Coordinate location)implements Operation{};
    public record FROM(String sourceLocation, Coordinate coordinate)implements Operation{};
    public record BETWEEN(String fromLocation, String toLocation)implements Operation{};

    private String location;

    private Operation op;

    private String desc;

    public final static String SHOVEL = "SHOVEL";

    private Instruction(){}

    public static Instruction create(String instructionDesc){


        if(!instructionDesc.contains("at")
        && !instructionDesc.contains("from")
        && !instructionDesc.contains("between")){
            throw new IllegalArgumentException("Illegal instruction: " + instructionDesc);
        }

        Instruction inst = new Instruction();

        inst.desc = instructionDesc;

        String[] parts = instructionDesc.split(" ");

        inst.location = parts[0];

        if(instructionDesc.contains("at" )){
            String [] latLong = parts[parts.length - 1].split(",");
            inst.op = new AT(new Coordinate(Integer.valueOf(latLong[0].trim()), Integer.valueOf(latLong[1].trim())));
        }else if(instructionDesc.contains("from")){
            String [] latLong = parts[2].split(",");
            String sourceLocation = parts[parts.length - 1].trim();
            inst.op = new FROM(sourceLocation, new Coordinate(Integer.valueOf(latLong[0].trim()), Integer.valueOf(latLong[1].trim())));
        }else if(instructionDesc.contains("between")){
            String sourceLocation1 = parts[3].trim();
            String sourceLocation2 = parts[parts.length - 1].trim();
            inst.op = new BETWEEN(sourceLocation1, sourceLocation2);
        }

        return inst;
    }

    public Coordinate at(){
        if(!(this.op instanceof AT(Coordinate c))){
            throw new UnsupportedOperationException();
        }

        return c;
    }

    public FROM from(){
        if(!(this.op instanceof FROM)){
            throw new UnsupportedOperationException();
        }

        return (FROM) this.op;
    }

    public Coordinate from(Coordinate coordinate){
        if(!(this.op instanceof FROM)){
            throw new UnsupportedOperationException();
        }

        Integer newLatitude  = this.from().coordinate.latitude + coordinate.latitude;
        Integer newLongitude = this.from().coordinate.longitude + coordinate.longitude;

        return new Coordinate(newLatitude, newLongitude);
    }

    public Coordinate fromInverted(Coordinate coordinate){
        if(!(this.op instanceof FROM)){
            throw new UnsupportedOperationException();
        }

        Integer newLatitude  = this.from().coordinate.latitude * -1 + coordinate.latitude;
        Integer newLongitude = this.from().coordinate.longitude * -1 + coordinate.longitude;

        return new Coordinate(newLatitude, newLongitude);
    }


    public BETWEEN between(){
        if(!(this.op instanceof BETWEEN)){
            throw new UnsupportedOperationException();
        }

        return (BETWEEN)this.op;
    }

    public Coordinate between(Coordinate from, Coordinate to){
        if(!(this.op instanceof BETWEEN)){
            throw new UnsupportedOperationException();
        }

        Integer newLatitude =   (from.latitude + to.latitude) / 2;
        Integer newLongitude =  (from.longitude + to.longitude) / 2;

        return new Coordinate(newLatitude, newLongitude);
    }

    public Coordinate betweenInverted(Coordinate leftSideLocation, Coordinate fromTo){
        if(!(this.op instanceof BETWEEN)){
            throw new UnsupportedOperationException();
        }

        Integer newLatitude =   leftSideLocation.latitude * 2 - fromTo.latitude;
        Integer newLongitude =  leftSideLocation.longitude * 2 - fromTo.longitude;

        return new Coordinate(newLatitude, newLongitude);
    }

    public boolean isAT(){
        return this.op instanceof AT;
    }

    public boolean isFROM(){
        return this.op instanceof FROM;
    }

    public boolean isBETWEEN(){
        return this.op instanceof BETWEEN;
    }

    public boolean isShovel(){
        return this.location.equals(SHOVEL);
    }

    public String location(){
        return this.location;
    }

    public Operation op(){
        return this.op;
    }

    @Override
    public String toString(){
        // return this.location() + " - " + this.op().getClass().getSimpleName();
        return this.desc;
    }
}
