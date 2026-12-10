package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wn */
/* JADX INFO: loaded from: classes7.dex */
public final class C24560wn {

    /* JADX INFO: renamed from: a */
    public final Context f165921a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f165922b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final C24456sn f165923c;

    /* JADX INFO: renamed from: d */
    public final C24456sn f165924d;

    public C24560wn(Context context) {
        this.f165921a = context;
        C23918Y9 c23918y9 = new C23918Y9(context, "appmetrica_vital.dat");
        this.f165923c = new C24456sn(C24235ka.m145367h().m145391w(), c23918y9);
        this.f165924d = new C24456sn(new C24395qe(C23939Z6.m144815a(context).m144822d()), c23918y9);
    }

    /* JADX INFO: renamed from: a */
    public final C24456sn m145944a() {
        return this.f165923c;
    }

    /* JADX INFO: renamed from: b */
    public final C24456sn m145945b() {
        return this.f165924d;
    }
}
