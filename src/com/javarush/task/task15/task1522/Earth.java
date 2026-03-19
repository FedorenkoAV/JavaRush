package com.javarush.task.task15.task1522;

// https://javarush.ru/groups/posts/589-patternih-i-singleton--dlja-vsekh-kto-vpervihe-s-nimi-stolknulsja

public class Earth implements Planet{

    //#2. – приватное статическое поле, хранящее ссылку на единственный объект класса
    private static Earth instance;

    //#2. – Приватныйконструктор класса (конструктор по-умолчанию) доступ к нему закрыт за
    // пределами класса, чтобы он не мог создавать новые объекты
    private Earth() {
    }

    //#3. – статический создающий метод, который используется для получения одиночки
    public static Earth getInstance(){
        if(instance == null){		//если объект еще не создан
            instance = new Earth();	//создать новый объект
        }
        return instance;		// вернуть ранее созданный объект
    }
}