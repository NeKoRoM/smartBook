package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.entity.n */
/* JADX INFO: loaded from: classes12.dex */
public final class C16390n {

    /* JADX INFO: renamed from: a */
    public static int f123011a = 1;

    /* JADX INFO: renamed from: b */
    public static int f123012b;

    /* JADX INFO: renamed from: A */
    private String f123013A;

    /* JADX INFO: renamed from: B */
    private String f123014B;

    /* JADX INFO: renamed from: C */
    private String f123015C;

    /* JADX INFO: renamed from: D */
    private String f123016D;

    /* JADX INFO: renamed from: E */
    private int f123017E;

    /* JADX INFO: renamed from: F */
    private String f123018F;

    /* JADX INFO: renamed from: G */
    private String f123019G;

    /* JADX INFO: renamed from: I */
    private String f123021I;

    /* JADX INFO: renamed from: J */
    private String f123022J;

    /* JADX INFO: renamed from: K */
    private String f123023K;

    /* JADX INFO: renamed from: L */
    private int f123024L;

    /* JADX INFO: renamed from: M */
    private long f123025M;

    /* JADX INFO: renamed from: N */
    private String f123026N;

    /* JADX INFO: renamed from: O */
    private int f123027O;

    /* JADX INFO: renamed from: d */
    private String f123029d;

    /* JADX INFO: renamed from: e */
    private int f123030e;

    /* JADX INFO: renamed from: g */
    private int f123032g;

    /* JADX INFO: renamed from: h */
    private String f123033h;

    /* JADX INFO: renamed from: i */
    private String f123034i;

    /* JADX INFO: renamed from: j */
    private String f123035j;

    /* JADX INFO: renamed from: k */
    private String f123036k;

    /* JADX INFO: renamed from: l */
    private String f123037l;

    /* JADX INFO: renamed from: m */
    private String f123038m;

    /* JADX INFO: renamed from: n */
    private String f123039n;

    /* JADX INFO: renamed from: o */
    private String f123040o;

    /* JADX INFO: renamed from: p */
    private String f123041p;

    /* JADX INFO: renamed from: q */
    private String f123042q;

    /* JADX INFO: renamed from: r */
    private int f123043r;

    /* JADX INFO: renamed from: s */
    private String f123044s;

    /* JADX INFO: renamed from: t */
    private String f123045t;

    /* JADX INFO: renamed from: u */
    private String f123046u;

    /* JADX INFO: renamed from: w */
    private int f123048w;

    /* JADX INFO: renamed from: x */
    private String f123049x;

    /* JADX INFO: renamed from: y */
    private String f123050y;

    /* JADX INFO: renamed from: z */
    private String f123051z;

    /* JADX INFO: renamed from: c */
    private Map<String, String> f123028c = null;

    /* JADX INFO: renamed from: f */
    private int f123031f = 0;

    /* JADX INFO: renamed from: v */
    private int f123047v = 0;

    /* JADX INFO: renamed from: H */
    private int f123020H = 0;

    public C16390n() {
    }

    public C16390n(Context context, CampaignEx campaignEx, int i3, String str, long j3, int i4) {
        if (i4 == 1 || i4 == 287 || i4 == 94) {
            this.f123044s = "m_download_end";
        } else if (i4 == 95) {
            this.f123044s = "2000025";
        }
        int iM112914m = C16485ab.m112914m(context);
        this.f123048w = iM112914m;
        this.f123049x = C16485ab.m112890a(context, iM112914m);
        this.f123024L = campaignEx.getVideoLength();
        this.f123013A = campaignEx.getRequestId();
        this.f123014B = campaignEx.getRequestIdNotice();
        if (!TextUtils.isEmpty(this.f123050y)) {
            try {
                this.f123050y = URLEncoder.encode(campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl(), C13832nb.f102272N);
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
        }
        this.f123017E = i3;
        this.f123036k = str;
        this.f123025M = j3 == 0 ? campaignEx.getVideoSize() : j3;
    }

    public C16390n(String str) {
        this.f123041p = str;
    }

    public C16390n(String str, int i3, int i4, int i5, int i6, String str2, String str3, int i7, String str4, int i8, String str5) {
        this.f123044s = str;
        this.f123048w = i3;
        this.f123049x = str5;
        this.f123043r = i4;
        this.f123027O = i5;
        this.f123024L = i6;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f123050y = URLEncoder.encode(str2, C13832nb.f102272N);
            }
        } catch (UnsupportedEncodingException e3) {
            e3.printStackTrace();
        }
        this.f123051z = str3;
        this.f123017E = i7;
        this.f123036k = str4;
        this.f123025M = i8;
    }

    public C16390n(String str, int i3, int i4, String str2, int i5, String str3, int i6, String str4) {
        this.f123044s = str;
        this.f123048w = i3;
        this.f123049x = str4;
        this.f123024L = i4;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f123050y = URLEncoder.encode(str2, C13832nb.f102272N);
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
        }
        this.f123017E = i5;
        this.f123036k = str3;
        this.f123025M = i6;
    }

    public C16390n(String str, int i3, String str2, String str3, String str4) {
        this.f123044s = str;
        this.f123049x = str4;
        this.f123048w = i3;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f123050y = URLEncoder.encode(str2, C13832nb.f102272N);
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
        }
        this.f123051z = str3;
    }

    public C16390n(String str, int i3, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f123044s = str;
        this.f123017E = i3;
        this.f123036k = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.f123038m = URLEncoder.encode(str3, C13832nb.f102272N);
            }
        } catch (UnsupportedEncodingException e3) {
            e3.printStackTrace();
        }
        this.f123033h = str4;
        this.f123023K = str5;
        this.f123051z = str6;
        this.f123037l = str7;
        if (Integer.valueOf(str2).intValue() > C16393a.f123064L) {
            this.f123017E = 2;
        }
    }

    public C16390n(String str, String str2, String str3, String str4, String str5, int i3) {
        this.f123044s = str;
        this.f123033h = str2;
        this.f123013A = str3;
        this.f123014B = str4;
        this.f123023K = str5;
        this.f123048w = i3;
    }

    public C16390n(String str, String str2, String str3, String str4, String str5, int i3, int i4, String str6) {
        this.f123044s = str;
        this.f123033h = str2;
        this.f123013A = str3;
        this.f123014B = str4;
        this.f123023K = str5;
        this.f123048w = i3;
        this.f123051z = str6;
        this.f123032g = i4;
    }

    public C16390n(String str, String str2, String str3, String str4, String str5, String str6, int i3, String str7) {
        this.f123044s = str;
        this.f123040o = str2;
        this.f123022J = str3;
        this.f123045t = str4;
        this.f123023K = str5;
        this.f123033h = str6;
        this.f123048w = i3;
        this.f123049x = str7;
    }

    /* JADX INFO: renamed from: A */
    public final int m112410A() {
        return this.f123027O;
    }

    /* JADX INFO: renamed from: B */
    public final int m112411B() {
        return this.f123047v;
    }

    /* JADX INFO: renamed from: C */
    public final int m112412C() {
        return this.f123032g;
    }

    /* JADX INFO: renamed from: D */
    public final String m112413D() {
        return this.f123021I;
    }

    /* JADX INFO: renamed from: E */
    public final String m112414E() {
        return this.f123039n;
    }

    /* JADX INFO: renamed from: F */
    public final int m112415F() {
        return this.f123020H;
    }

    /* JADX INFO: renamed from: a */
    public final String m112416a() {
        return this.f123044s;
    }

    /* JADX INFO: renamed from: a */
    public final void m112417a(int i3) {
        this.f123048w = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m112418a(String str) {
        this.f123044s = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m112419a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.f123028c == null) {
            this.f123028c = new HashMap();
        }
        try {
            this.f123028c.put(str, str2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m112420b() {
        return this.f123015C;
    }

    /* JADX INFO: renamed from: b */
    public final String m112421b(String str, String str2) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.f123028c) == null) {
            return str2;
        }
        try {
            String str3 = map.get(str);
            return TextUtils.isEmpty(str3) ? str2 : str3;
        } catch (Exception unused) {
            return str2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112422b(int i3) {
        this.f123017E = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m112423b(String str) {
        this.f123015C = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m112424c() {
        return this.f123023K;
    }

    /* JADX INFO: renamed from: c */
    public final void m112425c(int i3) {
        this.f123030e = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m112426c(String str) {
        this.f123023K = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m112427d() {
        return this.f123029d;
    }

    /* JADX INFO: renamed from: d */
    public final void m112428d(int i3) {
        this.f123047v = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m112429d(String str) {
        this.f123029d = str;
    }

    /* JADX INFO: renamed from: e */
    public final String m112430e() {
        return this.f123033h;
    }

    /* JADX INFO: renamed from: e */
    public final void m112431e(int i3) {
        this.f123020H = i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m112432e(String str) {
        this.f123033h = str;
    }

    /* JADX INFO: renamed from: f */
    public final String m112433f() {
        return this.f123013A;
    }

    /* JADX INFO: renamed from: f */
    public final void m112434f(String str) {
        this.f123013A = str;
    }

    /* JADX INFO: renamed from: g */
    public final String m112435g() {
        return this.f123014B;
    }

    /* JADX INFO: renamed from: g */
    public final void m112436g(String str) {
        this.f123014B = str;
    }

    /* JADX INFO: renamed from: h */
    public final String m112437h() {
        return TextUtils.isEmpty(this.f123051z) ? "" : this.f123051z;
    }

    /* JADX INFO: renamed from: h */
    public final void m112438h(String str) {
        this.f123051z = str;
    }

    /* JADX INFO: renamed from: i */
    public final String m112439i() {
        return this.f123034i;
    }

    /* JADX INFO: renamed from: i */
    public final void m112440i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f123034i = URLEncoder.encode(str);
    }

    /* JADX INFO: renamed from: j */
    public final String m112441j() {
        return this.f123035j;
    }

    /* JADX INFO: renamed from: j */
    public final void m112442j(String str) {
        this.f123035j = str;
    }

    /* JADX INFO: renamed from: k */
    public final int m112443k() {
        return this.f123048w;
    }

    /* JADX INFO: renamed from: k */
    public final void m112444k(String str) {
        this.f123049x = str;
    }

    /* JADX INFO: renamed from: l */
    public final String m112445l() {
        return this.f123049x;
    }

    /* JADX INFO: renamed from: l */
    public final void m112446l(String str) {
        this.f123036k = str;
    }

    /* JADX INFO: renamed from: m */
    public final int m112447m() {
        return this.f123017E;
    }

    /* JADX INFO: renamed from: m */
    public final void m112448m(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f123026N = URLEncoder.encode(str, C13832nb.f102272N);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: n */
    public final String m112449n() {
        return this.f123036k;
    }

    /* JADX INFO: renamed from: n */
    public final void m112450n(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f123038m = URLEncoder.encode(str, C13832nb.f102272N);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: o */
    public final long m112451o() {
        return this.f123025M;
    }

    /* JADX INFO: renamed from: o */
    public final void m112452o(String str) {
        this.f123037l = str;
    }

    /* JADX INFO: renamed from: p */
    public final int m112453p() {
        return this.f123024L;
    }

    /* JADX INFO: renamed from: p */
    public final void m112454p(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f123042q = URLEncoder.encode(str, C13832nb.f102272N);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: q */
    public final String m112455q() {
        return this.f123026N;
    }

    /* JADX INFO: renamed from: q */
    public final void m112456q(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f123021I = URLEncoder.encode(str, C13832nb.f102272N);
        } catch (UnsupportedEncodingException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: r */
    public final String m112457r() {
        return this.f123050y;
    }

    /* JADX INFO: renamed from: r */
    public final void m112458r(String str) {
        this.f123039n = str;
    }

    /* JADX INFO: renamed from: s */
    public final String m112459s() {
        return this.f123038m;
    }

    /* JADX INFO: renamed from: s */
    public final void m112460s(String str) {
        this.f123046u = str;
    }

    /* JADX INFO: renamed from: t */
    public final String m112461t() {
        return this.f123037l;
    }

    /* JADX INFO: renamed from: t */
    public final void m112462t(String str) {
        this.f123016D = str;
    }

    @NonNull
    public final String toString() {
        return "RewardReportData [key=" + this.f123044s + ", networkType=" + this.f123048w + ", isCompleteView=" + this.f123043r + ", watchedMillis=" + this.f123027O + ", videoLength=" + this.f123024L + ", offerUrl=" + this.f123050y + ", reason=" + this.f123051z + ", result=" + this.f123017E + ", duration=" + this.f123036k + ", videoSize=" + this.f123025M + C14170v8.i.f104248e;
    }

    /* JADX INFO: renamed from: u */
    public final int m112463u() {
        return this.f123030e;
    }

    /* JADX INFO: renamed from: u */
    public final void m112464u(String str) {
        this.f123018F = str;
    }

    /* JADX INFO: renamed from: v */
    public final String m112465v() {
        return this.f123040o;
    }

    /* JADX INFO: renamed from: v */
    public final void m112466v(String str) {
        this.f123019G = str;
    }

    /* JADX INFO: renamed from: w */
    public final String m112467w() {
        return this.f123022J;
    }

    /* JADX INFO: renamed from: x */
    public final String m112468x() {
        return this.f123045t;
    }

    /* JADX INFO: renamed from: y */
    public final String m112469y() {
        return this.f123042q;
    }

    /* JADX INFO: renamed from: z */
    public final int m112470z() {
        return this.f123043r;
    }
}
