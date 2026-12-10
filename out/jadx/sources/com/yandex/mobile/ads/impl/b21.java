package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class b21 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f150182b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile b21 f150183c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f150184d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Map<View, t31> f150185a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b21$a */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public static final class C21307a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static b21 m134173a() {
            b21 b21Var;
            b21 b21Var2 = b21.f150183c;
            if (b21Var2 != null) {
                return b21Var2;
            }
            synchronized (b21.f150182b) {
                b21Var = b21.f150183c;
                if (b21Var == null) {
                    b21Var = new b21(new WeakHashMap());
                    b21.f150183c = b21Var;
                }
            }
            return b21Var;
        }
    }

    public b21(@NotNull Map<View, t31> nativeAdViews) {
        Intrinsics.m151744j(nativeAdViews, "nativeAdViews");
        this.f150185a = nativeAdViews;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final t31 m134170a(@NotNull View view) {
        t31 t31Var;
        Intrinsics.m151744j(view, "view");
        synchronized (f150182b) {
            t31Var = this.f150185a.get(view);
        }
        return t31Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m134171a(@NotNull View view, @NotNull t31 nativeGenericBinder) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(nativeGenericBinder, "nativeGenericBinder");
        synchronized (f150182b) {
            this.f150185a.put(view, nativeGenericBinder);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134172a(@NotNull t31 nativeGenericBinder) {
        boolean z2;
        Intrinsics.m151744j(nativeGenericBinder, "nativeGenericBinder");
        synchronized (f150182b) {
            Iterator<Map.Entry<View, t31>> it = this.f150185a.entrySet().iterator();
            z2 = false;
            while (it.hasNext()) {
                if (it.next().getValue() == nativeGenericBinder) {
                    it.remove();
                    z2 = true;
                }
            }
        }
        return z2;
    }
}
