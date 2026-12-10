package com.bytedance.sdk.openadsdk.AlY;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.GA */
/* JADX INFO: loaded from: classes14.dex */
public class C6227GA {
    /* JADX INFO: renamed from: Sg */
    public static String m57841Sg() {
        return "ALTER TABLE logstatsbatch ADD COLUMN encrypt INTEGER default 0";
    }

    public static String YFl() {
        return "CREATE TABLE IF NOT EXISTS logstatsbatch (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
