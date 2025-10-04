module org.openjfx {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires java.sql;
    requires java.datatransfer;
    requires com.google.gson;
    requires poi.ooxml;
    requires poi;
    requires xmlbeans;
    requires json.simple;
    requires java.desktop;
    requires controlsfx;

    opens com.fhac.estation.openjfx to javafx.fxml;
    exports com.fhac.estation.openjfx;
    exports com.fhac.estation.database;
    opens com.fhac.estation.database to javafx.fxml;
    exports com.fhac.estation.inputoutput;
    opens com.fhac.estation.inputoutput to javafx.fxml;
    exports com.fhac.estation.pojo;
    opens com.fhac.estation.pojo to javafx.fxml;
    exports com.fhac.estation.utilities;
    opens com.fhac.estation.utilities to javafx.fxml;
}