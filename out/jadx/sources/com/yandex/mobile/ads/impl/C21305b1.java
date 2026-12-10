package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21305b1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final HashSet<InterfaceC21763i1> f150168a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final HashSet<InterfaceC21382c1> f150169b;

    /* JADX INFO: renamed from: c */
    private int f150170c;

    public C21305b1(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f150168a = new HashSet<>();
        this.f150169b = new HashSet<>();
        this.f150170c = m134146a(context);
    }

    /* JADX INFO: renamed from: a */
    private static int m134146a(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    /* JADX INFO: renamed from: a */
    public final void m134147a() {
        Iterator<InterfaceC21382c1> it = this.f150169b.iterator();
        while (it.hasNext()) {
            it.next().mo134621b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134148a(@NotNull Configuration config) {
        Intrinsics.m151744j(config, "config");
        int i3 = config.orientation;
        if (i3 != this.f150170c) {
            Iterator<InterfaceC21763i1> it = this.f150168a.iterator();
            while (it.hasNext()) {
                it.next().m137179a();
            }
            this.f150170c = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134149a(@NotNull InterfaceC21382c1 focusListener) {
        Intrinsics.m151744j(focusListener, "focusListener");
        this.f150169b.add(focusListener);
    }

    /* JADX INFO: renamed from: b */
    public final void m134150b() {
        Iterator<InterfaceC21382c1> it = this.f150169b.iterator();
        while (it.hasNext()) {
            it.next().mo134620a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m134151b(@NotNull InterfaceC21382c1 focusListener) {
        Intrinsics.m151744j(focusListener, "focusListener");
        this.f150169b.remove(focusListener);
    }
}
