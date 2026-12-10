package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes11.dex */
public class WebReqTag {

    /* JADX INFO: renamed from: a */
    private int f68540a;

    /* JADX INFO: renamed from: b */
    private Session f68541b;

    /* JADX INFO: renamed from: c */
    private String f68542c;

    /* JADX INFO: renamed from: d */
    private long f68543d;

    /* JADX INFO: renamed from: e */
    private long f68544e;

    /* JADX INFO: renamed from: f */
    private int f68545f;

    public WebReqTag(int i3, Session session, String str, long j3, long j4, int i4) {
        this.f68540a = i3;
        this.f68541b = session;
        this.f68542c = str;
        this.f68543d = j3;
        this.f68544e = j4;
        this.f68545f = i4;
    }

    public WebReqTag(long j3, int i3, Session session) {
        this(i3, session, AdkSettings.f68347k, j3, Thread.currentThread().getId(), Utility.m61494c());
    }

    /* JADX INFO: renamed from: a */
    public static String m61063a(URLConnection uRLConnection) {
        if (uRLConnection == null) {
            return null;
        }
        try {
            return uRLConnection.getRequestProperty(Dynatrace.m61040e());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public long m61064b() {
        return this.f68543d;
    }

    /* JADX INFO: renamed from: c */
    public Session m61065c() {
        return this.f68541b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m61066d(String str) {
        if (str == null) {
            return false;
        }
        return toString().equals(str);
    }

    public String toString() {
        return "MT_3_" + this.f68540a + "_" + this.f68541b.f68765b + "_" + this.f68541b.f68766c + "-" + this.f68541b.f68767d + "_" + this.f68542c + "_" + this.f68543d + "_" + this.f68544e + "_" + this.f68545f;
    }
}
