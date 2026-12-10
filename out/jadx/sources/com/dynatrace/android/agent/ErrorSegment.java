package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public class ErrorSegment extends CustomSegment {

    /* JADX INFO: renamed from: o */
    protected String f68493o;

    /* JADX INFO: renamed from: p */
    protected String f68494p;

    /* JADX INFO: renamed from: q */
    protected String f68495q;

    /* JADX INFO: renamed from: r */
    protected String f68496r;

    protected ErrorSegment(String str, int i3, EventType eventType, String str2, String str3, String str4, long j3, Session session, int i4, String str5) {
        super(str, i3, eventType, j3, session, i4);
        this.f68493o = str2;
        this.f68494p = str3;
        this.f68495q = str4;
        this.f68496r = str5;
    }

    protected ErrorSegment(String str, String str2, String str3, String str4, long j3, Session session, int i3, String str5) {
        this(str, 6, EventType.f68510r, str2, str3, str4, j3, session, i3, str5);
    }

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
        sb.append(m60977j());
        sb.append("&t0=");
        sb.append(m60984q());
        m60973b(sb, "&rs=", Utility.m61508q(this.f68494p));
        m60973b(sb, "&ev=", Utility.m61508q(this.f68493o));
        m60973b(sb, "&st=", Utility.m61508q(this.f68495q));
        sb.append("&tt=");
        sb.append(this.f68496r);
        return sb;
    }
}
