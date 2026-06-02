module Core {
    requires Common;
    requires javafx.graphics;
    requires javafx.controls;
    requires spring.context;
    requires spring.core;
    requires spring.beans;
    exports dk.sdu.viktor.cbse.main;
    opens dk.sdu.viktor.cbse.main to javafx.graphics, spring.core;
    uses dk.sdu.viktor.cbse.common.services.IGamePluginService;
    uses dk.sdu.viktor.cbse.common.services.IEntityProcessingService;
    uses dk.sdu.viktor.cbse.common.services.IPostEntityProcessingService;
}
