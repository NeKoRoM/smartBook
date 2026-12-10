package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes11.dex */
public class OffsetClock implements Clock {

    /* JADX INFO: renamed from: a */
    private final Clock f90642a;

    /* JADX INFO: renamed from: b */
    private long f90643b;

    public OffsetClock(Clock clock, long j3) {
        this.f90642a = clock;
        this.f90643b = j3;
    }

    @Override // com.google.firebase.database.core.utilities.Clock
    /* JADX INFO: renamed from: a */
    public long mo84536a() {
        return this.f90642a.mo84536a() + this.f90643b;
    }

    /* JADX INFO: renamed from: b */
    public void m84564b(long j3) {
        this.f90643b = j3;
    }
}
