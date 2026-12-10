package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Af */
/* JADX INFO: loaded from: classes14.dex */
public final class C23345Af implements InterfaceC24500uf {

    /* JADX INFO: renamed from: a */
    public final boolean f162953a;

    /* JADX INFO: renamed from: b */
    public final C23663Nh f162954b;

    /* JADX INFO: renamed from: c */
    public final C24291me f162955c;

    /* JADX INFO: renamed from: d */
    public final C23557J7 f162956d;

    /* JADX INFO: renamed from: e */
    public final C23541If f162957e;

    /* JADX INFO: renamed from: f */
    public final Handler f162958f;

    public C23345Af(C23663Nh c23663Nh, C24291me c24291me, @NonNull Handler handler) {
        this(c23663Nh, c24291me, handler, c24291me.m145506s());
    }

    public C23345Af(C23663Nh c23663Nh, C24291me c24291me, Handler handler, boolean z2) {
        this(c23663Nh, c24291me, handler, z2, new C23557J7(z2), new C23541If());
    }

    public C23345Af(C23663Nh c23663Nh, C24291me c24291me, Handler handler, boolean z2, C23557J7 c23557j7, C23541If c23541If) {
        this.f162954b = c23663Nh;
        this.f162955c = c24291me;
        this.f162953a = z2;
        this.f162956d = c23557j7;
        this.f162957e = c23541If;
        this.f162958f = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m143949a() {
        if (this.f162953a) {
            return;
        }
        C23663Nh c23663Nh = this.f162954b;
        ResultReceiverC23589Kf resultReceiverC23589Kf = new ResultReceiverC23589Kf(this.f162958f, this);
        c23663Nh.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.referrer.common.ReferrerResultReceiver", resultReceiverC23589Kf);
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4("", "", 4098, 0, anonymousInstance);
        c23988b4.f163870m = bundle;
        C23793T4 c23793t4 = c23663Nh.f163619a;
        c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23793t4), c23793t4, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m143950a(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        try {
            C23557J7 c23557j7 = this.f162956d;
            c23557j7.f163431b = deferredDeeplinkListener;
            if (c23557j7.f163430a) {
                c23557j7.m144280a(1);
            } else {
                c23557j7.m144279a();
            }
            this.f162955c.m145508u();
        } catch (Throwable th) {
            this.f162955c.m145508u();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m143951a(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        try {
            C23557J7 c23557j7 = this.f162956d;
            c23557j7.f163432c = deferredDeeplinkParametersListener;
            if (c23557j7.f163430a) {
                c23557j7.m144280a(1);
            } else {
                c23557j7.m144279a();
            }
            this.f162955c.m145508u();
        } catch (Throwable th) {
            this.f162955c.m145508u();
            throw th;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24500uf
    /* JADX INFO: renamed from: a */
    public final void mo143952a(@Nullable C23445Ef c23445Ef) {
        String str = c23445Ef == null ? null : c23445Ef.f163173a;
        if (this.f162953a) {
            return;
        }
        synchronized (this) {
            C23557J7 c23557j7 = this.f162956d;
            this.f162957e.getClass();
            c23557j7.f163433d = C23541If.m144257a(str);
            c23557j7.m144279a();
        }
    }
}
