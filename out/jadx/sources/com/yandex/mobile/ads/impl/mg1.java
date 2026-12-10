package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class mg1 implements m90, bm1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final l90 f155517a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f155518b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private InterfaceC22578ur f155519c;

    public /* synthetic */ mg1(l90 l90Var) {
        this(l90Var, new Handler(Looper.getMainLooper()));
    }

    public mg1(@Nullable l90 l90Var, @NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.f155517a = l90Var;
        this.f155518b = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138874a(C21840j6 adPresentationError, mg1 this$0) {
        Intrinsics.m151744j(adPresentationError, "$adPresentationError");
        Intrinsics.m151744j(this$0, "this$0");
        qr1 qr1Var = new qr1(adPresentationError.m137684a());
        InterfaceC22578ur interfaceC22578ur = this$0.f155519c;
        if (interfaceC22578ur != null) {
            interfaceC22578ur.mo141667a(qr1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138875a(mg1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22578ur interfaceC22578ur = this$0.f155519c;
        if (interfaceC22578ur != null) {
            interfaceC22578ur.onAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138876a(mg1 this$0, AdImpressionData adImpressionData) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22578ur interfaceC22578ur = this$0.f155519c;
        if (interfaceC22578ur != null) {
            interfaceC22578ur.mo141665a(adImpressionData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138877a(mg1 this$0, hl1 reward) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(reward, "$reward");
        InterfaceC22578ur interfaceC22578ur = this$0.f155519c;
        if (interfaceC22578ur != null) {
            interfaceC22578ur.mo141666a(reward);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m138878b(mg1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22578ur interfaceC22578ur = this$0.f155519c;
        if (interfaceC22578ur != null) {
            interfaceC22578ur.onAdDismissed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m138880c(mg1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC22578ur interfaceC22578ur = this$0.f155519c;
        if (interfaceC22578ur != null) {
            interfaceC22578ur.onAdShown();
        }
        l90 l90Var = this$0.f155517a;
        if (l90Var != null) {
            l90Var.onAdShown();
        }
    }

    @Override // com.yandex.mobile.ads.impl.m90
    /* JADX INFO: renamed from: a */
    public final void mo137473a(@Nullable final AdImpressionData adImpressionData) {
        this.f155518b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.zn2
            @Override // java.lang.Runnable
            public final void run() {
                mg1.m138876a(this.f161974b, adImpressionData);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138886a(@NotNull final C21840j6 adPresentationError) {
        Intrinsics.m151744j(adPresentationError, "adPresentationError");
        this.f155518b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.xn2
            @Override // java.lang.Runnable
            public final void run() {
                mg1.m138874a(adPresentationError, this);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.bm1
    /* JADX INFO: renamed from: a */
    public final void mo134537a(@NotNull final vp1 reward) {
        Intrinsics.m151744j(reward, "reward");
        this.f155518b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.vn2
            @Override // java.lang.Runnable
            public final void run() {
                mg1.m138877a(this.f160024b, reward);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138887a(@Nullable xe2 xe2Var) {
        this.f155519c = xe2Var;
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdClicked() {
        this.f155518b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.wn2
            @Override // java.lang.Runnable
            public final void run() {
                mg1.m138875a(this.f160593b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdDismissed() {
        this.f155518b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.yn2
            @Override // java.lang.Runnable
            public final void run() {
                mg1.m138878b(this.f161499b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdShown() {
        this.f155518b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ao2
            @Override // java.lang.Runnable
            public final void run() {
                mg1.m138880c(this.f150022b);
            }
        });
    }
}
