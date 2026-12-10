package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Id */
/* JADX INFO: loaded from: classes.dex */
public class C20057Id {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19906Cc f145386a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20032Hd f145387b;

    public C20057Id(@NonNull C19906Cc c19906Cc, @NonNull C20032Hd c20032Hd) {
        this.f145386a = c19906Cc;
        this.f145387b = c20032Hd;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public C20358Uf.a m130515a(long j3, @Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                C20330Tc c20330TcM130137a = this.f145386a.m130137a(j3, str);
                if (c20330TcM130137a != null) {
                    return this.f145387b.m130438a(c20330TcM130137a);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
