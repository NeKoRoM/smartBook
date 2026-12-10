package com.mbridge.msdk.click.p232a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

/* JADX INFO: renamed from: com.mbridge.msdk.click.a.b */
/* JADX INFO: loaded from: classes13.dex */
public final class C16187b {

    /* JADX INFO: renamed from: a */
    public static int f121957a = 0;

    /* JADX INFO: renamed from: b */
    public static int f121958b = 1;

    /* JADX INFO: renamed from: c */
    private String f121959c;

    /* JADX INFO: renamed from: d */
    private int f121960d;

    /* JADX INFO: renamed from: e */
    private HashSet<String> f121961e = new HashSet<>();

    /* JADX INFO: renamed from: f */
    private long f121962f = System.currentTimeMillis();

    /* JADX INFO: renamed from: g */
    private CampaignEx f121963g;

    /* JADX INFO: renamed from: h */
    private String f121964h;

    /* JADX INFO: renamed from: i */
    private int f121965i;

    /* JADX INFO: renamed from: j */
    private boolean f121966j;

    /* JADX INFO: renamed from: k */
    private boolean f121967k;

    /* JADX INFO: renamed from: l */
    private int f121968l;

    public C16187b(String str, String str2) {
        this.f121959c = str;
        m111582b(str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m111576a(int i3) {
        this.f121968l = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111577a(CampaignEx campaignEx) {
        this.f121963g = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m111578a(String str) {
        this.f121964h = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m111579a(boolean z2) {
        this.f121966j = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m111580a() {
        return this.f121966j;
    }

    /* JADX INFO: renamed from: b */
    public final void m111581b(int i3) {
        this.f121965i = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m111582b(String str) {
        this.f121960d++;
        this.f121961e.add(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m111583b(boolean z2) {
        this.f121967k = z2;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m111584b() {
        return this.f121967k;
    }

    /* JADX INFO: renamed from: c */
    public final int m111585c() {
        return this.f121968l;
    }

    /* JADX INFO: renamed from: d */
    public final int m111586d() {
        return this.f121965i;
    }

    /* JADX INFO: renamed from: e */
    public final String m111587e() {
        return this.f121964h;
    }

    /* JADX INFO: renamed from: f */
    public final CampaignEx m111588f() {
        return this.f121963g;
    }

    /* JADX INFO: renamed from: g */
    public final String m111589g() {
        return this.f121959c;
    }

    /* JADX INFO: renamed from: h */
    public final int m111590h() {
        return this.f121960d;
    }

    /* JADX INFO: renamed from: i */
    public final HashSet<String> m111591i() {
        return this.f121961e;
    }

    /* JADX INFO: renamed from: j */
    public final long m111592j() {
        return this.f121962f;
    }
}
