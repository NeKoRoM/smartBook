package org.slf4j.event;

/* JADX INFO: loaded from: classes8.dex */
public enum Level {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");


    /* JADX INFO: renamed from: b */
    private int f187531b;

    /* JADX INFO: renamed from: c */
    private String f187532c;

    Level(int i3, String str) {
        this.f187531b = i3;
        this.f187532c = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f187532c;
    }
}
