package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C21235a1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f149675b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile C21235a1 f149676c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f149677d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final HashMap<Long, C22868z0> f149678a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a1$a */
    @SourceDebugExtension
    public static final class a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21235a1 m133670a() {
            C21235a1 c21235a1;
            C21235a1 c21235a2 = C21235a1.f149676c;
            if (c21235a2 != null) {
                return c21235a2;
            }
            synchronized (C21235a1.f149675b) {
                c21235a1 = C21235a1.f149676c;
                if (c21235a1 == null) {
                    c21235a1 = new C21235a1(0);
                    C21235a1.f149676c = c21235a1;
                }
            }
            return c21235a1;
        }
    }

    private C21235a1() {
        this.f149678a = new HashMap<>();
    }

    public /* synthetic */ C21235a1(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22868z0 m133668a(long j3) {
        C22868z0 c22868z0Remove;
        synchronized (f149675b) {
            c22868z0Remove = this.f149678a.remove(Long.valueOf(j3));
        }
        return c22868z0Remove;
    }

    /* JADX INFO: renamed from: a */
    public final void m133669a(long j3, @NotNull C22868z0 adActivityData) {
        Intrinsics.m151744j(adActivityData, "adActivityData");
        synchronized (f149675b) {
            this.f149678a.put(Long.valueOf(j3), adActivityData);
        }
    }
}
