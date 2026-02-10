class kendaraan {
    private String name;
    private String type;
    private int duration;

    kendaraan (String name ,String type,int duration){
        this.name=name ;
        this.type=type;
        this.duration=duration;
    }

    public String getname (){
        return name;
    }
    public String gettype (){
        return type;
    }
    public int getduration (){
        return duration;
    }

    public int calculate (){
        int cost =0;
        if (type.equals("sedan")||type.equals("Sedan")){
            cost =70000*duration;
        }
        else if (type.equals("suv")||type.equals("Suv")){
            cost =100000*duration;
        }
        else if (type.equals("motor")||type.equals("Motor")){
            cost =30000*duration;
        }

        return cost ;
        
    }
}