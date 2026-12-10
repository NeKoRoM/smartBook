package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f154878a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Executor f154879b;

    /* JADX INFO: renamed from: c */
    private final Context f154880c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.l41$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class RunnableC21970a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C21976l7<String> f154881b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final qk1 f154882c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final n41 f154883d;

        public RunnableC21970a(@NotNull Context context, @NotNull hj1 reporter, @NotNull C21976l7<String> adResponse, @NotNull qk1 responseConverterListener, @NotNull n41 nativeResponseParser) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(reporter, "reporter");
            Intrinsics.m151744j(adResponse, "adResponse");
            Intrinsics.m151744j(responseConverterListener, "responseConverterListener");
            Intrinsics.m151744j(nativeResponseParser, "nativeResponseParser");
            this.f154881b = adResponse;
            this.f154882c = responseConverterListener;
            this.f154883d = nativeResponseParser;
        }

        @Override // java.lang.Runnable
        public final void run() {
            s11 s11VarM139027a = this.f154883d.m139027a(this.f154881b);
            if (s11VarM139027a != null) {
                this.f154882c.mo133848a(s11VarM139027a);
            } else {
                this.f154882c.mo133847a(C22485t6.m141001i());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l41(Context context, hj1 hj1Var) {
        this(context, hj1Var, xn0.C22772a.m142805a().m142804c());
        int i3 = xn0.f161007f;
    }

    public l41(@NotNull Context context, @NotNull hj1 reporter, @NotNull Executor executor) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(executor, "executor");
        this.f154878a = reporter;
        this.f154879b = executor;
        this.f154880c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m138381a(@NotNull C21976l7<String> adResponse, @NotNull qk1 responseConverterListener) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(responseConverterListener, "responseConverterListener");
        Context appContext = this.f154880c;
        Intrinsics.m151743i(appContext, "appContext");
        hj1 hj1Var = this.f154878a;
        this.f154879b.execute(new RunnableC21970a(appContext, hj1Var, adResponse, responseConverterListener, new n41(appContext, hj1Var)));
    }
}
