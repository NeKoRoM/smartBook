package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v4 */
/* JADX INFO: loaded from: classes12.dex */
public final class C22604v4 implements InterfaceC21837j3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22296q7 f159743a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakReference<k01> f159744b;

    public /* synthetic */ C22604v4(k01 k01Var) {
        this(k01Var, new C22296q7(), new WeakReference(k01Var));
    }

    @JvmOverloads
    public C22604v4(@NotNull k01 nativeAdEventController, @NotNull C22296q7 adResultReceiver, @NotNull WeakReference<k01> eventControllerReference) {
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        Intrinsics.m151744j(adResultReceiver, "adResultReceiver");
        Intrinsics.m151744j(eventControllerReference, "eventControllerReference");
        this.f159743a = adResultReceiver;
        this.f159744b = eventControllerReference;
        adResultReceiver.m139981a(this);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22296q7 m141905a() {
        return this.f159743a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21837j3
    /* JADX INFO: renamed from: a */
    public final void mo134130a(int i3, @Nullable Bundle bundle) {
        k01 k01Var = this.f159744b.get();
        if (k01Var != null) {
            if (i3 == 19) {
                k01Var.m137897g();
            }
            if (i3 == 20) {
                k01Var.m137896f();
                return;
            }
            switch (i3) {
                case 6:
                    k01Var.m137895e();
                    break;
                case 7:
                    k01Var.m137894d();
                    break;
                case 8:
                    k01Var.m137893c();
                    break;
                case 9:
                    k01Var.m137892b();
                    break;
            }
        }
    }
}
