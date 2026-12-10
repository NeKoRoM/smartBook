package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Fg */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23470Fg implements Runnable {

    /* JADX INFO: renamed from: a */
    public final Context f163240a;

    /* JADX INFO: renamed from: b */
    public final C23794T5 f163241b;

    /* JADX INFO: renamed from: c */
    public final Bundle f163242c;

    /* JADX INFO: renamed from: d */
    public final C24359p4 f163243d;

    public RunnableC23470Fg(Context context, C23794T5 c23794t5, Bundle bundle, C24359p4 c24359p4) {
        this.f163240a = context;
        this.f163241b = c23794t5;
        this.f163242c = bundle;
        this.f163243d = c24359p4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23912Y3 c23912y3M144769a = C23912Y3.m144769a(this.f163240a, this.f163242c);
        if (c23912y3M144769a == null) {
            return;
        }
        C24068e4 c24068e4M145054a = C24068e4.m145054a(c23912y3M144769a);
        C24503ui c24503uiM145387s = C24235ka.f165164C.m145387s();
        c24503uiM145387s.m145891a(c23912y3M144769a.f164187b.getAppVersion(), c23912y3M144769a.f164187b.getAppBuildNumber());
        c24503uiM145387s.m145890a(c23912y3M144769a.f164187b.getDeviceType());
        C23409D4 c23409d4 = new C23409D4(c23912y3M144769a);
        this.f163243d.m145655a(c24068e4M145054a, c23409d4).mo144237a(this.f163241b, c23409d4);
    }
}
