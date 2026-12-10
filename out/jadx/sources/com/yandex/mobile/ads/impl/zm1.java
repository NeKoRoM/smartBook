package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class zm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ArrayList f161957a;

    public zm1(@NotNull ei0 instreamAdPlaylist) {
        Intrinsics.m151744j(instreamAdPlaylist, "instreamAdPlaylist");
        this.f161957a = m143595a(instreamAdPlaylist);
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList m143595a(ei0 ei0Var) {
        ArrayList arrayList = new ArrayList();
        C22577uq c22577uqM135795c = ei0Var.m135795c();
        if (c22577uqM135795c != null) {
            arrayList.add(new dd1(c22577uqM135795c, 0L));
        }
        arrayList.addAll(ei0Var.m135793a());
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m143596a() {
        return this.f161957a;
    }
}
