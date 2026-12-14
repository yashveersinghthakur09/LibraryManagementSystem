
package com.Library.util;

import java.sql.Connection;

public class ConnectionTest {

    public static void main(String[] args) {

        Connection con = DatabaseConnection.getConnection();

        if (con != null) {
            System.out.println("Connection Test Successful!");
        }
    }
}
