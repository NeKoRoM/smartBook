package com.yandex.mobile.ads.impl;

import java.io.IOException;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface n20 {
    @Nullable
    /* JADX INFO: renamed from: a */
    ik1.C21802a mo134336a(boolean z2) throws IOException;

    @NotNull
    /* JADX INFO: renamed from: a */
    Sink mo134337a(@NotNull lj1 lj1Var, long j3) throws IOException;

    @NotNull
    /* JADX INFO: renamed from: a */
    Source mo134338a(@NotNull ik1 ik1Var) throws IOException;

    /* JADX INFO: renamed from: a */
    void mo134339a() throws IOException;

    /* JADX INFO: renamed from: a */
    void mo134340a(@NotNull lj1 lj1Var) throws IOException;

    /* JADX INFO: renamed from: b */
    long mo134342b(@NotNull ik1 ik1Var) throws IOException;

    /* JADX INFO: renamed from: b */
    void mo134343b() throws IOException;

    @NotNull
    /* JADX INFO: renamed from: c */
    ph1 mo134344c();

    void cancel();
}
