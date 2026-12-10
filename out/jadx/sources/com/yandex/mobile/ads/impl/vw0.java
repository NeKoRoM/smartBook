package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class vw0 {

    /* JADX INFO: renamed from: b */
    @Nullable
    private static vw0 f160336b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f160337c = new Object();

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f160338d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ArrayDeque<uw0> f160339a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vw0$a */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    public static final class C22660a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static vw0 m142255a() {
            vw0 vw0Var;
            vw0 vw0Var2 = vw0.f160336b;
            if (vw0Var2 != null) {
                return vw0Var2;
            }
            synchronized (vw0.f160337c) {
                vw0Var = vw0.f160336b;
                if (vw0Var == null) {
                    vw0Var = new vw0(0);
                    vw0.f160336b = vw0Var;
                }
            }
            return vw0Var;
        }
    }

    private vw0() {
        this.f160339a = new ArrayDeque<>();
    }

    public /* synthetic */ vw0(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m142252a(@NotNull kw0 type, @NotNull String tag, @NotNull String text) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(text, "text");
        if (lw0.f155242a.m138663a()) {
            uw0 uw0Var = new uw0(System.currentTimeMillis(), type.name(), tag, text);
            synchronized (f160337c) {
                try {
                    if (this.f160339a.size() > 5000) {
                        this.f160339a.removeFirst();
                    }
                    this.f160339a.add(uw0Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m142253c() {
        synchronized (f160337c) {
            this.f160339a.clear();
            Unit unit = Unit.f175455a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<uw0> m142254d() {
        List<uw0> listO1;
        synchronized (f160337c) {
            listO1 = CollectionsKt.m151137o1(this.f160339a);
        }
        return listO1;
    }
}
