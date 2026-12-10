package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class kg1 implements m90 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final l90 f154652a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f154653b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private InterfaceC21361br f154654c;

    public /* synthetic */ kg1(l90 l90Var) {
        this(l90Var, new Handler(Looper.getMainLooper()));
    }

    public kg1(@Nullable l90 l90Var, @NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.f154652a = l90Var;
        this.f154653b = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138202a(C21840j6 adPresentationError, kg1 this$0) {
        Intrinsics.m151744j(adPresentationError, "$adPresentationError");
        Intrinsics.m151744j(this$0, "this$0");
        qr1 qr1Var = new qr1(adPresentationError.m137684a());
        InterfaceC21361br interfaceC21361br = this$0.f154654c;
        if (interfaceC21361br != null) {
            interfaceC21361br.mo134563a(qr1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138203a(kg1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21361br interfaceC21361br = this$0.f154654c;
        if (interfaceC21361br != null) {
            interfaceC21361br.onAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138204a(kg1 this$0, AdImpressionData adImpressionData) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21361br interfaceC21361br = this$0.f154654c;
        if (interfaceC21361br != null) {
            interfaceC21361br.mo134562a(adImpressionData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m138205b(kg1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21361br interfaceC21361br = this$0.f154654c;
        if (interfaceC21361br != null) {
            interfaceC21361br.onAdDismissed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m138208c(kg1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21361br interfaceC21361br = this$0.f154654c;
        if (interfaceC21361br != null) {
            interfaceC21361br.onAdShown();
        }
        l90 l90Var = this$0.f154652a;
        if (l90Var != null) {
            l90Var.onAdShown();
        }
    }

    @Override // com.yandex.mobile.ads.impl.m90
    /* JADX INFO: renamed from: a */
    public final void mo137473a(@Nullable final AdImpressionData adImpressionData) {
        this.f154653b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.um2
            @Override // java.lang.Runnable
            public final void run() {
                kg1.m138204a(this.f159311b, adImpressionData);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138212a(@Nullable ie2 ie2Var) {
        this.f154654c = ie2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m138213a(@NotNull final C21840j6 adPresentationError) {
        Intrinsics.m151744j(adPresentationError, "adPresentationError");
        this.f154653b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.sm2
            @Override // java.lang.Runnable
            public final void run() {
                kg1.m138202a(adPresentationError, this);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdClicked() {
        this.f154653b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.vm2
            @Override // java.lang.Runnable
            public final void run() {
                kg1.m138203a(this.f160004b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdDismissed() {
        this.f154653b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.wm2
            @Override // java.lang.Runnable
            public final void run() {
                kg1.m138205b(this.f160585b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdShown() {
        this.f154653b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.tm2
            @Override // java.lang.Runnable
            public final void run() {
                kg1.m138208c(this.f158847b);
            }
        });
    }
}
