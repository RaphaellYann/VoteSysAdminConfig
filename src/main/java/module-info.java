module com.votesys.votesysadminconfig {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    requires jbcrypt;

    opens com.votesys.votesysadminconfig.model to org.hibernate.orm.core;
    opens com.votesys.votesysadminconfig to javafx.fxml;
    exports com.votesys.votesysadminconfig;
    exports com.votesys.votesysadminconfig.controller;
    opens com.votesys.votesysadminconfig.controller to javafx.fxml;
}