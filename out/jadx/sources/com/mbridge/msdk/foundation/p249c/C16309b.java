package com.mbridge.msdk.foundation.p249c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.MBridgeIds;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.c.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C16309b implements Serializable {

    /* JADX INFO: renamed from: a */
    private int f122693a;

    /* JADX INFO: renamed from: b */
    private int f122694b;

    /* JADX INFO: renamed from: c */
    private String f122695c;

    /* JADX INFO: renamed from: d */
    private Throwable f122696d;

    /* JADX INFO: renamed from: e */
    private CampaignEx f122697e;

    /* JADX INFO: renamed from: f */
    private MBridgeIds f122698f;

    /* JADX INFO: renamed from: g */
    private String f122699g;

    /* JADX INFO: renamed from: h */
    private String f122700h;

    /* JADX INFO: renamed from: i */
    private boolean f122701i;

    /* JADX INFO: renamed from: j */
    private int f122702j = -1;

    /* JADX INFO: renamed from: k */
    private String f122703k;

    /* JADX INFO: renamed from: l */
    private HashMap<Object, Object> f122704l;

    /* JADX INFO: renamed from: m */
    private int f122705m;

    /* JADX INFO: renamed from: n */
    private String f122706n;

    /* JADX INFO: renamed from: o */
    private String f122707o;

    /* JADX INFO: renamed from: p */
    private String f122708p;

    /* JADX INFO: renamed from: q */
    private boolean f122709q;

    public C16309b(int i3) {
        this.f122693a = i3;
        this.f122694b = C16308a.m111941b(i3);
    }

    public C16309b(int i3, int i4, String str) {
        if (TextUtils.isEmpty(str)) {
            this.f122695c = C16308a.m111939a(i4);
        } else {
            m111948a("his_reason", str);
            this.f122695c = str;
        }
        this.f122705m = i3;
        this.f122694b = C16308a.m111941b(i4);
    }

    public C16309b(int i3, String str) {
        this.f122693a = i3;
        if (!TextUtils.isEmpty(str)) {
            m111948a("his_reason", str);
        }
        this.f122695c = str;
        this.f122694b = C16308a.m111941b(i3);
    }

    /* JADX INFO: renamed from: a */
    public final int m111943a() {
        return this.f122693a;
    }

    /* JADX INFO: renamed from: a */
    public final Object m111944a(Object obj) {
        HashMap<Object, Object> map = this.f122704l;
        if (map != null && map.containsKey(obj)) {
            return this.f122704l.get(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m111945a(int i3) {
        this.f122702j = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m111946a(CampaignEx campaignEx) {
        this.f122697e = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m111947a(MBridgeIds mBridgeIds) {
        this.f122698f = mBridgeIds;
    }

    /* JADX INFO: renamed from: a */
    public final void m111948a(Object obj, Object obj2) {
        if (this.f122704l == null) {
            this.f122704l = new HashMap<>();
        }
        this.f122704l.put(obj, obj2);
    }

    /* JADX INFO: renamed from: a */
    public final void m111949a(String str) {
        this.f122695c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m111950a(Throwable th) {
        this.f122696d = th;
    }

    /* JADX INFO: renamed from: a */
    public final void m111951a(boolean z2) {
        this.f122701i = z2;
    }

    /* JADX INFO: renamed from: b */
    public final String m111952b() {
        int i3;
        String strM111939a = !TextUtils.isEmpty(this.f122695c) ? this.f122695c : "";
        if (TextUtils.isEmpty(strM111939a) && (i3 = this.f122693a) != -1) {
            strM111939a = C16308a.m111939a(i3);
        }
        Throwable th = this.f122696d;
        if (th == null) {
            return strM111939a;
        }
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return strM111939a;
        }
        return strM111939a + " # " + message;
    }

    /* JADX INFO: renamed from: b */
    public final void m111953b(String str) {
        this.f122700h = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m111954b(boolean z2) {
        this.f122709q = z2;
    }

    /* JADX INFO: renamed from: c */
    public final CampaignEx m111955c() {
        return this.f122697e;
    }

    /* JADX INFO: renamed from: c */
    public final void m111956c(String str) {
        this.f122703k = str;
    }

    /* JADX INFO: renamed from: d */
    public final MBridgeIds m111957d() {
        if (this.f122698f == null) {
            this.f122698f = new MBridgeIds();
        }
        return this.f122698f;
    }

    /* JADX INFO: renamed from: d */
    public final void m111958d(String str) {
        this.f122706n = str;
    }

    /* JADX INFO: renamed from: e */
    public final int m111959e() {
        return this.f122694b;
    }

    /* JADX INFO: renamed from: e */
    public final void m111960e(String str) {
        this.f122707o = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m111961f() {
        return this.f122700h;
    }

    /* JADX INFO: renamed from: f */
    public final void m111962f(String str) {
        this.f122708p = str;
    }

    /* JADX INFO: renamed from: g */
    public final int m111963g() {
        return this.f122702j;
    }

    /* JADX INFO: renamed from: h */
    public final String m111964h() {
        return this.f122703k;
    }

    /* JADX INFO: renamed from: i */
    public final int m111965i() {
        return this.f122705m;
    }

    /* JADX INFO: renamed from: j */
    public final String m111966j() {
        return this.f122706n;
    }

    /* JADX INFO: renamed from: k */
    public final String m111967k() {
        return this.f122707o;
    }

    /* JADX INFO: renamed from: l */
    public final String m111968l() {
        return this.f122708p;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m111969m() {
        return this.f122709q;
    }

    public final String toString() {
        return "MBFailureReason{errorCode=" + this.f122693a + ", errorSubType=" + this.f122694b + ", message='" + this.f122695c + "', cause=" + this.f122696d + ", campaign=" + this.f122697e + ", ids=" + this.f122698f + ", requestId='" + this.f122699g + "', localRequestId='" + this.f122700h + "', isHeaderBidding=" + this.f122701i + ", typeD=" + this.f122702j + ", reasonD='" + this.f122703k + "', extraMap=" + this.f122704l + ", serverErrorCode=" + this.f122705m + ", errorUrl='" + this.f122706n + "', serverErrorResponse='" + this.f122707o + "'}";
    }
}
