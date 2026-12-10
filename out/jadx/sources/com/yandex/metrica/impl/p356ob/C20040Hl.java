package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Hl */
/* JADX INFO: loaded from: classes4.dex */
class C20040Hl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20439Xl f145336a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20599dm.a f145337b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20464Yl f145338c;

    C20040Hl() {
        this(new C20439Xl(), new C20599dm.a(), new C20464Yl());
    }

    @VisibleForTesting
    C20040Hl(@NonNull C20439Xl c20439Xl, @NonNull C20599dm.a aVar, @NonNull C20464Yl c20464Yl) {
        this.f145336a = c20439Xl;
        this.f145337b = aVar;
        this.f145338c = c20464Yl;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    C20015Gl m130446a(@NonNull Activity activity, @NonNull C20543bm c20543bm, @NonNull C20542bl c20542bl, @NonNull InterfaceC20733il interfaceC20733il, boolean z2) throws Throwable {
        if (z2) {
            return new C20015Gl();
        }
        C20464Yl c20464Yl = this.f145338c;
        this.f145337b.getClass();
        return c20464Yl.m131692a(activity, interfaceC20733il, c20543bm, c20542bl, new C20599dm(c20543bm, C20211Oh.m130885a()), this.f145336a);
    }
}
