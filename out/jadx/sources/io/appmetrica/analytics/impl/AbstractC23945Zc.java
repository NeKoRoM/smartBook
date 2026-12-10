package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zc */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC23945Zc {

    /* JADX INFO: renamed from: a */
    public static C24468t9 f164294a;

    /* JADX INFO: renamed from: a */
    public static final synchronized C24468t9 m144833a(Context context) {
        C24468t9 c24468t9;
        c24468t9 = f164294a;
        if (c24468t9 == null) {
            c24468t9 = new C24468t9(context, "uuid.dat");
            f164294a = c24468t9;
        }
        return c24468t9;
    }
}
