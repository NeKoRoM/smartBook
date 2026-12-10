package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B6 */
/* JADX INFO: loaded from: classes7.dex */
class C19875B6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private String f144877a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private C20053I9 f144878b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private C19850A6 f144879c;

    public C19875B6(@NonNull Context context) {
        this(context.getPackageName(), C20219P0.m130902i().m130924u(), new C19850A6());
    }

    @VisibleForTesting
    C19875B6(@NonNull String str, @NonNull C20053I9 c20053i9, @NonNull C19850A6 c19850a6) {
        this.f144877a = str;
        this.f144878b = c20053i9;
        this.f144879c = c19850a6;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Bundle m130098a() {
        Bundle bundle = new Bundle();
        C19850A6 c19850a6 = this.f144879c;
        String str = this.f144877a;
        boolean zM130501f = this.f144878b.m130501f();
        c19850a6.getClass();
        bundle.putString("package_name", str);
        bundle.putBoolean("clte", zM130501f);
        return bundle;
    }
}
