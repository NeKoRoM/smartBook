package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.DTXActionImpl;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.lifecycle.LifecycleController;
import com.dynatrace.android.lifecycle.action.LifecycleAction;

/* JADX INFO: loaded from: classes5.dex */
public class LifecyclePlaceholderSegment extends DTXActionImpl {

    /* JADX INFO: renamed from: v */
    private LifecycleController f69134v;

    /* JADX INFO: renamed from: w */
    private LifecycleAction f69135w;

    public LifecyclePlaceholderSegment(String str, UserAction userAction) {
        super(str, EventType.f68497d, userAction.mo61650d(), userAction.mo61653g(), userAction.mo61654h());
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    /* JADX INFO: renamed from: P */
    protected void mo61011P(boolean z2) {
        if (m60988u()) {
            return;
        }
        super.mo61011P(false);
        this.f69134v.m61553c(this.f69135w);
    }

    /* JADX INFO: renamed from: U */
    public void m61655U(LifecycleAction lifecycleAction, LifecycleController lifecycleController) {
        this.f69134v = lifecycleController;
        this.f69135w = lifecycleAction;
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        return new StringBuilder();
    }
}
