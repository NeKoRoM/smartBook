package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ap */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21290ap {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final a f150023a = a.f150024a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ap$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f150024a = new a();

        /* JADX INFO: renamed from: b */
        @NotNull
        private static final Object f150025b = new Object();

        /* JADX INFO: renamed from: c */
        @Nullable
        private static volatile InterfaceC21290ap f150026c;

        private a() {
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static InterfaceC21290ap m134067a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            if (f150026c == null) {
                synchronized (f150025b) {
                    try {
                        if (f150026c == null) {
                            int i3 = co0.f151091b;
                            Intrinsics.m151744j(context, "context");
                            f150026c = new C21357bp(co0.m134981a(context, "YadPreferenceFile"));
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            InterfaceC21290ap interfaceC21290ap = f150026c;
            if (interfaceC21290ap != null) {
                return interfaceC21290ap;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    un1 mo134065a();

    /* JADX INFO: renamed from: a */
    void mo134066a(@NotNull un1 un1Var);
}
