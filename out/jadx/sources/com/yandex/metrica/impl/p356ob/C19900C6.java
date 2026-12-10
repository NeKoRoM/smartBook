package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C6 */
/* JADX INFO: loaded from: classes13.dex */
public class C19900C6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private Context f144929a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private C19875B6 f144930b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C20000G6 f144931c;

    public C19900C6(@NonNull Context context) {
        this(context, new C19875B6(context), new C20000G6(context));
    }

    @VisibleForTesting
    C19900C6(@NonNull Context context, @NonNull C19875B6 c19875b6, @NonNull C20000G6 c20000g6) {
        this.f144929a = context;
        this.f144930b = c19875b6;
        this.f144931c = c20000g6;
    }

    /* JADX INFO: renamed from: a */
    public void m130130a() {
        this.f144929a.getPackageName();
        this.f144931c.m130334a().mo130159a(this.f144930b.m130098a());
    }
}
