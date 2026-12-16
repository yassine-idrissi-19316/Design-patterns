package org.example.Builder;

public class CvHtmlBuilder implements CVBuilder {
    private final StringBuilder html = new StringBuilder();
    @Override
    public void createName(String name) {
        html.append("<h1>").append(name).append("</h1>");
        html.append("\n");
    }

    @Override
    public void createPosition(String position) {
        html.append("<h2>").append(position).append("</h2>");
        html.append("\n");
    }

    @Override
    public void createDegree(String degree) {
        html.append("<h3>").append(degree).append("</h3>");
        html.append("\n");
    }

    public String getCv() {
        return html.toString();
    }
}
