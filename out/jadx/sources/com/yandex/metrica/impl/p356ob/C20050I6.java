package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I6 */
/* JADX INFO: loaded from: classes9.dex */
public class C20050I6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C19891Bm f145360a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20100K6 f145361b;

    public C20050I6() {
        this(new C19891Bm(), new C20100K6());
    }

    @VisibleForTesting
    C20050I6(@NonNull C19891Bm c19891Bm, @NonNull C20100K6 c20100k6) {
        this.f145360a = c19891Bm;
        this.f145361b = c20100k6;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Long m130456a(@Nullable List<C20181Nc> list) {
        if (C20345U2.m131423b(list)) {
            return null;
        }
        this.f145361b.getClass();
        C20181Nc c20181Nc = list.get(Math.min(1, list.size()) - 1);
        long jM130113a = c20181Nc.f145730a;
        long j3 = c20181Nc.f145731b;
        if (jM130113a != j3) {
            jM130113a = this.f145360a.m130113a(jM130113a, j3);
        }
        return Long.valueOf(jM130113a);
    }
}
