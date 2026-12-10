package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class to1<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f158857a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21656g8 f158858b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final so1<T> f158859c;

    public to1(@NotNull C21645g3 adConfiguration, @NotNull InterfaceC21656g8 sizeValidator, @NotNull so1<T> sdkHtmlAdCreateController) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(sizeValidator, "sizeValidator");
        Intrinsics.m151744j(sdkHtmlAdCreateController, "sdkHtmlAdCreateController");
        this.f158857a = adConfiguration;
        this.f158858b = sizeValidator;
        this.f158859c = sdkHtmlAdCreateController;
    }

    /* JADX INFO: renamed from: a */
    public final void m141138a() {
        this.f158859c.mo139199a();
    }

    /* JADX INFO: renamed from: a */
    public final void m141139a(@NotNull Context context, @NotNull C21976l7<String> adResponse, @NotNull uo1<T> creationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(creationListener, "creationListener");
        String strM138399E = adResponse.m138399E();
        ms1 ms1VarM138403I = adResponse.m138403I();
        boolean zMo135791a = this.f158858b.mo135791a(context, ms1VarM138403I);
        ms1 ms1VarM136574r = this.f158857a.m136574r();
        if (!zMo135791a) {
            creationListener.mo138292a(C22485t6.m141001i());
            return;
        }
        if (ms1VarM136574r == null) {
            creationListener.mo138292a(C22485t6.m141003k());
            return;
        }
        if (!os1.m139534a(context, adResponse, ms1VarM138403I, this.f158858b, ms1VarM136574r)) {
            creationListener.mo138292a(C22485t6.m140990a(ms1VarM136574r.mo138967c(context), ms1VarM136574r.mo138964a(context), ms1VarM138403I.getWidth(), ms1VarM138403I.getHeight(), w92.m142373c(context), w92.m142371b(context)));
            return;
        }
        if (strM138399E == null || StringsKt.m158041n0(strM138399E)) {
            creationListener.mo138292a(C22485t6.m141001i());
        } else {
            if (!C21850j9.m137714a(context)) {
                creationListener.mo138292a(C22485t6.m141016x());
                return;
            }
            try {
                this.f158859c.mo139200a(adResponse, ms1VarM136574r, strM138399E, creationListener);
            } catch (rb2 unused) {
                creationListener.mo138292a(C22485t6.m141015w());
            }
        }
    }
}
