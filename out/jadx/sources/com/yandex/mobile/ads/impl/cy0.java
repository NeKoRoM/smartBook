package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@MainThread
public final class cy0 {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C21437a f151180c = new C21437a(0);

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile cy0 f151181d;

    /* JADX INFO: renamed from: a */
    private final int f151182a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakHashMap<fq0, vx0> f151183b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cy0$a */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public static final class C21437a {
        private C21437a() {
        }

        public /* synthetic */ C21437a(int i3) {
            this();
        }

        @AnyThread
        @NotNull
        /* JADX INFO: renamed from: a */
        public final cy0 m135121a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            cy0 cy0Var = cy0.f151181d;
            if (cy0Var == null) {
                synchronized (this) {
                    try {
                        cy0Var = cy0.f151181d;
                        if (cy0Var == null) {
                            int i3 = wp1.f160607l;
                            un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
                            cy0 cy0Var2 = new cy0(un1VarM142488a != null ? un1VarM142488a.m141564z() : 0, 0);
                            cy0.f151181d = cy0Var2;
                            cy0Var = cy0Var2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return cy0Var;
        }
    }

    private cy0(int i3) {
        this.f151182a = i3;
        this.f151183b = new WeakHashMap<>();
    }

    public /* synthetic */ cy0(int i3, int i4) {
        this(i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m135117a(@NotNull vx0 mraidWebView, @NotNull fq0 media) {
        Intrinsics.m151744j(media, "media");
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
        if (this.f151183b.size() < this.f151182a) {
            this.f151183b.put(media, mraidWebView);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m135118a(@NotNull fq0 media) {
        Intrinsics.m151744j(media, "media");
        return this.f151183b.containsKey(media);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final vx0 m135119b(@NotNull fq0 media) {
        Intrinsics.m151744j(media, "media");
        return this.f151183b.remove(media);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m135120b() {
        return this.f151183b.size() == this.f151182a;
    }
}
