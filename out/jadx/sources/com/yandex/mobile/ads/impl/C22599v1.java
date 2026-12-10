package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v1 */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C22599v1 {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final Object f159665f = new Object();

    /* JADX INFO: renamed from: g */
    @Nullable
    private static volatile C22599v1 f159666g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f159667h = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wb0 f159668a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21237a2 f159669b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22802y1 f159670c;

    /* JADX INFO: renamed from: d */
    private boolean f159671d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final InterfaceC22725x1 f159672e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C22599v1 m141815a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            if (C22599v1.f159666g == null) {
                synchronized (C22599v1.f159665f) {
                    try {
                        if (C22599v1.f159666g == null) {
                            C22599v1.f159666g = new C22599v1(context, new wb0(context), new C21237a2(context), new C22802y1());
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C22599v1 c22599v1 = C22599v1.f159666g;
            if (c22599v1 != null) {
                return c22599v1;
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    public C22599v1(@NotNull Context context, @NotNull wb0 hostAccessAdBlockerDetectionController, @NotNull C21237a2 adBlockerDetectorRequestPolicyChecker, @NotNull C22802y1 adBlockerDetectorListenerRegistry) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(hostAccessAdBlockerDetectionController, "hostAccessAdBlockerDetectionController");
        Intrinsics.m151744j(adBlockerDetectorRequestPolicyChecker, "adBlockerDetectorRequestPolicyChecker");
        Intrinsics.m151744j(adBlockerDetectorListenerRegistry, "adBlockerDetectorListenerRegistry");
        this.f159668a = hostAccessAdBlockerDetectionController;
        this.f159669b = adBlockerDetectorRequestPolicyChecker;
        this.f159670c = adBlockerDetectorListenerRegistry;
        this.f159672e = new InterfaceC22725x1() { // from class: com.yandex.mobile.ads.impl.zu2
            @Override // com.yandex.mobile.ads.impl.InterfaceC22725x1
            /* JADX INFO: renamed from: a */
            public final void mo141272a() {
                C22599v1.m141811b(this.f162033a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m141811b(C22599v1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        synchronized (f159665f) {
            this$0.f159671d = false;
            Unit unit = Unit.f175455a;
        }
        this$0.f159670c.m142946a();
    }

    /* JADX INFO: renamed from: a */
    public final void m141813a(@NotNull InterfaceC22725x1 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (f159665f) {
            this.f159670c.m142948b(listener);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m141814b(@NotNull InterfaceC22725x1 listener) {
        boolean z2;
        Intrinsics.m151744j(listener, "listener");
        EnumC22870z1 enumC22870z1M133690a = this.f159669b.m133690a();
        if (enumC22870z1M133690a == null) {
            ((C22534u1.a.b) listener).mo141272a();
            return;
        }
        synchronized (f159665f) {
            try {
                if (this.f159671d) {
                    z2 = false;
                } else {
                    z2 = true;
                    this.f159671d = true;
                }
                this.f159670c.m142947a(listener);
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.f159668a.m142383a(this.f159672e, enumC22870z1M133690a);
        }
    }
}
