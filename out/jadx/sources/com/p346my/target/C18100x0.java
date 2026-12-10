package com.p346my.target;

import com.json.mediationsdk.metadata.C13781a;
import okio.Segment;

/* JADX INFO: renamed from: com.my.target.x0 */
/* JADX INFO: loaded from: classes5.dex */
public class C18100x0 {

    /* JADX INFO: renamed from: p */
    public static final C18100x0 f129429p = new C18100x0(4096);

    /* JADX INFO: renamed from: q */
    public static final C18100x0 f129430q = new C18100x0(64);

    /* JADX INFO: renamed from: a */
    public final boolean f129431a;

    /* JADX INFO: renamed from: b */
    public final boolean f129432b;

    /* JADX INFO: renamed from: c */
    public final boolean f129433c;

    /* JADX INFO: renamed from: d */
    public final boolean f129434d;

    /* JADX INFO: renamed from: e */
    public final boolean f129435e;

    /* JADX INFO: renamed from: f */
    public final boolean f129436f;

    /* JADX INFO: renamed from: g */
    public final boolean f129437g;

    /* JADX INFO: renamed from: h */
    public final boolean f129438h;

    /* JADX INFO: renamed from: i */
    public final boolean f129439i;

    /* JADX INFO: renamed from: j */
    public final boolean f129440j;

    /* JADX INFO: renamed from: k */
    public final boolean f129441k;

    /* JADX INFO: renamed from: l */
    public final boolean f129442l;

    /* JADX INFO: renamed from: m */
    public final boolean f129443m;

    /* JADX INFO: renamed from: n */
    public final boolean f129444n;

    /* JADX INFO: renamed from: o */
    public final int f129445o;

    public C18100x0(int i3) {
        this.f129445o = i3;
        this.f129431a = (i3 & 1) == 1;
        this.f129432b = (i3 & 2) == 2;
        this.f129433c = (i3 & 4) == 4;
        this.f129434d = (i3 & 8) == 8;
        this.f129435e = (i3 & 16) == 16;
        this.f129436f = (i3 & 32) == 32;
        this.f129437g = (i3 & 64) == 64;
        this.f129438h = (i3 & 128) == 128;
        this.f129439i = (i3 & 256) == 256;
        this.f129440j = (i3 & 512) == 512;
        this.f129441k = (i3 & 1024) == 1024;
        this.f129442l = (i3 & C13781a.f101803n) == 2048;
        this.f129443m = (i3 & 4096) == 4096;
        this.f129444n = (i3 & Segment.SIZE) == 8192;
    }

    /* JADX INFO: renamed from: a */
    public static C18100x0 m118191a(int i3) {
        return new C18100x0(i3);
    }

    /* JADX INFO: renamed from: a */
    public int m118192a() {
        return this.f129445o;
    }
}
