package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ao1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f150018b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile ao1 f150019c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f150020d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final HashMap f150021a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ao1$a */
    /* JADX INFO: loaded from: classes14.dex */
    @SourceDebugExtension
    public static final class C21289a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ao1 m134064a() {
            ao1 ao1Var;
            ao1 ao1Var2 = ao1.f150019c;
            if (ao1Var2 != null) {
                return ao1Var2;
            }
            synchronized (ao1.f150018b) {
                ao1Var = ao1.f150019c;
                if (ao1Var == null) {
                    ao1Var = new ao1(0);
                    ao1.f150019c = ao1Var;
                }
            }
            return ao1Var;
        }
    }

    private ao1() {
        this.f150021a = new HashMap();
    }

    public /* synthetic */ ao1(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m134062a(@NotNull Context context, @NotNull un1 sdkConfiguration) {
        HashSet hashSet;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
        synchronized (f150018b) {
            hashSet = new HashSet(this.f150021a.keySet());
            int i3 = wp1.f160607l;
            wp1.C22708a.m142505a().m142489a(context, sdkConfiguration);
            Unit unit = Unit.f175455a;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((jo1) it.next()).mo137814a(context, sdkConfiguration);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134063a(@NotNull wn1 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (f150018b) {
            try {
                if (!this.f150021a.containsKey(listener)) {
                    this.f150021a.put(listener, null);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
