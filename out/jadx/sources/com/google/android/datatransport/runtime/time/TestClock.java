package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes14.dex */
public class TestClock implements Clock {

    /* JADX INFO: renamed from: a */
    private final AtomicLong f73301a;

    @Override // com.google.android.datatransport.runtime.time.Clock
    /* JADX INFO: renamed from: a */
    public long mo67133a() {
        return this.f73301a.get();
    }
}
