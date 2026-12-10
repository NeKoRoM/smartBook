package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ig1 implements m90 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final l90 f153772a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f153773b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private InterfaceC21881jq f153774c;

    public /* synthetic */ ig1(l90 l90Var) {
        this(l90Var, new Handler(Looper.getMainLooper()));
    }

    public ig1(@Nullable l90 l90Var, @NotNull Handler handler) {
        Intrinsics.m151744j(handler, "handler");
        this.f153772a = l90Var;
        this.f153773b = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137463a(ig1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21881jq interfaceC21881jq = this$0.f153774c;
        if (interfaceC21881jq != null) {
            interfaceC21881jq.onAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137464a(ig1 this$0, AdImpressionData adImpressionData) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21881jq interfaceC21881jq = this$0.f153774c;
        if (interfaceC21881jq != null) {
            interfaceC21881jq.mo137817a(adImpressionData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137465a(C21840j6 adPresentationError, ig1 this$0) {
        Intrinsics.m151744j(adPresentationError, "$adPresentationError");
        Intrinsics.m151744j(this$0, "this$0");
        qr1 qr1Var = new qr1(adPresentationError.m137684a());
        InterfaceC21881jq interfaceC21881jq = this$0.f153774c;
        if (interfaceC21881jq != null) {
            interfaceC21881jq.mo137818a(qr1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m137466b(ig1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21881jq interfaceC21881jq = this$0.f153774c;
        if (interfaceC21881jq != null) {
            interfaceC21881jq.onAdDismissed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m137468c(ig1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        InterfaceC21881jq interfaceC21881jq = this$0.f153774c;
        if (interfaceC21881jq != null) {
            interfaceC21881jq.onAdShown();
        }
        l90 l90Var = this$0.f153772a;
        if (l90Var != null) {
            l90Var.onAdShown();
        }
    }

    @Override // com.yandex.mobile.ads.impl.m90
    /* JADX INFO: renamed from: a */
    public final void mo137473a(@Nullable final AdImpressionData adImpressionData) {
        this.f153773b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.pl2
            @Override // java.lang.Runnable
            public final void run() {
                ig1.m137464a(this.f156787b, adImpressionData);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137474a(@NotNull final C21840j6 adPresentationError) {
        Intrinsics.m151744j(adPresentationError, "adPresentationError");
        this.f153773b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.rl2
            @Override // java.lang.Runnable
            public final void run() {
                ig1.m137465a(adPresentationError, this);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137475a(@Nullable md2 md2Var) {
        this.f153774c = md2Var;
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdClicked() {
        this.f153773b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.sl2
            @Override // java.lang.Runnable
            public final void run() {
                ig1.m137463a(this.f158394b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdDismissed() {
        this.f153773b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ql2
            @Override // java.lang.Runnable
            public final void run() {
                ig1.m137466b(this.f157350b);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.m90
    public final void onAdShown() {
        this.f153773b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.tl2
            @Override // java.lang.Runnable
            public final void run() {
                ig1.m137468c(this.f158840b);
            }
        });
    }
}
