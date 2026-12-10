package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.qq */
/* JADX INFO: loaded from: classes6.dex */
public class C4885qq {

    /* JADX INFO: renamed from: a */
    private final int f57596a;

    /* JADX INFO: renamed from: b */
    private final int f57597b;

    /* JADX INFO: renamed from: c */
    private final int f57598c;

    /* JADX INFO: renamed from: d */
    private final int f57599d;

    /* JADX INFO: renamed from: e */
    private final boolean f57600e;

    /* JADX INFO: renamed from: f */
    private final int f57601f;

    /* JADX INFO: renamed from: g */
    private final int f57602g;

    /* JADX INFO: renamed from: h */
    private final int f57603h;

    /* JADX INFO: renamed from: i */
    private final float f57604i;

    /* JADX INFO: renamed from: j */
    private final float f57605j;

    public C4885qq(JSONObject jSONObject, C5018j c5018j) {
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52231d("VideoButtonProperties", "Updating video button properties with JSON = " + JsonUtils.maybeConvertToIndentedString(jSONObject));
        }
        this.f57596a = JsonUtils.getInt(jSONObject, "width", 64);
        this.f57597b = JsonUtils.getInt(jSONObject, "height", 7);
        this.f57598c = JsonUtils.getInt(jSONObject, "margin", 20);
        this.f57599d = JsonUtils.getInt(jSONObject, "gravity", 85);
        this.f57600e = JsonUtils.getBoolean(jSONObject, "tap_to_fade", Boolean.FALSE).booleanValue();
        this.f57601f = JsonUtils.getInt(jSONObject, "tap_to_fade_duration_milliseconds", UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        this.f57602g = JsonUtils.getInt(jSONObject, "fade_in_duration_milliseconds", UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        this.f57603h = JsonUtils.getInt(jSONObject, "fade_out_duration_milliseconds", UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        this.f57604i = JsonUtils.getFloat(jSONObject, "fade_in_delay_seconds", 1.0f);
        this.f57605j = JsonUtils.getFloat(jSONObject, "fade_out_delay_seconds", 6.0f);
    }

    /* JADX INFO: renamed from: a */
    public float m50903a() {
        return this.f57604i;
    }

    /* JADX INFO: renamed from: b */
    public long m50904b() {
        return this.f57602g;
    }

    /* JADX INFO: renamed from: c */
    public float m50905c() {
        return this.f57605j;
    }

    /* JADX INFO: renamed from: d */
    public long m50906d() {
        return this.f57603h;
    }

    /* JADX INFO: renamed from: e */
    public int m50907e() {
        return this.f57599d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4885qq c4885qq = (C4885qq) obj;
        return this.f57596a == c4885qq.f57596a && this.f57597b == c4885qq.f57597b && this.f57598c == c4885qq.f57598c && this.f57599d == c4885qq.f57599d && this.f57600e == c4885qq.f57600e && this.f57601f == c4885qq.f57601f && this.f57602g == c4885qq.f57602g && this.f57603h == c4885qq.f57603h && Float.compare(c4885qq.f57604i, this.f57604i) == 0 && Float.compare(c4885qq.f57605j, this.f57605j) == 0;
    }

    /* JADX INFO: renamed from: f */
    public int m50908f() {
        return this.f57597b;
    }

    /* JADX INFO: renamed from: g */
    public int m50909g() {
        return this.f57598c;
    }

    /* JADX INFO: renamed from: h */
    public long m50910h() {
        return this.f57601f;
    }

    public int hashCode() {
        int i3 = ((((((((((((((this.f57596a * 31) + this.f57597b) * 31) + this.f57598c) * 31) + this.f57599d) * 31) + (this.f57600e ? 1 : 0)) * 31) + this.f57601f) * 31) + this.f57602g) * 31) + this.f57603h) * 31;
        float f3 = this.f57604i;
        int iFloatToIntBits = (i3 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
        float f4 = this.f57605j;
        return iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0);
    }

    /* JADX INFO: renamed from: i */
    public int m50911i() {
        return this.f57596a;
    }

    /* JADX INFO: renamed from: j */
    public boolean m50912j() {
        return this.f57600e;
    }

    public String toString() {
        return "VideoButtonProperties{widthPercentOfScreen=" + this.f57596a + ", heightPercentOfScreen=" + this.f57597b + ", margin=" + this.f57598c + ", gravity=" + this.f57599d + ", tapToFade=" + this.f57600e + ", tapToFadeDurationMillis=" + this.f57601f + ", fadeInDurationMillis=" + this.f57602g + ", fadeOutDurationMillis=" + this.f57603h + ", fadeInDelay=" + this.f57604i + ", fadeOutDelay=" + this.f57605j + '}';
    }
}
