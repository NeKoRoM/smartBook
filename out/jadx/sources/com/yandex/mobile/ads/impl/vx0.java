package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SuppressLint({"ViewConstructor"})
public final class vx0 extends aa1 {

    /* JADX INFO: renamed from: j */
    @NotNull
    private final mx0 f160348j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private InterfaceC22662a f160349k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final zx0 f160350l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private bq0 f160351m;

    /* JADX INFO: renamed from: n */
    private boolean f160352n;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vx0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC22662a {
        /* JADX INFO: renamed from: a */
        void mo134644a();

        /* JADX INFO: renamed from: b */
        void mo134645b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx0(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        mx0 mx0Var = new mx0();
        this.f160348j = mx0Var;
        this.f160350l = new zx0(this, mx0Var);
        this.f160351m = new xr1();
    }

    @Override // com.yandex.mobile.ads.impl.aa1, com.yandex.mobile.ads.impl.xc0
    /* JADX INFO: renamed from: a */
    public final void mo133880a() {
        super.mo133880a();
        InterfaceC22662a interfaceC22662a = this.f160349k;
        if (interfaceC22662a != null) {
            this.f160352n = true;
            interfaceC22662a.mo134645b();
            this.f160349k = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.aa1, com.yandex.mobile.ads.impl.xc0
    /* JADX INFO: renamed from: a */
    public final void mo133881a(int i3) {
        super.mo133881a(i3);
        if (this.f160349k != null) {
            stopLoading();
            InterfaceC22662a interfaceC22662a = this.f160349k;
            if (interfaceC22662a != null) {
                interfaceC22662a.mo134644a();
            }
            this.f160349k = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m142263c(@NotNull String htmlResponse) {
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        if (this.f160352n) {
            return;
        }
        this.f160350l.m143645b(htmlResponse);
    }

    @Override // com.yandex.mobile.ads.impl.aa1
    /* JADX INFO: renamed from: h */
    public final void mo133888h() {
        this.f160350l.m143643a();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final mx0 m142264j() {
        return this.f160348j;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected final void onMeasure(int i3, int i4) {
        bq0.C21359a c21359aMo134078a = this.f160351m.mo134078a(i3, i4);
        super.onMeasure(c21359aMo134078a.f150584a, c21359aMo134078a.f150585b);
    }

    public final void setAspectRatio(float f3) {
        this.f160351m = new eg1(f3);
    }

    public final void setClickListener(@NotNull InterfaceC22325qm clickListener) {
        Intrinsics.m151744j(clickListener, "clickListener");
        this.f160350l.m143644a(clickListener);
    }

    public final void setPreloadListener(@Nullable InterfaceC22662a interfaceC22662a) {
        this.f160349k = interfaceC22662a;
    }
}
