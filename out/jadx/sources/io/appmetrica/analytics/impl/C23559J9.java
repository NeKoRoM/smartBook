package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.J9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C23559J9 {

    /* JADX INFO: renamed from: a */
    public final C23882Wl f163454a;

    /* JADX INFO: renamed from: b */
    public final C24306n3 f163455b;

    public C23559J9(Context context) {
        this(new C23882Wl(context, "io.appmetrica.analytics.build_id"), new C24306n3(context, "io.appmetrica.analytics.is_offline"));
    }

    public C23559J9(C23882Wl c23882Wl, C24306n3 c24306n3) {
        this.f163454a = c23882Wl;
        this.f163455b = c24306n3;
    }
}
