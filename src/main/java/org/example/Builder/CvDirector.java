package org.example.Builder;

public class CvDirector {
    private CVBuilder cvBuilder;
    public CvDirector(CVBuilder cvBuilder) {
        this.cvBuilder = cvBuilder;
    }
    public void construct() {
        cvBuilder.createName("Yassine El Azami El Idrissi");
        cvBuilder.createDegree("Computer Science");
        cvBuilder.createPosition("Engineer");
    }
}
