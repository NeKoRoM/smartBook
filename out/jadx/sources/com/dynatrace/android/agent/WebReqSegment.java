package com.dynatrace.android.agent;

import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes13.dex */
public class WebReqSegment extends CustomSegment {

    /* JADX INFO: renamed from: o */
    protected String f68534o;

    /* JADX INFO: renamed from: p */
    protected int f68535p;

    /* JADX INFO: renamed from: q */
    private long f68536q;

    /* JADX INFO: renamed from: r */
    private long f68537r;

    /* JADX INFO: renamed from: s */
    private long f68538s;

    /* JADX INFO: renamed from: t */
    private String f68539t;

    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(this.f68449j.m61049b());
        sb.append("&na=");
        sb.append(Utility.m61508q(m60978k()));
        sb.append("&it=");
        sb.append(Thread.currentThread().getId());
        sb.append("&pa=");
        sb.append(m60980m());
        sb.append("&s0=");
        sb.append(this.f68446g);
        sb.append("&t0=");
        sb.append(m60984q());
        sb.append("&s1=");
        sb.append(this.f68536q);
        sb.append("&t1=");
        sb.append(m60975h() - m60984q());
        if (this.f68535p > 0) {
            sb.append("&rc=");
            sb.append(this.f68535p);
        } else if (this.f68534o != null) {
            sb.append("&rc=");
            sb.append(Utility.m61508q(this.f68534o));
        }
        if (this.f68537r >= 0 && this.f68538s >= 0) {
            sb.append("&bs=");
            sb.append(this.f68537r);
            sb.append("&br=");
            sb.append(this.f68538s);
        }
        if (this.f68539t != null) {
            sb.append("&si=");
            sb.append(Utility.m61508q(this.f68539t));
        }
        return sb;
    }
}
