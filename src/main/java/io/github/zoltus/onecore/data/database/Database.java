package io.github.zoltus.onecore.data.database;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;

public interface Database {
    Connection connection();

    void closeConnection();

    void createTables();

    void initAutoSave();

    void saveData(boolean async);

    void loadData();

    void loadBalances();

    void updateBalTop();

    void backup(File target) throws IOException;

}
