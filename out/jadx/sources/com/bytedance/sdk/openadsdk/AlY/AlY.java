package com.bytedance.sdk.openadsdk.AlY;

/* JADX INFO: loaded from: classes13.dex */
public class AlY {
    /* JADX INFO: renamed from: Sg */
    public static String m57820Sg() {
        return "ALTER TABLE adevent ADD COLUMN encrypt INTEGER default 0";
    }

    public static String YFl() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0 , channel INTEGER default 0)").toString();
    }
}
