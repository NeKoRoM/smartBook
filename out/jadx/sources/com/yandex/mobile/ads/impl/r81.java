package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class r81 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f157596c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile r81 f157597d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f157598e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a91 f157599a;

    /* JADX INFO: renamed from: b */
    private boolean f157600b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r81$a */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    public static final class C22361a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static r81 m140276a() {
            r81 r81Var;
            r81 r81Var2 = r81.f157597d;
            if (r81Var2 != null) {
                return r81Var2;
            }
            synchronized (r81.f157596c) {
                r81Var = r81.f157597d;
                if (r81Var == null) {
                    r81Var = new r81();
                    r81.f157597d = r81Var;
                }
            }
            return r81Var;
        }
    }

    /* synthetic */ r81() {
        this(new a91());
    }

    private r81(a91 a91Var) {
        this.f157599a = a91Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m140275a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        synchronized (f157596c) {
            try {
                if (this.f157599a.m133871a(context) && !this.f157600b) {
                    d91.m135292a(context);
                    this.f157600b = true;
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
