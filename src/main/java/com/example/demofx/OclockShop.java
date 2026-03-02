package com.example.demofx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.*;

public class OclockShop extends Application
{
    OclockChoise oc = new OclockChoise("Popo", 5.51);
    private List<OclockChoise> oclocks = new ArrayList<>();
    public OclockShop()
    {
        oclocks.add(oc);
        oclocks.add(new OclockChoise("Zippa", 5.59));
        oclocks.add(new OclockChoise("Kingo", 4.99));
        oclocks.add(new OclockChoise("Dolma", 9.99));
        oclocks.add(new OclockChoise("Uggo", 11.09));
    }
    int x = 500;
    int y = 300;
    @Override
    public void start (Stage primaryStage)
    {
        Label lC = new Label();
        lC.setText("Добро пожаловать в Clock Shop!");

        Button checkAss = new Button();
        checkAss.setText("Посмотреть ассортимент");
        checkAss.setOnAction(e -> ShowAss());

        Button exit = new Button("Покинуть магазин");
        exit.setOnAction(e -> primaryStage.close());

        GridPane grid = new GridPane();
        grid.setVgap(30);
        grid.setHgap(30);
        grid.setAlignment(Pos.CENTER);

        grid.add(lC, 0, 0);
        grid.add(checkAss, 0,1);
        grid.add(exit, 1,1);


        Scene scene = new Scene(grid, x, y);
        primaryStage.setScene(scene);
        primaryStage.setTitle("My First Task");
        primaryStage.show();
    }
    private void ShowAss() {
        Stage ass = new Stage();
        ass.setTitle("Наш ассортимент: ");


        ListView<String> listView = new ListView<>();
        Map<String, OclockChoise> clockMap = new HashMap<>();
        oclocks.sort(Comparator.comparing(OclockChoise::getName));
        for(OclockChoise clock : oclocks)
        {
            String displayText = clock.getName() + " - " + clock.getPrice() + "$";
            listView.getItems().add(displayText);
            clockMap.put(displayText, clock);
        }

        Label info = new Label();

        Button customize = new Button("Изменить время");
        customize.setOnAction(e -> {
            String selectText = listView.getSelectionModel().getSelectedItem();
            if (selectText != null)
            {
                OclockChoise selectedClock = clockMap.get(selectText);
                updateOclock(selectedClock);
            }
            else
            {
                info.setText("Модель не выбрана! \nВыберите модель из списка.");
            }
        });

        Button checkBut = new Button("Посмотреть самые ходовые часы: ");
        checkBut.setOnAction(e -> oc.OftenOclock(oclocks, info));

        Button checkMaxValue = new Button("Посмотреть самые дорогие часы");
        checkMaxValue.setOnAction(e -> oc.findMax(oclocks, info));

        Button closeButton = new Button("Покинуть ассортимент");
        closeButton.setOnAction(e -> ass.close());

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(checkMaxValue, checkBut, customize, closeButton);
        buttonBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(15);
        root.getChildren().addAll(listView, buttonBox, info);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 800, 800);
        ass.setScene(scene);
        ass.show();
    }

    private void updateOclock(OclockChoise item)
    {
        Stage upd = new Stage();
        upd.setTitle("Изменение времени на часах");

        TextField hours = new TextField(String.format("%02d", item.getHours()));
        TextField minutes = new TextField(String.format("%02d", item.getMinutes()));

        Label infoOc = new Label();
        Label status = new Label();
        Label h = new Label("Часы");
        Label m = new Label("Минуты");

        infoOc.setText("Модель: " + item.getName());

        Button setHour = new Button("Сохранить часы");
        Button setMinutes = new Button("Сохранить минуты");

        setHour.setOnAction(e -> {
            int hour = Integer.parseInt(hours.getText());
            if(hour >= 0 && hour <= 23)
            {
                item.setHours(hour);
                status.setText("Часы успешно настроены");
            }
            else
            {
                status.setText("Введены некорректные значения!");
            }
        });
        setMinutes.setOnAction(e->{
            int minut = Integer.parseInt(minutes.getText());
            if(minut >= 0 && minut <= 59)
            {
                item.setMinutes(minut);
                status.setText("Минуты успешно настроены");
            }
            else
            {
                status.setText("Введены некорректные значения!");
            }
        });

        Button close = new Button("Закрыть настройки");
        close.setOnAction(e -> upd.close());

        GridPane grid = new GridPane();
        grid.setVgap(20);
        grid.setHgap(20);

        grid.add (infoOc, 0, 0);
        grid.add (status, 1, 0);
        grid.add (h, 0, 1);
        grid.add (m, 1, 1);
        grid.add (hours, 0, 2);
        grid.add (minutes, 1, 2);
        grid.add (setHour, 0, 3);
        grid.add (setMinutes, 1, 3);
        grid.add (close, 2, 3);

        Scene scene = new Scene(grid, 500, 300);
        upd.setScene(scene);
        upd.show();
    }



    public static void main(String[] args)
    {
        launch(args);
    }

}
