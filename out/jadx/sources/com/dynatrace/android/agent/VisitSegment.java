package com.dynatrace.android.agent;

/* JADX INFO: loaded from: classes9.dex */
public class VisitSegment extends CustomSegment {
    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(this.f68449j.m61049b());
        sb.append("&it=");
        sb.append(Thread.currentThread().getId());
        sb.append("&pa=");
        sb.append(m60980m());
        sb.append("&s0=");
        sb.append(m60977j() + 100);
        sb.append("&t0=");
        sb.append(m60984q());
        return sb;
    }
}
