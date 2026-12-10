package com.google.android.gms.safetynet;

/* JADX INFO: loaded from: classes10.dex */
public class SafeBrowsingThreat {
    public static final int TYPE_POTENTIALLY_HARMFUL_APPLICATION = 4;
    public static final int TYPE_SOCIAL_ENGINEERING = 5;
    private int zza;

    public SafeBrowsingThreat(int i3) {
        this.zza = i3;
    }

    public int getThreatType() {
        return this.zza;
    }
}
