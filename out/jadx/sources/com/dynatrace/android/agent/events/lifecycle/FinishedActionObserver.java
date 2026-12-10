package com.dynatrace.android.agent.events.lifecycle;

import com.dynatrace.android.lifecycle.action.LifecycleAction;
import com.dynatrace.android.lifecycle.action.LifecycleActionObserver;
import com.dynatrace.android.useraction.UserAction;

/* JADX INFO: loaded from: classes7.dex */
public class FinishedActionObserver implements LifecycleActionObserver {

    /* JADX INFO: renamed from: a */
    private final StoreActionObserver f68865a = new StoreActionObserver();

    /* JADX INFO: renamed from: a */
    public void m61432a(LifecycleAction lifecycleAction) {
        this.f68865a.m61433a(lifecycleAction);
        UserAction userActionMo61562h = lifecycleAction.mo61562h();
        if (userActionMo61562h == null || userActionMo61562h.mo61647a()) {
            return;
        }
        userActionMo61562h.mo61651e();
    }
}
