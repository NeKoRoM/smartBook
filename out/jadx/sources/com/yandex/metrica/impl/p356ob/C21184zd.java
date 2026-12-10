package com.yandex.metrica.impl.p356ob;

import android.location.Location;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zd */
/* JADX INFO: loaded from: classes4.dex */
class C21184zd extends AbstractC20577d0 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private C19877B8 f149376b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C19906Cc f149377c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private C20191Nm f149378d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20143M f149379e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C19943E f149380f;

    C21184zd(@Nullable AbstractC20577d0 abstractC20577d0, @NonNull C19877B8 c19877b8, @NonNull C19906Cc c19906Cc, @NonNull C20191Nm c20191Nm, @NonNull C20143M c20143m, @NonNull C19943E c19943e) {
        super(abstractC20577d0);
        this.f149376b = c19877b8;
        this.f149377c = c19906Cc;
        this.f149378d = c20191Nm;
        this.f149379e = c20143m;
        this.f149380f = c19943e;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20577d0
    /* JADX INFO: renamed from: b */
    public void mo130305b(@Nullable Object obj) {
        Location location = (Location) obj;
        if (location != null) {
            C20405Wc.a aVarM131560a = C20405Wc.a.m131560a(this.f149380f.m130198c());
            this.f149378d.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f149378d.getClass();
            C20914pd c20914pd = new C20914pd(aVarM131560a, jCurrentTimeMillis, SystemClock.elapsedRealtime(), location, this.f149379e.m130741b(), null);
            String strM130139a = this.f149377c.m130139a(c20914pd);
            if (TextUtils.isEmpty(strM130139a)) {
                return;
            }
            this.f149376b.m132871a(c20914pd.m132771e(), strM130139a);
        }
    }
}
