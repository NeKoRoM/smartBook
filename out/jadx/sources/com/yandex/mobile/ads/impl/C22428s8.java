package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s8 */
/* JADX INFO: loaded from: classes.dex */
public final class C22428s8 {

    /* JADX INFO: renamed from: c */
    private static final ExecutorService f158251c = Executors.newCachedThreadPool(new ez0(ez0.f152212b));

    /* JADX INFO: renamed from: a */
    @NotNull
    private C21645g3 f158252a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f158253b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s8$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f158254b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final k12 f158255c;

        public a(@NotNull String url, @NotNull k12 tracker) {
            Intrinsics.m151744j(url, "url");
            Intrinsics.m151744j(tracker, "tracker");
            this.f158254b = url;
            this.f158255c = tracker;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f158254b.length() > 0) {
                this.f158255c.mo135443a(this.f158254b);
            }
        }
    }

    public C22428s8(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f158252a = adConfiguration;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f158253b = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public final void m140665a(@Nullable String str) {
        mb1 mb1Var = new mb1(this.f158253b);
        if (str == null || str.length() <= 0) {
            return;
        }
        f158251c.execute(new a(str, mb1Var));
    }

    /* JADX INFO: renamed from: a */
    public final void m140666a(@Nullable String str, @NotNull cx1 handler, @NotNull ij1 reporter) {
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(reporter, "reporter");
        Context context = this.f158253b;
        de1 de1Var = new de1(context, reporter, handler, new i12(context));
        if (str == null || str.length() <= 0) {
            return;
        }
        f158251c.execute(new a(str, de1Var));
    }

    /* JADX INFO: renamed from: a */
    public final void m140667a(@Nullable String str, @NotNull C21976l7 adResponse, @NotNull C22103n1 handler) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(handler, "handler");
        m140666a(str, handler, new C22634vm(this.f158253b, adResponse, this.f158252a, null));
    }
}
