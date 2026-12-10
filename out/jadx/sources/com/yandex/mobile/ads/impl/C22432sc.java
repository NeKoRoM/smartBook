package com.yandex.mobile.ads.impl;

import android.widget.TextView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sc */
/* JADX INFO: loaded from: classes4.dex */
public final class C22432sc {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22623vc f158291a;

    @JvmOverloads
    public C22432sc(@NotNull TextView textView, @NotNull C22623vc appCompatTextViewAutoSizeHelper) {
        Intrinsics.m151744j(textView, "textView");
        Intrinsics.m151744j(appCompatTextViewAutoSizeHelper, "appCompatTextViewAutoSizeHelper");
        this.f158291a = appCompatTextViewAutoSizeHelper;
    }

    /* JADX INFO: renamed from: a */
    public final void m140678a() {
        this.f158291a.m141980a();
    }

    /* JADX INFO: renamed from: a */
    public final void m140679a(int i3) {
        this.f158291a.m141981a(i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m140680a(int i3, float f3) {
        if (this.f158291a.m141983b()) {
            return;
        }
        this.f158291a.m141982a(i3, f3);
    }

    /* JADX INFO: renamed from: b */
    public final void m140681b() {
        this.f158291a.m141980a();
    }
}
