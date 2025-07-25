package com.project;

import com.project.config.FirebaseIntialization;
import com.project.view.AdminpanelView;
import com.project.view.SplashScreen;
import com.project.view.StoneView;

import javafx.application.Application;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("Hello world!");
        FirebaseIntialization firebaseIntialization = new FirebaseIntialization();
        firebaseIntialization.initialize();
        Application.launch(SplashScreen.class,args);

    }
}