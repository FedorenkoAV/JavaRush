package com.javarush.task.task15.task1522;

// https://javarush.ru/groups/posts/589-patternih-i-singleton--dlja-vsekh-kto-vpervihe-s-nimi-stolknulsja

public class Sun implements Planet{

    //#2. – приватное статическое поле, хранящее ссылку на единственный объект класса
    private static Sun instance;

    //#2. – Приватныйконструктор класса (конструктор по-умолчанию) доступ к нему закрыт за
    // пределами класса, чтобы он не мог создавать новые объекты
    private Sun() {
    }

    //#3. – статический создающий метод, который используется для получения одиночки
    public static Sun getInstance(){
        if(instance == null){		//если объект еще не создан
            instance = new Sun();	//создать новый объект
        }
        return instance;		// вернуть ранее созданный объект
    }
}
