package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes12.dex */
public class CrashSegment extends ErrorSegment {

    /* JADX INFO: renamed from: s */
    private boolean f68438s;

    public CrashSegment(String str, String str2, String str3, Session session, int i3, String str4) {
        super(str, 11, EventType.f68511s, str, str2, str3, 0L, session, i3, str4);
        this.f68438s = true;
    }

    /* JADX INFO: renamed from: C */
    public void m60968C(boolean z2) {
        this.f68438s = z2;
    }

    @Override // com.dynatrace.android.agent.ErrorSegment, com.dynatrace.android.agent.CustomSegment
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
        sb.append(0);
        sb.append("&s0=");
        sb.append(this.f68446g);
        sb.append("&t0=");
        sb.append(m60984q());
        m60973b(sb, "&rs=", Utility.m61508q(this.f68494p));
        m60973b(sb, "&st=", Utility.m61508q(this.f68495q));
        sb.append("&tt=");
        sb.append(this.f68496r);
        sb.append("&im=");
        sb.append(this.f68438s ? "1" : "0");
        return sb;
    }
}
