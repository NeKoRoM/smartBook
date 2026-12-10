package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.Player;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i30 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashSet f153446a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    @Nullable
    private Player f153447b;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Player m137209a() {
        return this.f153447b;
    }

    /* JADX INFO: renamed from: a */
    public final void m137210a(@Nullable Player player) {
        this.f153447b = player;
        Iterator it = this.f153446a.iterator();
        while (it.hasNext()) {
            ((wc1) it.next()).mo138872a(player);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137211a(@NotNull mf1 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f153446a.add(listener);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m137212b() {
        return this.f153447b != null;
    }
}
