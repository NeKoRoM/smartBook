package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.json.C14170v8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xn */
/* JADX INFO: loaded from: classes4.dex */
public final class C22771xn {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qj1 f161004a;

    public C22771xn(@NotNull qj1 requestHelper) {
        Intrinsics.m151744j(requestHelper, "requestHelper");
        this.f161004a = requestHelper;
    }

    /* JADX INFO: renamed from: a */
    public final void m142800a(@NotNull Context context, @NotNull Uri.Builder builder) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(builder, "builder");
        InterfaceC22848yn.f161488a.getClass();
        InterfaceC22848yn interfaceC22848ynM143275a = InterfaceC22848yn.a.m143275a(context);
        qj1 qj1Var = this.f161004a;
        C21287ao c21287ao = (C21287ao) interfaceC22848ynM143275a;
        String strMo134038a = c21287ao.mo134038a();
        qj1Var.getClass();
        qj1.m140084a(builder, "gdpr", strMo134038a);
        qj1 qj1Var2 = this.f161004a;
        String strMo134040b = c21287ao.mo134040b();
        qj1Var2.getClass();
        qj1.m140084a(builder, "gdpr_consent", strMo134040b);
        qj1 qj1Var3 = this.f161004a;
        String strMo134041c = c21287ao.mo134041c();
        qj1Var3.getClass();
        qj1.m140084a(builder, "parsed_purpose_consents", strMo134041c);
        qj1 qj1Var4 = this.f161004a;
        String strM134044f = c21287ao.m134044f();
        qj1Var4.getClass();
        qj1.m140084a(builder, "parsed_vendor_consents", strM134044f);
        qj1 qj1Var5 = this.f161004a;
        Integer numValueOf = Integer.valueOf(c21287ao.m134043e() ? 1 : 0);
        qj1Var5.getClass();
        Intrinsics.m151744j(builder, "builder");
        Intrinsics.m151744j("cmp_present", C14170v8.h.f104159W);
        qj1.m140084a(builder, "cmp_present", numValueOf.toString());
    }
}
