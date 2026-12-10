package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class u81 {

    /* JADX INFO: renamed from: a */
    private final Context f159146a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final w81 f159147b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final uj1 f159148c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final wp1 f159149d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u81$a */
    /* JADX INFO: loaded from: classes7.dex */
    private final class C22546a implements kk1.InterfaceC21939b<String>, kk1.InterfaceC21938a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f159150a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final l32 f159151b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ u81 f159152c;

        public C22546a(u81 u81Var, @NotNull String omSdkControllerUrl, @NotNull l32 listener) {
            Intrinsics.m151744j(omSdkControllerUrl, "omSdkControllerUrl");
            Intrinsics.m151744j(listener, "listener");
            this.f159152c = u81Var;
            this.f159150a = omSdkControllerUrl;
            this.f159151b = listener;
        }

        @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
        /* JADX INFO: renamed from: a */
        public final void mo133953a(@NotNull sa2 error) {
            Intrinsics.m151744j(error, "error");
            this.f159151b.mo135689b();
        }

        @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
        /* JADX INFO: renamed from: a */
        public final void mo133680a(Object obj) {
            String response = (String) obj;
            Intrinsics.m151744j(response, "response");
            this.f159152c.f159147b.m142353a(response);
            this.f159152c.f159147b.m142355b(this.f159150a);
            this.f159151b.mo135689b();
        }
    }

    public u81(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f159146a = context.getApplicationContext();
        this.f159147b = x81.m142680a(context);
        int i3 = uj1.f159247c;
        this.f159148c = uj1.C22563a.m141448a();
        int i4 = wp1.f160607l;
        this.f159149d = wp1.C22708a.m142505a();
    }

    /* JADX INFO: renamed from: a */
    public final void m141369a() {
        uj1 uj1Var = this.f159148c;
        Context appContext = this.f159146a;
        Intrinsics.m151743i(appContext, "appContext");
        uj1Var.getClass();
        uj1.m141443a(appContext, "om_sdk_js_request_tag");
    }

    /* JADX INFO: renamed from: a */
    public final void m141370a(@NotNull l32 listener) {
        Intrinsics.m151744j(listener, "listener");
        wp1 wp1Var = this.f159149d;
        Context appContext = this.f159146a;
        Intrinsics.m151743i(appContext, "appContext");
        un1 un1VarM142488a = wp1Var.m142488a(appContext);
        String strM141496A = un1VarM142488a != null ? un1VarM142488a.m141496A() : null;
        String strM142354b = this.f159147b.m142354b();
        if (strM141496A == null || strM141496A.length() <= 0 || Intrinsics.m151739e(strM141496A, strM142354b)) {
            v81.m141942a(v81.this);
            return;
        }
        C22546a c22546a = new C22546a(this, strM141496A, listener);
        bw1 request = new bw1(strM141496A, c22546a, c22546a);
        request.m138246b((Object) "om_sdk_js_request_tag");
        uj1 uj1Var = this.f159148c;
        Context context = this.f159146a;
        Intrinsics.m151743i(context, "appContext");
        synchronized (uj1Var) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(request, "request");
            n71.m139058a(context).m142443a(request);
        }
    }
}
