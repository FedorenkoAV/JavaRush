package com.javarush.task.task20.task2009;
/*
I) поля по отношению к сериализации делятся на две категории
     (при указании у класса implements Serializable):
     1) static и transient (которые по-умолчанию игнорируются)
     2) все остальные  (которые по-умолчанию записываются)

 II) чтобы сериализировались поля 1ой категории нужно их "вручную"
     записать/считать в методах класса writeObject/readObject(имеющих определенную
     жесткую сигнатуру) посредствам вызова методов объекта stream.

III) если в классе присутствуют методы writeObject/readObject, то поля
     из 2ой категории перестают "сами" сериализовываться.

IV) что бы восстановить свойство присущее 2ой категории
     (самостоятельно сериализовываться), можно вызвать методы
     defaultWriteObject/defaultReadObject объекта stream в методах writeObject/readObject.

V*) при деСериализации не вызывается конструктор деСериализауемого объекта

VI*) Существуют и альтернативные пути сериализации(Externalizable, JSON, XML, ...)
 */
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/*
Как сериализовать static?
*/

public class Solution {
    public static class ClassWithStatic implements Serializable{
        public static String staticString = "This is a static test string";
        public int i;
        public int j;

        private void writeObject(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(staticString);
        }
        private void readObject(ObjectInputStream stream)
                throws IOException, ClassNotFoundException {
            stream.defaultReadObject();
            staticString = (String) stream.readObject();
        }
    }

    public static void main(String[] args) {

    }
}






























