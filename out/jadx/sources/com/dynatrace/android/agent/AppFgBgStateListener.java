package com.dynatrace.android.agent;

import com.dynatrace.android.lifecycle.appstate.ApplicationStateListener;

/* JADX INFO: loaded from: classes7.dex */
public class AppFgBgStateListener implements ApplicationStateListener {
    @Override // com.dynatrace.android.lifecycle.appstate.ApplicationStateListener
    /* JADX INFO: renamed from: a */
    public void mo60874a() {
        Dynatrace.m61043h();
    }

    @Override // com.dynatrace.android.lifecycle.appstate.ApplicationStateListener
    /* JADX INFO: renamed from: b */
    public void mo60875b() {
        Dynatrace.m61042g();
    }
}
