package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y2 */
/* JADX INFO: loaded from: classes2.dex */
public class C21146y2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C21092w2 f149243a = new C21092w2(0, 0, 0, 0.0f, null);

    @NonNull
    /* JADX INFO: renamed from: a */
    public synchronized C21092w2 m133409a() {
        return this.f149243a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m133410a(@Nullable C21092w2 c21092w2) {
        if (c21092w2 != null) {
            this.f149243a = c21092w2;
        }
    }
}
