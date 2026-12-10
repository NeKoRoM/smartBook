package com.bytedance.sdk.openadsdk.AlY;

/* JADX INFO: loaded from: classes10.dex */
public class pDU {
    /* JADX INFO: renamed from: Sg */
    public static String m57898Sg() {
        return "ALTER TABLE logstats ADD COLUMN encrypt INTEGER default 0";
    }

    public static String YFl() {
        return "CREATE TABLE IF NOT EXISTS logstats (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , encrypt INTEGER default 0 , retry INTEGER default 0)";
    }
}
