package org.example.Builder;

public class CvTextBuilder implements CVBuilder {
    StringBuilder text = new StringBuilder();

    @Override
    public void createName(String name) {
        text.append("name : ").append(name);
        text.append("\n");
    }

    @Override
    public void createPosition(String position) {
        text.append("position : ").append(position);
        text.append("\n");
    }

    @Override
    public void createDegree(String degree) {
        text.append("degree : ").append(degree);
        text.append("\n");
    }

    public String getText() {
        return text.toString();
    }
}
