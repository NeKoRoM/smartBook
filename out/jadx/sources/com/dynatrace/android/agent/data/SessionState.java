package com.dynatrace.android.agent.data;

/* JADX INFO: loaded from: classes.dex */
enum SessionState {
    CREATED(true, false),
    ENABLED(true, true),
    DISABLED(false, true);


    /* JADX INFO: renamed from: b */
    private boolean f68780b;

    /* JADX INFO: renamed from: c */
    private boolean f68781c;

    SessionState(boolean z2, boolean z3) {
        this.f68780b = z2;
        this.f68781c = z3;
    }

    /* JADX INFO: renamed from: a */
    boolean m61337a() {
        return this.f68780b;
    }

    /* JADX INFO: renamed from: b */
    boolean m61338b() {
        return this.f68781c;
    }
}
