package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface vq1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C22648a f160230a = C22648a.f160231a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vq1$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C22648a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ C22648a f160231a = new C22648a();

        /* JADX INFO: renamed from: b */
        @NotNull
        private static final Object f160232b = new Object();

        /* JADX INFO: renamed from: c */
        @Nullable
        private static volatile vq1 f160233c;

        private C22648a() {
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public static vq1 m142217a(@NotNull Context context) {
            vq1 wq1Var;
            Intrinsics.m151744j(context, "context");
            vq1 vq1Var = f160233c;
            if (vq1Var != null) {
                return vq1Var;
            }
            synchronized (f160232b) {
                wq1Var = f160233c;
                if (wq1Var == null) {
                    int i3 = co0.f151091b;
                    Intrinsics.m151744j(context, "context");
                    wq1Var = new wq1(co0.m134981a(context, "YadPreferenceFile"));
                    f160233c = wq1Var;
                }
            }
            return wq1Var;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    String mo142215a();

    /* JADX INFO: renamed from: a */
    void mo142216a(@Nullable String str);
}
