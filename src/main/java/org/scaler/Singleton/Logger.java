package org.scaler.Singleton;

import javax.security.auth.login.LoginException;

public class Logger {

    private static Logger instance;

    private Logger(){
    }

    public static Logger getInstance(){
        if(instance==null){
            synchronized (Logger.class){
                if(instance==null){
                    instance = new Logger();
                }
            }
        }

        return instance;
    }

    public static void resetInstance(){
        instance=null;
    }
}
