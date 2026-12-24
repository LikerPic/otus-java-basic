package ru.otus.java.basic.homeworks.hw13;

public class Human {
    private String name;
    private TransportType currentTransport;
    private int staminaCur;       // остаток сил (у.е.)

    public Human(String name, int staminaCur){
        this.name = name;
        this.currentTransport = TransportType.FOOT;
        this.staminaCur = staminaCur;
    }

    /**
     * Метод путешествия человека по дороге типа roadType на расстояние distance на машине car
     * @param roadType
     * @param distance
     * @param car
     * @return признак успеха
     */
    public boolean travel(RoadType roadType, int distance, Car car){
        boolean suc;
        String comment;

        suc = false;
        comment = "";
        do{
            // Садимся в машину
            if(!getOnTransport(car)) {comment="Путешествие не удалось"; break;}
            // Проверим, хватает ли запаса хода машины
            // Проверим, хватает ли сил у оператора

            // Едем

            // Выходим из машины
            getOutTransport();


        }while(false);

        //TODO логирование события

        return suc;
    }

    /**
     * Сесть на траспорт
     * @param vehicle траспорт
     * @return успешность операции
     */
    public boolean getOnTransport(Transport vehicle){
        String comment;

        if( this.currentTransport != TransportType.FOOT ){
            if( this.currentTransport != vehicle.getTranType() ) {
                comment = "Нельзя пересесть на " + vehicle.getTranType().getTitle() + " из-за "+this.currentTransport.getTitle();
                //TODO логирование
                return false;
            }
        }

        this.currentTransport = vehicle.getTranType();
        //TODO логирование

        return true;
    }

    /**
     * Слезть с транспорта
     */
    public void getOutTransport(){
        this.currentTransport = TransportType.FOOT;
        //TODO логирование
    }

}
