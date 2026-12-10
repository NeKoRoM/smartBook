package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sh */
/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class C22447sh extends sc0 {

    /* JADX INFO: renamed from: n */
    @NotNull
    private final ms1 f158348n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private t70 f158349o;

    /* JADX INFO: renamed from: p */
    private boolean f158350p;

    /* JADX INFO: renamed from: q */
    private int f158351q;

    /* JADX INFO: renamed from: r */
    private int f158352r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22447sh(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @NotNull ms1 configurationSizeInfo) {
        super(context, adResponse, adConfiguration);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(configurationSizeInfo, "configurationSizeInfo");
        this.f158348n = configurationSizeInfo;
        this.f158350p = true;
        if (m140725m()) {
            this.f158351q = configurationSizeInfo.mo138967c(context);
            this.f158352r = configurationSizeInfo.mo138964a(context);
        } else {
            this.f158351q = adResponse.m138429r() == 0 ? configurationSizeInfo.mo138967c(context) : adResponse.m138429r();
            this.f158352r = adResponse.m138414c();
        }
        this.f158349o = m140724a(this.f158351q, this.f158352r);
    }

    /* JADX INFO: renamed from: a */
    private final t70 m140724a(int i3, int i4) {
        return new t70(i3, i4, this.f158348n.mo138965a());
    }

    @Override // com.yandex.mobile.ads.impl.sc0
    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: a */
    protected final void mo139388a(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        addJavascriptInterface(m140682b(context), "AdPerformActionsJSI");
    }

    @Override // com.yandex.mobile.ads.impl.sc0
    /* JADX INFO: renamed from: b */
    public final void mo140683b(int i3, @Nullable String str) {
        if (m140684j().m138414c() != 0) {
            i3 = m140684j().m138414c();
        }
        this.f158352r = i3;
        super.mo140683b(i3, str);
    }

    @Override // com.yandex.mobile.ads.impl.sc0, com.yandex.mobile.ads.impl.aa1, com.yandex.mobile.ads.impl.AbstractC22501ti
    @NotNull
    /* JADX INFO: renamed from: c */
    public final String mo133886c() {
        String strM139767a;
        if (m140684j().m138411Q()) {
            int i3 = pb2.f156665c;
            strM139767a = pb2.m139767a(this.f158351q);
        } else {
            strM139767a = "";
        }
        ms1 ms1Var = this.f158348n;
        Context context = getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        int iMo138967c = ms1Var.mo138967c(context);
        ms1 ms1Var2 = this.f158348n;
        Context context2 = getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        return strM139767a + (m140725m() ? pb2.m139768a(iMo138967c, ms1Var2.mo138964a(context2)) : "") + super.mo133886c();
    }

    @Override // com.yandex.mobile.ads.impl.aa1
    /* JADX INFO: renamed from: h */
    protected final void mo133888h() {
        if (this.f158350p) {
            this.f158349o = new t70(this.f158351q, this.f158352r, this.f158348n.mo138965a());
            zc0 zc0VarMo133889i = mo133889i();
            if (zc0VarMo133889i != null) {
                Context context = getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                if (C21981l9.m138500a(context, this.f158349o, this.f158348n) || m140684j().m138404J()) {
                    zc0VarMo133889i.mo136923a(this, m140685k());
                } else {
                    Context context2 = getContext();
                    ms1 ms1Var = this.f158348n;
                    Intrinsics.m151741g(context2);
                    C22224p3 c22224p3M140990a = C22485t6.m140990a(ms1Var.mo138967c(context2), this.f158348n.mo138964a(context2), this.f158349o.getWidth(), this.f158349o.getHeight(), w92.m142373c(context2), w92.m142371b(context2));
                    tk0.m141121a(c22224p3M140990a.m139732d(), new Object[0]);
                    zc0VarMo133889i.mo136924a(c22224p3M140990a);
                }
            }
            this.f158350p = false;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: m */
    public final boolean m140725m() {
        if (m140686l() && m140684j().m138429r() == 0 && m140684j().m138414c() == 0) {
            ms1 ms1Var = this.f158348n;
            Context context = getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            if (ms1Var.mo138967c(context) > 0) {
                ms1 ms1Var2 = this.f158348n;
                Context context2 = getContext();
                Intrinsics.m151743i(context2, "getContext(...)");
                if (ms1Var2.mo138964a(context2) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final ms1 m140726n() {
        return this.f158349o;
    }

    public final void setBannerHeight(int i3) {
        this.f158352r = i3;
    }

    public final void setBannerWidth(int i3) {
        this.f158351q = i3;
    }
}
