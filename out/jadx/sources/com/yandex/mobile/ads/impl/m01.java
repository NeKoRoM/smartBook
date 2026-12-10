package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class m01 implements InterfaceC22102n0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f155296a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC21624fr f155297b;

    public /* synthetic */ m01() {
        this(new Handler(Looper.getMainLooper()));
    }

    public m01(@NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.f155296a = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138695a(m01 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21624fr interfaceC21624fr = this$0.f155297b;
        if (interfaceC21624fr != null) {
            interfaceC21624fr.closeNativeAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138696a(m01 this$0, AdImpressionData adImpressionData) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21624fr interfaceC21624fr = this$0.f155297b;
        if (interfaceC21624fr != null) {
            interfaceC21624fr.mo133658a(adImpressionData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m138697b(m01 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21624fr interfaceC21624fr = this$0.f155297b;
        if (interfaceC21624fr != null) {
            interfaceC21624fr.onAdClicked();
        }
        InterfaceC21624fr interfaceC21624fr2 = this$0.f155297b;
        if (interfaceC21624fr2 != null) {
            interfaceC21624fr2.onLeftApplication();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m138698c(m01 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21624fr interfaceC21624fr = this$0.f155297b;
        if (interfaceC21624fr != null) {
            interfaceC21624fr.onReturnedToApplication();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138703a() {
        this.f155296a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.in2
            @Override // java.lang.Runnable
            public final void run() {
                m01.m138695a(this.f153872b);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138704a(@Nullable final AdImpressionData adImpressionData) {
        this.f155296a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.hn2
            @Override // java.lang.Runnable
            public final void run() {
                m01.m138696a(this.f153266b, adImpressionData);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138705a(@Nullable InterfaceC21624fr interfaceC21624fr) {
        this.f155297b = interfaceC21624fr;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22102n0
    public final void onLeftApplication() {
        this.f155296a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.kn2
            @Override // java.lang.Runnable
            public final void run() {
                m01.m138697b(this.f154733b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22102n0
    public final void onReturnedToApplication() {
        this.f155296a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.jn2
            @Override // java.lang.Runnable
            public final void run() {
                m01.m138698c(this.f154257b);
            }
        });
    }
}
