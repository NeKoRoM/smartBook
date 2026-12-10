package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cb */
/* JADX INFO: loaded from: classes10.dex */
public final class C21398cb implements InterfaceC21661gb {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final Object f150866f = new Object();

    /* JADX INFO: renamed from: g */
    @Nullable
    private static volatile C21398cb f150867g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f150868h = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f150869a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21722hb f150870b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21781ib f150871c;

    /* JADX INFO: renamed from: d */
    private boolean f150872d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22093mw f150873e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cb$a */
    @SourceDebugExtension
    public static final class a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21398cb m134801a(@NotNull Context context) {
            C21398cb c21398cb;
            Intrinsics.m151744j(context, "context");
            C21398cb c21398cb2 = C21398cb.f150867g;
            if (c21398cb2 != null) {
                return c21398cb2;
            }
            synchronized (C21398cb.f150866f) {
                c21398cb = C21398cb.f150867g;
                if (c21398cb == null) {
                    c21398cb = new C21398cb(context);
                    C21398cb.f150867g = c21398cb;
                }
            }
            return c21398cb;
        }
    }

    /* synthetic */ C21398cb(Context context) {
        this(new Handler(Looper.getMainLooper()), new C21722hb(), new C21781ib(context), new C21918kb());
    }

    private C21398cb(Handler handler, C21722hb c21722hb, C21781ib c21781ib, C21918kb c21918kb) {
        this.f150869a = handler;
        this.f150870b = c21722hb;
        this.f150871c = c21781ib;
        c21918kb.getClass();
        this.f150873e = C21918kb.m138111a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m134792b(C21398cb this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m134796e();
        this$0.f150870b.m136939a();
    }

    /* JADX INFO: renamed from: d */
    private final void m134795d() {
        this.f150869a.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.bj2
            @Override // java.lang.Runnable
            public final void run() {
                C21398cb.m134792b(this.f150455b);
            }
        }, this.f150873e.m138996a());
    }

    /* JADX INFO: renamed from: e */
    private final void m134796e() {
        synchronized (f150866f) {
            this.f150869a.removeCallbacksAndMessages(null);
            this.f150872d = false;
            Unit unit = Unit.f175455a;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21661gb
    /* JADX INFO: renamed from: a */
    public final void mo134797a() {
        m134796e();
        this.f150870b.m136939a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21661gb
    /* JADX INFO: renamed from: a */
    public final void mo134798a(@NotNull C21320bb advertisingInfoHolder) {
        Intrinsics.m151744j(advertisingInfoHolder, "advertisingInfoHolder");
        m134796e();
        this.f150870b.m136941b(advertisingInfoHolder);
    }

    /* JADX INFO: renamed from: a */
    public final void m134799a(@NotNull InterfaceC21853jb listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f150870b.m136942b(listener);
    }

    /* JADX INFO: renamed from: b */
    public final void m134800b(@NotNull InterfaceC21853jb listener) {
        boolean z2;
        Intrinsics.m151744j(listener, "listener");
        this.f150870b.m136940a(listener);
        synchronized (f150866f) {
            try {
                if (this.f150872d) {
                    z2 = false;
                } else {
                    z2 = true;
                    this.f150872d = true;
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m134795d();
            this.f150871c.m137403a(this);
        }
    }
}
