package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Kd */
/* JADX INFO: loaded from: classes7.dex */
public class C20107Kd {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19906Cc f145542a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20082Jd f145543b;

    public C20107Kd(@NonNull C19906Cc c19906Cc, @NonNull C20082Jd c20082Jd) {
        this.f145542a = c19906Cc;
        this.f145543b = c20082Jd;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public C20358Uf.b m130650a(long j3, @Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                C20914pd c20914pdM130140b = this.f145542a.m130140b(j3, str);
                if (c20914pdM130140b != null) {
                    return this.f145543b.m130614a(c20914pdM130140b);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
