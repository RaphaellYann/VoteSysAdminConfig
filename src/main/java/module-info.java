module com.votesys.votesysadminconfig {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    requires jbcrypt;

    opens com.express.expressadminconfig.model to org.hibernate.orm.core;
    opens com.express.expressadminconfig to javafx.fxml;
    exports com.express.expressadminconfig;
    exports com.express.expressadminconfig.controller;
    opens com.express.expressadminconfig.controller to javafx.fxml;
}