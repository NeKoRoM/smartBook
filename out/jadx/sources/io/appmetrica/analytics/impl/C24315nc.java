package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nc */
/* JADX INFO: loaded from: classes2.dex */
public final class C24315nc {

    /* JADX INFO: renamed from: a */
    public final C23906Xl f165399a;

    /* JADX INFO: renamed from: b */
    public final C23906Xl f165400b;

    /* JADX INFO: renamed from: c */
    public final C23334A4 f165401c;

    /* JADX INFO: renamed from: d */
    public final PublicLogger f165402d;

    /* JADX INFO: renamed from: e */
    public final String f165403e;

    public C24315nc(C23334A4 c23334a4, C23906Xl c23906Xl, C23906Xl c23906Xl2, String str, PublicLogger publicLogger) {
        this.f165401c = c23334a4;
        this.f165399a = c23906Xl;
        this.f165400b = c23906Xl2;
        this.f165403e = str;
        this.f165402d = publicLogger;
    }

    public C24315nc(String str, PublicLogger publicLogger) {
        this(new C23334A4(30), new C23906Xl(50, str.concat("map key"), publicLogger), new C23906Xl(4000, str.concat("map value"), publicLogger), str, publicLogger);
    }
}
