package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xl */
/* JADX INFO: loaded from: classes5.dex */
class C21138xl {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20949ql f149216a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC19890Bl f149217b;

    C21138xl(@NonNull InterfaceC20949ql interfaceC20949ql, @NonNull InterfaceC19890Bl interfaceC19890Bl) {
        this.f149216a = interfaceC20949ql;
        this.f149217b = interfaceC19890Bl;
    }

    /* JADX INFO: renamed from: a */
    boolean m133393a(@NonNull Activity activity, @NonNull C20543bm c20543bm) {
        Bundle bundleMo130186a = this.f149216a.mo130186a(activity);
        return this.f149217b.mo130112a(bundleMo130186a == null ? null : bundleMo130186a.getString("yandex:ads:context"), c20543bm);
    }
}
