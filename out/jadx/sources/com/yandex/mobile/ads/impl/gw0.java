package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class gw0 {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final Object f152999f = new Object();

    /* JADX INFO: renamed from: g */
    @Nullable
    private static volatile gw0 f153000g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f153001h = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bw0 f153002a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fw0 f153003b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final xo1 f153004c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final lo1 f153005d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private EnumC21702c f153006e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gw0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C21700a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static gw0 m136850a(@NotNull lo1 sdkEnvironmentModule) {
            Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
            if (gw0.f153000g == null) {
                synchronized (gw0.f152999f) {
                    try {
                        if (gw0.f153000g == null) {
                            gw0.f153000g = new gw0(new bw0(new cw0()), new fw0(), new xo1(), sdkEnvironmentModule);
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            gw0 gw0Var = gw0.f153000g;
            if (gw0Var != null) {
                return gw0Var;
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gw0$b */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    private final class C21701b implements yo1.InterfaceC22851a {
        public C21701b() {
        }

        @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
        /* JADX INFO: renamed from: a */
        public final void mo135529a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            Object obj = gw0.f152999f;
            gw0 gw0Var = gw0.this;
            synchronized (obj) {
                gw0Var.f153006e = EnumC21702c.f153008b;
                Unit unit = Unit.f175455a;
            }
            gw0.this.f153003b.m136471a();
        }

        @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
        /* JADX INFO: renamed from: a */
        public final void mo135530a(@NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration) {
            Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
            Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
            Object obj = gw0.f152999f;
            gw0 gw0Var = gw0.this;
            synchronized (obj) {
                gw0Var.f153006e = EnumC21702c.f153010d;
                Unit unit = Unit.f175455a;
            }
            gw0.this.f153003b.m136471a();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.gw0$c[], still in use, count: 1, list:
      (r6v2 com.yandex.mobile.ads.impl.gw0$c[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.gw0$c[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gw0$c */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class EnumC21702c {
        f153008b,
        f153009c,
        f153010d;

        static {
            EnumEntriesKt.m151454a(enumC21702cArr);
        }

        private EnumC21702c() {
            super(str, i);
        }

        public static EnumC21702c valueOf(String str) {
            return (EnumC21702c) Enum.valueOf(EnumC21702c.class, str);
        }

        public static EnumC21702c[] values() {
            return (EnumC21702c[]) f153011e.clone();
        }
    }

    /* synthetic */ gw0(bw0 bw0Var, fw0 fw0Var, xo1 xo1Var, lo1 lo1Var) {
        this(bw0Var, fw0Var, xo1Var, lo1Var, EnumC21702c.f153008b);
    }

    private gw0(bw0 bw0Var, fw0 fw0Var, xo1 xo1Var, lo1 lo1Var, EnumC21702c enumC21702c) {
        this.f153002a = bw0Var;
        this.f153003b = fw0Var;
        this.f153004c = xo1Var;
        this.f153005d = lo1Var;
        this.f153006e = enumC21702c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136841a(gw0 this$0, Context context, InterfaceC22393rq initializationListener) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(initializationListener, "$initializationListener");
        this$0.m136845b(context, initializationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136843a(InterfaceC22393rq initializationListener) {
        Intrinsics.m151744j(initializationListener, "$initializationListener");
        initializationListener.onInitializationCompleted();
    }

    /* JADX INFO: renamed from: b */
    private final void m136845b(Context context, final InterfaceC22393rq interfaceC22393rq) {
        boolean z2;
        boolean z3;
        synchronized (f152999f) {
            try {
                ug0 ug0Var = new ug0(this.f153002a, interfaceC22393rq);
                z2 = true;
                z3 = false;
                if (this.f153006e != EnumC21702c.f153010d) {
                    this.f153003b.m136472a(ug0Var);
                    if (this.f153006e == EnumC21702c.f153008b) {
                        this.f153006e = EnumC21702c.f153009c;
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.f153002a.m134635b(new Runnable() { // from class: com.yandex.mobile.ads.impl.yk2
                @Override // java.lang.Runnable
                public final void run() {
                    gw0.m136843a(interfaceC22393rq);
                }
            });
        }
        if (z3) {
            this.f153002a.m134634a(this.f153004c.m142809a(context, this.f153005d, new C21701b()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136849a(@NotNull final Context context, @NotNull final InterfaceC22393rq initializationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(initializationListener, "initializationListener");
        C22219p0.m139723a(context);
        this.f153002a.m134634a(new Runnable() { // from class: com.yandex.mobile.ads.impl.zk2
            @Override // java.lang.Runnable
            public final void run() {
                gw0.m136841a(this.f161952b, context, initializationListener);
            }
        });
    }
}
