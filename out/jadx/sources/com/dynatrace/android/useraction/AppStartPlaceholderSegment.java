package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.DTXActionImpl;
import com.dynatrace.android.lifecycle.appstart.AppStartController;

/* JADX INFO: loaded from: classes13.dex */
public class AppStartPlaceholderSegment extends DTXActionImpl {

    /* JADX INFO: renamed from: v */
    private final AppStartController f69132v;

    @Override // com.dynatrace.android.agent.DTXActionImpl
    /* JADX INFO: renamed from: P */
    protected void mo61011P(boolean z2) {
        if (m60988u()) {
            return;
        }
        super.mo61011P(false);
        this.f69132v.m61607b();
    }

    /* JADX INFO: renamed from: U */
    public void m61646U() {
        if (m60988u()) {
            return;
        }
        super.mo61011P(false);
        this.f69132v.m61608c();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        return new StringBuilder();
    }
}
