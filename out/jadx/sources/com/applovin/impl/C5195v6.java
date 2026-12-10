package com.applovin.impl;

import com.applovin.impl.sdk.p038ad.AbstractC4963b;

/* JADX INFO: renamed from: com.applovin.impl.v6 */
/* JADX INFO: loaded from: classes8.dex */
public class C5195v6 {

    /* JADX INFO: renamed from: a */
    private final long f59806a;

    /* JADX INFO: renamed from: b */
    private final Object f59807b;

    /* JADX INFO: renamed from: c */
    private String f59808c;

    /* JADX INFO: renamed from: d */
    private String f59809d;

    public C5195v6(Object obj, long j3) {
        this.f59807b = obj;
        this.f59806a = j3;
        if (obj instanceof AbstractC4963b) {
            AbstractC4963b abstractC4963b = (AbstractC4963b) obj;
            this.f59808c = abstractC4963b.getAdZone().m48377d() != null ? abstractC4963b.getAdZone().m48377d().getLabel() : null;
            this.f59809d = "AppLovin";
        } else if (obj instanceof AbstractC4360fe) {
            AbstractC4360fe abstractC4360fe = (AbstractC4360fe) obj;
            this.f59808c = abstractC4360fe.getFormat().getLabel();
            this.f59809d = abstractC4360fe.getNetworkName();
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m53117a() {
        return this.f59807b;
    }

    /* JADX INFO: renamed from: b */
    public long m53118b() {
        return this.f59806a;
    }

    /* JADX INFO: renamed from: c */
    public String m53119c() {
        String str = this.f59808c;
        return str != null ? str : "Unknown";
    }

    /* JADX INFO: renamed from: d */
    public String m53120d() {
        String str = this.f59809d;
        return str != null ? str : "Unknown";
    }
}
