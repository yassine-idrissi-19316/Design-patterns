package org.example;

import org.example.Builder.CVBuilder;
import org.example.Builder.CvDirector;
import org.example.Builder.CvHtmlBuilder;
import org.example.Builder.CvTextBuilder;

public class Main {
    public static void main(String[] args) {
        CvTextBuilder cvTextBuilder = new CvTextBuilder();
        CvDirector director = new CvDirector(cvTextBuilder);
        director.construct();
        System.out.println(cvTextBuilder.getText());
    }

}