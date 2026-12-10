package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a */
/* JADX INFO: loaded from: classes.dex */
public final class C23956a {

    /* JADX INFO: renamed from: a */
    public final Context f164329a;

    public C23956a(Context context) {
        this.f164329a = context;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m144847a() {
        try {
            return AbstractC24555wi.m145937a(new StringBuilder(this.f164329a.getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m144848b() {
        try {
            return AbstractC24555wi.m145937a(this.f164329a.getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }
}
