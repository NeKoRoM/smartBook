package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes5.dex */
public enum DataCollectionLevel {
    OFF(0),
    PERFORMANCE(1),
    USER_BEHAVIOR(2);


    /* JADX INFO: renamed from: b */
    private final int f68641b;

    DataCollectionLevel(int i3) {
        this.f68641b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static DataCollectionLevel m61121a(int i3) {
        DataCollectionLevel dataCollectionLevel = OFF;
        if (i3 == dataCollectionLevel.f68641b) {
            return dataCollectionLevel;
        }
        DataCollectionLevel dataCollectionLevel2 = PERFORMANCE;
        return i3 == dataCollectionLevel2.f68641b ? dataCollectionLevel2 : USER_BEHAVIOR;
    }

    /* JADX INFO: renamed from: b */
    public int m61122b() {
        return this.f68641b;
    }
}
