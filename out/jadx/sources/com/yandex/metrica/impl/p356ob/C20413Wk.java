package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Wk */
/* JADX INFO: loaded from: classes4.dex */
class C20413Wk {

    /* JADX INFO: renamed from: a */
    private final C20440Xm<C20438Xk, Pair<Boolean, C20414Wl.b>> f146663a;

    /* JADX INFO: renamed from: b */
    private final int f146664b;

    C20413Wk(int i3, int i4) {
        this.f146663a = new C20463Yk(i3);
        this.f146664b = i4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    Pair<Boolean, C20414Wl.b> m131570a(int i3, @NonNull String str) {
        if (str.length() > this.f146664b) {
            return null;
        }
        return this.f146663a.m131612a(new C20438Xk(i3, str));
    }

    /* JADX INFO: renamed from: a */
    void m131571a() {
        this.f146663a.m131614a();
    }

    /* JADX INFO: renamed from: a */
    void m131572a(int i3, @NonNull String str, boolean z2, @Nullable C20414Wl.b bVar) {
        if (str.length() <= this.f146664b) {
            this.f146663a.m131613a(new C20438Xk(i3, str), new Pair<>(Boolean.valueOf(z2), bVar));
        }
    }
}
