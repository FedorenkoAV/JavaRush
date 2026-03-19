package com.javarush.task.task18.task1815;

import java.util.List;

/*
Таблица

Wrapper (Decorator)
Если мы хотим «обернуть» вызовы методов какого-то объекта своим кодом, то нам нужно:
2) Создать свой класс-обертку и унаследоваться от того же класса/интерфейса что и оборачиваемый объект.
2) Передать оборачиваемый объект в конструктор нашего класса.
3) Переопределить все методы в нашем новом классе, и вызвать в них методы оборачиваемого объекта.
4) Внести свои изменения «по вкусу»: менять результаты вызовов, параметры или делать что-то еще.

*/

public class Solution {
    public class TableInterfaceWrapper implements TableInterface{

        private TableInterface component;

        public TableInterfaceWrapper(TableInterface component) {
            this.component = component;
        }

        @Override
        public void setModel(List rows) {
            System.out.println(rows.size());
            component.setModel(rows);
        }

        @Override
        public String getHeaderText() {
            return component.getHeaderText().toUpperCase();
        }

        @Override
        public void setHeaderText(String newHeaderText) {
            component.setHeaderText(newHeaderText);
        }
    }

    public interface TableInterface {
        void setModel(List rows);

        String getHeaderText();

        void setHeaderText(String newHeaderText);
    }

    public static void main(String[] args) {
    }
}