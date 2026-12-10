package com.yandex.mobile.ads.impl;

import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class lh1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C22005a f155127b = new C22005a(0);

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f155128c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile lh1 f155129d;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final WeakHashMap f155130a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lh1$a */
    /* JADX INFO: loaded from: classes3.dex */
    @SourceDebugExtension
    public static final class C22005a {
        private C22005a() {
        }

        public /* synthetic */ C22005a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final lh1 m138586a() {
            lh1 lh1Var = lh1.f155129d;
            if (lh1Var == null) {
                synchronized (this) {
                    lh1Var = lh1.f155129d;
                    if (lh1Var == null) {
                        lh1Var = new lh1(0);
                        lh1.f155129d = lh1Var;
                    }
                }
            }
            return lh1Var;
        }
    }

    private lh1() {
        this.f155130a = new WeakHashMap();
    }

    public /* synthetic */ lh1(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m138584a(@NotNull kj1<?> request) {
        String str;
        Intrinsics.m151744j(request, "request");
        synchronized (f155128c) {
            str = (String) this.f155130a.get(request);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final void m138585a(@NotNull p01 request, @NotNull String response) {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(response, "response");
        synchronized (f155128c) {
            this.f155130a.put(request, response);
            Unit unit = Unit.f175455a;
        }
    }
}
