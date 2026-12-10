package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.l7 */
/* JADX INFO: loaded from: classes8.dex */
public final class C17895l7 {

    /* JADX INFO: renamed from: a */
    public final C18009r7 f128462a;

    /* JADX INFO: renamed from: b */
    public final Context f128463b;

    /* JADX INFO: renamed from: c */
    public boolean f128464c = true;

    public C17895l7(C18009r7 c18009r7, Context context) {
        this.f128462a = c18009r7;
        this.f128463b = context;
    }

    /* JADX INFO: renamed from: a */
    public static C17895l7 m117252a(C18009r7 c18009r7, Context context) {
        return new C17895l7(c18009r7, context);
    }

    /* JADX INFO: renamed from: a */
    public C18091w7 m117253a(C17757d5 c17757d5) {
        return C18091w7.m118161a(c17757d5, this.f128462a, this.f128463b);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC18083w m117254a() {
        return AbstractC17825h5.m116917a(this.f128464c, this.f128463b);
    }

    /* JADX INFO: renamed from: a */
    public void m117255a(boolean z2) {
        this.f128464c = z2;
    }
}
