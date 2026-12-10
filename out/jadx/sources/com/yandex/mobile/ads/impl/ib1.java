package com.yandex.mobile.ads.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.content.ContextCompat;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class ib1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final C21782a f153703g = new C21782a(0);

    /* JADX INFO: renamed from: h */
    @Nullable
    private static volatile ib1 f153704h;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153705a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wp1 f153706b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hb1 f153707c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final gb1 f153708d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final WeakHashMap<InterfaceC21783b, Object> f153709e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private fb1 f153710f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ib1$a */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class C21782a {
        private C21782a() {
        }

        public /* synthetic */ C21782a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final ib1 m137412a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            ib1 ib1Var = ib1.f153704h;
            if (ib1Var == null) {
                synchronized (this) {
                    Context applicationContext = context.getApplicationContext();
                    int i3 = xn0.f161007f;
                    Executor executorM142804c = xn0.C22772a.m142805a().m142804c();
                    ib1 ib1Var2 = ib1.f153704h;
                    if (ib1Var2 == null) {
                        Intrinsics.m151741g(applicationContext);
                        ib1Var2 = new ib1(applicationContext, executorM142804c);
                        ib1.f153704h = ib1Var2;
                    }
                    ib1Var = ib1Var2;
                }
            }
            return ib1Var;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ib1$b */
    /* JADX INFO: loaded from: classes6.dex */
    public interface InterfaceC21783b {
        /* JADX INFO: renamed from: a */
        void mo133884a(@NotNull fb1 fb1Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* synthetic */ ib1(Context context, Executor executor) {
        this(context, executor, wp1.C22708a.m142505a(), new hb1(context), new gb1());
        int i3 = wp1.f160607l;
    }

    private ib1(Context context, Executor executor, wp1 wp1Var, hb1 hb1Var, gb1 gb1Var) {
        this.f153705a = context;
        this.f153706b = wp1Var;
        this.f153707c = hb1Var;
        this.f153708d = gb1Var;
        this.f153709e = new WeakHashMap<>();
        this.f153710f = fb1.f152343d;
        executor.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.ol2
            @Override // java.lang.Runnable
            public final void run() {
                ib1.m137406a(this.f156373b);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m137405a(fb1 fb1Var) {
        Iterator<InterfaceC21783b> it = this.f153709e.keySet().iterator();
        while (it.hasNext()) {
            it.next().mo133884a(fb1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137406a(ib1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        fb1 fb1VarM136945a = this$0.f153707c.m136945a();
        this$0.f153710f = fb1VarM136945a;
        Objects.toString(fb1VarM136945a);
        dl0.m135499d(new Object[0]);
        try {
            this$0.f153708d.getClass();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            ContextCompat.registerReceiver(this$0.f153705a, this$0, intentFilter, 2);
        } catch (Exception unused) {
            dl0.m135497b(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m137409a(@NotNull InterfaceC21783b callback) {
        Intrinsics.m151744j(callback, "callback");
        this.f153709e.put(callback, null);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m137410b(@NotNull InterfaceC21783b callback) {
        Intrinsics.m151744j(callback, "callback");
        this.f153709e.remove(callback);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m137411b() {
        boolean z2;
        fb1 fb1Var;
        try {
            un1 un1VarM142488a = this.f153706b.m142488a(this.f153705a);
            z2 = true;
            if (un1VarM142488a == null || !un1VarM142488a.m141525b0() ? this.f153710f != fb1.f152343d : (fb1Var = this.f153710f) != fb1.f152341b && fb1Var != fb1.f152343d) {
                z2 = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z2;
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(@NotNull Context context, @NotNull Intent intent) {
        fb1 fb1Var;
        try {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(intent, "intent");
            fb1 fb1Var2 = this.f153710f;
            String action = intent.getAction();
            if (Intrinsics.m151739e(action, "android.intent.action.SCREEN_OFF")) {
                fb1Var = fb1.f152342c;
            } else if (Intrinsics.m151739e(action, "android.intent.action.USER_PRESENT")) {
                fb1Var = fb1.f152343d;
            } else {
                fb1Var = (this.f153710f == fb1.f152343d || !Intrinsics.m151739e(action, "android.intent.action.SCREEN_ON")) ? this.f153710f : fb1.f152341b;
            }
            this.f153710f = fb1Var;
            if (fb1Var2 != fb1Var) {
                m137405a(fb1Var);
                Objects.toString(this.f153710f);
                dl0.m135499d(new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
