package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class jk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v52 f154230a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22577uq f154231b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i42<tj0> f154232c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final oj0 f154233d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk0(v52 v52Var, C22577uq c22577uq, i42 i42Var) {
        this(v52Var, c22577uq, i42Var, oj0.C22192a.m139485a());
        int i3 = oj0.f156346f;
    }

    public jk0(@NotNull v52 statusController, @NotNull C22577uq adBreak, @NotNull i42<tj0> videoAdInfo, @NotNull oj0 instreamSettings) {
        Intrinsics.m151744j(statusController, "statusController");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(instreamSettings, "instreamSettings");
        this.f154230a = statusController;
        this.f154231b = adBreak;
        this.f154232c = videoAdInfo;
        this.f154233d = instreamSettings;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137792a() {
        u52 u52Var;
        e52 e52VarM141110b = this.f154232c.m137222d().m141110b();
        if (!this.f154233d.m139482c() || e52VarM141110b.m135698a() <= 1) {
            String strM141652e = this.f154231b.m141652e();
            int iHashCode = strM141652e.hashCode();
            if (iHashCode == -1183812830 ? strM141652e.equals(InstreamAdBreakType.INROLL) : iHashCode == 830323571 ? strM141652e.equals(InstreamAdBreakType.PAUSEROLL) : iHashCode == 1055572677 && strM141652e.equals(InstreamAdBreakType.MIDROLL)) {
                u52Var = e52VarM141110b.m135698a() == 1 ? u52.f159126e : u52.f159124c;
            } else {
                u52Var = u52.f159124c;
            }
        } else {
            u52Var = u52.f159126e;
        }
        return this.f154230a.m141914a(u52Var);
    }
}
