package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yn */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC22848yn {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final a f161488a = a.f161489a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yn$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a {

        /* JADX INFO: renamed from: b */
        @Nullable
        private static volatile C21287ao f161490b;

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f161489a = new a();

        /* JADX INFO: renamed from: c */
        @NotNull
        private static final Object f161491c = new Object();

        private a() {
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static InterfaceC22848yn m143275a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            if (f161490b == null) {
                synchronized (f161491c) {
                    try {
                        if (f161490b == null) {
                            f161490b = C22900zn.m143597a(context);
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C21287ao c21287ao = f161490b;
            if (c21287ao != null) {
                return c21287ao;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    String mo134038a();

    @Nullable
    /* JADX INFO: renamed from: b */
    String mo134040b();

    @Nullable
    /* JADX INFO: renamed from: c */
    String mo134041c();
}
