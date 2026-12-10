package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.data.Session;

/* JADX INFO: loaded from: classes14.dex */
public class DTXAutoActionWrapper implements UserAction {

    /* JADX INFO: renamed from: a */
    private final DTXAutoAction f69133a;

    public DTXAutoActionWrapper(DTXAutoAction dTXAutoAction) {
        this.f69133a = dTXAutoAction;
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: a */
    public boolean mo61647a() {
        return this.f69133a.m60988u();
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: b */
    public void mo61648b() {
        this.f69133a.m61033i0();
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: c */
    public void mo61649c(String str, String str2) {
        this.f69133a.mo60994c(str, str2);
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: d */
    public long mo61650d() {
        return this.f69133a.m60985r();
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: e */
    public void mo61651e() {
        this.f69133a.m61035l0();
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: f */
    public void mo61652f(CustomSegment customSegment) {
        this.f69133a.m61002C(customSegment);
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: g */
    public Session mo61653g() {
        return this.f69133a.m60982o();
    }

    @Override // com.dynatrace.android.useraction.UserAction
    /* JADX INFO: renamed from: h */
    public int mo61654h() {
        return this.f69133a.m60981n();
    }
}
