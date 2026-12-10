package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Ed */
/* JADX INFO: loaded from: classes12.dex */
public class C19957Ed {

    /* JADX INFO: renamed from: a */
    public final long f145071a;

    /* JADX INFO: renamed from: b */
    public final boolean f145072b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final List<C20181Nc> f145073c;

    public C19957Ed(long j3, boolean z2, @Nullable List<C20181Nc> list) {
        this.f145071a = j3;
        this.f145072b = z2;
        this.f145073c = list;
    }

    public String toString() {
        return "WakeupConfig{collectionDuration=" + this.f145071a + ", aggressiveRelaunch=" + this.f145072b + ", collectionIntervalRanges=" + this.f145073c + '}';
    }
}
