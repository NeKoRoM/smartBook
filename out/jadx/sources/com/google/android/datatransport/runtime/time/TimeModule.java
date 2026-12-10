package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.Module;

/* JADX INFO: loaded from: classes3.dex */
@Module
public abstract class TimeModule {
    /* JADX INFO: renamed from: a */
    static Clock m67134a() {
        return new WallTimeClock();
    }

    /* JADX INFO: renamed from: b */
    static Clock m67135b() {
        return new UptimeClock();
    }
}
