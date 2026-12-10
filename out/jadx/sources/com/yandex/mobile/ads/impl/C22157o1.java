package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o1 */
/* JADX INFO: loaded from: classes11.dex */
public final class C22157o1 implements InterfaceC21639g1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Activity f156126a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C22296q7 f156127b;

    public C22157o1(@NotNull Activity activity, @Nullable C22296q7 c22296q7) {
        Intrinsics.m151744j(activity, "activity");
        this.f156126a = activity;
        this.f156127b = c22296q7;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21639g1
    /* JADX INFO: renamed from: a */
    public final void mo136515a() {
        this.f156126a.finish();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21639g1
    /* JADX INFO: renamed from: a */
    public final void mo136516a(int i3) {
        try {
            if (Build.VERSION.SDK_INT != 26) {
                this.f156126a.setRequestedOrientation(i3);
            }
        } catch (Exception unused) {
            dl0.m135495a(new Object[0]);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21639g1
    /* JADX INFO: renamed from: a */
    public final void mo136517a(int i3, @Nullable Bundle bundle) {
        C22296q7 c22296q7 = this.f156127b;
        if (c22296q7 != null) {
            c22296q7.mo134130a(i3, bundle);
        }
    }
}
