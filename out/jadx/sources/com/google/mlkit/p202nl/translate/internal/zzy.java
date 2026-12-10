package com.google.mlkit.p202nl.translate.internal;

/* JADX INFO: loaded from: classes10.dex */
public final class zzy {

    /* JADX INFO: renamed from: a */
    private double f93633a;

    /* JADX INFO: renamed from: b */
    static /* bridge */ /* synthetic */ void m87978b(zzy zzyVar) {
        double dMax = Math.max(zzyVar.f93633a, 0.5d);
        double d3 = dMax + dMax;
        zzyVar.f93633a = d3;
        if (d3 > 60.0d) {
            zzyVar.f93633a = 60.0d;
            d3 = 60.0d;
        }
        zzyVar.f93633a = d3 + (Math.random() * zzyVar.f93633a);
    }
}
