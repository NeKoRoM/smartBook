package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: loaded from: classes2.dex */
public final class jy0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f154339a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tv0 f154340b;

    /* JADX INFO: renamed from: c */
    private boolean f154341c;

    /* JADX INFO: renamed from: d */
    private boolean f154342d;

    /* JADX INFO: renamed from: e */
    private boolean f154343e;

    public jy0(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f154339a = adResponse;
        adConfiguration.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        adConfiguration.m136573q().getClass();
        this.f154340b = C22622vb.m141970a(context, ef2Var, kd2.f154614a);
        this.f154341c = true;
        this.f154342d = true;
        this.f154343e = true;
    }

    /* JADX INFO: renamed from: a */
    private final void m137871a(String str) {
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151542P;
        HashMap reportData = MapsKt.m151208m(TuplesKt.m150704a(YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME, str));
        C21576f c21576fM138412a = this.f154339a.m138412a();
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        this.f154340b.mo137040a(new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), c21576fM138412a));
    }

    /* JADX INFO: renamed from: a */
    public final void m137872a() {
        if (this.f154343e) {
            m137871a("first_auto_swipe");
            this.f154343e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m137873b() {
        if (this.f154341c) {
            m137871a("first_click_on_controls");
            this.f154341c = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m137874c() {
        if (this.f154342d) {
            m137871a("first_user_swipe");
            this.f154342d = false;
        }
    }
}
