package com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN;

import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW.C5495Sg;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.YFl.tN.Sg */
/* JADX INFO: loaded from: classes.dex */
public class C5500Sg {

    /* JADX INFO: renamed from: a */
    private int f62283a;

    /* JADX INFO: renamed from: b */
    private int f62284b;

    /* JADX INFO: renamed from: c */
    private long f62285c;

    /* JADX INFO: renamed from: d */
    private double f62286d;

    /* JADX INFO: renamed from: e */
    private String f62287e;

    /* JADX INFO: renamed from: f */
    private String f62288f;

    /* JADX INFO: renamed from: g */
    private String f62289g;

    /* JADX INFO: renamed from: h */
    private String f62290h;

    /* JADX INFO: renamed from: i */
    private String f62291i;

    /* JADX INFO: renamed from: j */
    private String f62292j;

    /* JADX INFO: renamed from: k */
    private double f62293k;

    /* JADX INFO: renamed from: l */
    private int f62294l;

    /* JADX INFO: renamed from: m */
    private int f62295m;

    /* JADX INFO: renamed from: n */
    private float f62296n = -1.0f;

    /* JADX INFO: renamed from: o */
    private int f62297o = 0;

    /* JADX INFO: renamed from: p */
    private int f62298p = 0;

    /* JADX INFO: renamed from: q */
    private int f62299q = 0;

    /* JADX INFO: renamed from: r */
    private int f62300r = 0;

    /* JADX INFO: renamed from: s */
    private int f62301s = 307200;

    /* JADX INFO: renamed from: t */
    private int f62302t = 1;

    /* JADX INFO: renamed from: A */
    public int m55706A() {
        return this.f62297o;
    }

    /* JADX INFO: renamed from: B */
    public float m55707B() {
        return this.f62296n;
    }

    /* JADX INFO: renamed from: C */
    public void m55708C(int i3) {
        this.f62297o = i3;
    }

    /* JADX INFO: renamed from: D */
    public int m55709D() {
        return this.f62299q;
    }

    /* JADX INFO: renamed from: E */
    public int m55710E() {
        return this.f62284b;
    }

    /* JADX INFO: renamed from: F */
    public void m55711F(int i3) {
        this.f62284b = i3;
    }

    /* JADX INFO: renamed from: G */
    public void m55712G(String str) {
        this.f62289g = str;
    }

    /* JADX INFO: renamed from: H */
    public double m55713H() {
        return this.f62286d;
    }

    /* JADX INFO: renamed from: I */
    public void m55714I(int i3) {
        this.f62299q = i3;
    }

    /* JADX INFO: renamed from: J */
    public void m55715J(String str) {
        this.f62292j = str;
    }

    /* JADX INFO: renamed from: K */
    public long m55716K() {
        return this.f62285c;
    }

    /* JADX INFO: renamed from: L */
    public void m55717L(int i3) {
        this.f62301s = i3;
    }

    /* JADX INFO: renamed from: M */
    public void m55718M(String str) {
        this.f62291i = str;
    }

    /* JADX INFO: renamed from: N */
    public boolean m55719N() {
        return this.f62299q == 0;
    }

    /* JADX INFO: renamed from: a */
    public int m55720a() {
        return this.f62295m;
    }

    /* JADX INFO: renamed from: b */
    public void m55721b(int i3) {
        this.f62295m = i3;
    }

    /* JADX INFO: renamed from: c */
    public void m55722c(String str) {
        this.f62290h = str;
    }

    /* JADX INFO: renamed from: d */
    public double m55723d() {
        return this.f62293k;
    }

    /* JADX INFO: renamed from: e */
    public void m55724e(int i3) {
        this.f62300r = i3;
    }

    /* JADX INFO: renamed from: f */
    public int m55725f() {
        if (this.f62301s < 0) {
            this.f62301s = 307200;
        }
        long j3 = this.f62301s;
        long j4 = this.f62285c;
        if (j3 > j4) {
            this.f62301s = (int) j4;
        }
        return this.f62301s;
    }

    /* JADX INFO: renamed from: g */
    public String m55726g() {
        return this.f62291i;
    }

    /* JADX INFO: renamed from: h */
    public int m55727h() {
        return this.f62302t;
    }

    /* JADX INFO: renamed from: i */
    public String m55728i() {
        return this.f62287e;
    }

    /* JADX INFO: renamed from: j */
    public void m55729j(int i3) {
        this.f62298p = i3;
    }

    /* JADX INFO: renamed from: k */
    public int m55730k() {
        return this.f62283a;
    }

    /* JADX INFO: renamed from: l */
    public void m55731l(int i3) {
        this.f62283a = i3;
    }

    /* JADX INFO: renamed from: m */
    public void m55732m(String str) {
        this.f62288f = str;
    }

    /* JADX INFO: renamed from: n */
    public JSONObject m55733n() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", m55730k());
            jSONObject.put("cover_url", m55743x());
            jSONObject.put("cover_width", m55710E());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, m55739t());
            jSONObject.put("file_hash", m55745z());
            jSONObject.put("resolution", m55728i());
            jSONObject.put("size", m55716K());
            jSONObject.put("video_duration", m55713H());
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, m55741v());
            jSONObject.put("playable_download_url", m55726g());
            jSONObject.put("if_playable_loading_show", m55706A());
            jSONObject.put("remove_loading_page_type", m55740u());
            jSONObject.put("fallback_endcard_judge", m55734o());
            jSONObject.put("video_preload_size", m55725f());
            jSONObject.put("reward_video_cached_type", m55709D());
            jSONObject.put("execute_cached_type", m55742w());
            jSONObject.put("endcard_render", m55720a());
            jSONObject.put("replay_time", m55727h());
            jSONObject.put("play_speed_ratio", m55707B());
            if (m55723d() > 0.0d) {
                jSONObject.put("start", m55723d());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: o */
    public int m55734o() {
        return this.f62294l;
    }

    /* JADX INFO: renamed from: p */
    public void m55735p(double d3) {
        this.f62286d = d3;
    }

    /* JADX INFO: renamed from: q */
    public void m55736q(int i3) {
        this.f62294l = i3;
    }

    /* JADX INFO: renamed from: r */
    public void m55737r(long j3) {
        this.f62285c = j3;
    }

    /* JADX INFO: renamed from: s */
    public void m55738s(String str) {
        this.f62287e = str;
    }

    /* JADX INFO: renamed from: t */
    public String m55739t() {
        return this.f62290h;
    }

    /* JADX INFO: renamed from: u */
    public int m55740u() {
        return this.f62298p;
    }

    /* JADX INFO: renamed from: v */
    public String m55741v() {
        return this.f62289g;
    }

    /* JADX INFO: renamed from: w */
    public int m55742w() {
        return this.f62300r;
    }

    /* JADX INFO: renamed from: x */
    public String m55743x() {
        return this.f62288f;
    }

    /* JADX INFO: renamed from: y */
    public void m55744y(int i3) {
        this.f62302t = Math.min(4, Math.max(1, i3));
    }

    /* JADX INFO: renamed from: z */
    public String m55745z() {
        if (TextUtils.isEmpty(this.f62292j)) {
            this.f62292j = C5495Sg.m55679a(this.f62289g);
        }
        return this.f62292j;
    }
}
