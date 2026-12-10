package com.dynatrace.android.agent.metrics;

/* JADX INFO: loaded from: classes11.dex */
public enum ConnectionType {
    OFFLINE("o"),
    MOBILE("m"),
    WIFI("w"),
    LAN("l"),
    OTHER("");


    /* JADX INFO: renamed from: b */
    private String f68918b;

    ConnectionType(String str) {
        this.f68918b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m61487a() {
        return this.f68918b;
    }
}
