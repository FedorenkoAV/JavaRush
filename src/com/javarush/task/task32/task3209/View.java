package com.javarush.task.task32.task3209;

import com.javarush.task.task32.task3209.listeners.FrameListener;
import com.javarush.task.task32.task3209.listeners.TabbedPaneChangeListener;
import com.javarush.task.task32.task3209.listeners.UndoListener;

import javax.swing.*;
import javax.swing.undo.UndoManager;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class View extends JFrame implements ActionListener {

    private Controller controller;
    private JTabbedPane tabbedPane = new JTabbedPane();//панель с двумя вкладками
    private JTextPane htmlTextPane = new JTextPane();//компонент для визуального редактирования html. Размещен на первой вкладке
    private JEditorPane plainTextPane = new JEditorPane();//компонент для редактирования html в виде текста, отображает код html (теги и их содержимое)
    private UndoManager undoManager = new UndoManager();
    private UndoListener undoListener = new UndoListener(undoManager);

    public View() {
        try {
//            UIManager.LookAndFeelInfo[] installedLookAndFeels = UIManager.getInstalledLookAndFeels();
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsClassicLookAndFeel");
        } catch (Exception ex) {
            ExceptionHandler.log(ex);
        }
    }

    public void init() {
        initGui();
        FrameListener frameListener = new FrameListener(this);
        addWindowListener(frameListener);
        setVisible(true);
    }

    //отвечает за инициализацию меню
    public void initMenuBar() {
        JMenuBar jMenuBar = new JMenuBar();
        MenuHelper.initFileMenu(this, jMenuBar);
        MenuHelper.initEditMenu(this, jMenuBar);
        MenuHelper.initStyleMenu(this, jMenuBar);
        MenuHelper.initAlignMenu(this, jMenuBar);
        MenuHelper.initColorMenu(this, jMenuBar);
        MenuHelper.initFontMenu(this, jMenuBar);
        MenuHelper.initHelpMenu(this, jMenuBar);
        getContentPane().add(jMenuBar, BorderLayout.NORTH);
    }

    //отвечает за инициализацию панелей редактора
    public void initEditor() {
        htmlTextPane.setContentType("text/html");
        tabbedPane.addTab("HTML", new JScrollPane(htmlTextPane));
        tabbedPane.addTab("Текст", new JScrollPane(plainTextPane));
        tabbedPane.setPreferredSize(new Dimension(500, 500));
        tabbedPane.addChangeListener(new TabbedPaneChangeListener(this));
        //The default content pane is a simple intermediate container that inherits from JComponent, and that uses a BorderLayout as its layout manager.
        getContentPane().add(tabbedPane, BorderLayout.CENTER);
    }

    //отвечает за инициализацию графического интерфейса
    public void initGui() {
        initMenuBar();
        initEditor();
        pack();
    }

    public void exit() {
        controller.exit();
    }

    public Controller getController() {
        return controller;
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    //вызывается при выборе пунктов меню, у которых наше представление указано в виде слушателя событий
    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String actionCommand = actionEvent.getActionCommand();
        try {
            if (actionCommand == null) {
                throw new NullPointerException("Unexpected value: " + actionCommand);
            }
            switch (actionCommand) {
                case "Новый":
                    controller.createNewDocument();
                    break;
                case "Открыть":
                    controller.openDocument();
                    break;
                case "Сохранить":
                    controller.saveDocument();
                    break;
                case "Сохранить как...":
                    controller.saveDocumentAs();
                    break;
                case "Выход":
                    exit();
                    break;
                case "О программе":
                    showAbout();
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + actionCommand);
            }
        } catch (Exception e) {
            ExceptionHandler.log(e);
        }
    }

    //вызывается, когда произошла смена выбранной вкладки
    public void selectedTabChanged() {
        int selectedIndex = tabbedPane.getSelectedIndex();
        try {
            switch (selectedIndex) {
                case 0://html вкладка
                    controller.setPlainText(plainTextPane.getText());
                    break;
                case 1://вкладка с html текстом
                    plainTextPane.setText(controller.getPlainText());
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + selectedIndex);
            }
        } catch (Exception e) {
            ExceptionHandler.log(e);
        }
        resetUndo();

    }

    public boolean canUndo() {
        return undoManager.canUndo();
    }

    public boolean canRedo() {
        return undoManager.canRedo();
    }

    //отменяет последнее действие
    public void undo() {
        try {
            undoManager.undo();
        } catch (Exception ex) {
            ExceptionHandler.log(ex);
        }
    }

    //возвращает ранее отмененное действие
    public void redo() {
        try {
            undoManager.redo();
        } catch (Exception ex) {
            ExceptionHandler.log(ex);
        }
    }

    public UndoListener getUndoListener() {
        return undoListener;
    }

    //сбрасывает все правки в менеджере undoManager
    public void resetUndo() {
        undoManager.discardAllEdits();
    }

    public boolean isHtmlTabSelected() {
        return (tabbedPane.getSelectedIndex() == 0);
    }

    public void selectHtmlTab() {
        tabbedPane.setSelectedIndex(0);
        resetUndo();
    }

    //получает документ у контроллера и устанавливает его в панель редактирования htmlTextPane
    public void update() {
        htmlTextPane.setDocument(controller.getDocument());
    }

    //показывает диалоговое окно с информацией о программе
    public void showAbout() {
        JOptionPane.showMessageDialog(this, "Ку-ку!", "О программе", JOptionPane.INFORMATION_MESSAGE);
    }
}






























