package com.yandex.mobile.ads.impl;

import androidx.media3.common.Player;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class h30 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashSet f153074a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    @Nullable
    private Player f153075b;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Player m136892a() {
        return this.f153075b;
    }

    /* JADX INFO: renamed from: a */
    public final void m136893a(@Nullable Player player) {
        this.f153075b = player;
        Iterator it = this.f153074a.iterator();
        while (it.hasNext()) {
            ((vc1) it.next()).mo138569a(player);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136894a(@NotNull lf1 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f153074a.add(listener);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m136895b() {
        return this.f153075b != null;
    }
}
