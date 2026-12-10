package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K0 */
/* JADX INFO: loaded from: classes8.dex */
public class C20094K0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20171N2 f145524a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20168N f145525b;

    public C20094K0(@NonNull Context context) {
        this(new C20171N2(context, "com.yandex.android.appmetrica.build_id"), new C20168N(context, "com.yandex.android.appmetrica.is_offline"));
    }

    @VisibleForTesting
    C20094K0(@NonNull C20171N2 c20171n2, @NonNull C20168N c20168n) {
        this.f145524a = c20171n2;
        this.f145525b = c20168n;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m130630a() {
        return this.f145524a.m132745a();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public Boolean m130631b() {
        return this.f145525b.m132745a();
    }
}
