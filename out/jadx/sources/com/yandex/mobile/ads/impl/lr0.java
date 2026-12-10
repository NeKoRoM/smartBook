package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public final class lr0 {

    /* JADX INFO: renamed from: a */
    private final qf2 f155220a;

    private lr0(qf2 qf2Var) {
        this.f155220a = qf2Var;
    }

    /* JADX INFO: renamed from: a */
    public static lr0 m138635a(qf2 qf2Var) {
        if (!qf2Var.m140061m()) {
            throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
        }
        if (qf2Var.m140056h()) {
            throw new IllegalStateException("AdSession is started");
        }
        if (qf2Var.m140059k()) {
            throw new IllegalStateException("AdSession is finished");
        }
        if (qf2Var.m140058j().m135266d() != null) {
            throw new IllegalStateException("MediaEvents already exists for AdSession");
        }
        lr0 lr0Var = new lr0(qf2Var);
        qf2Var.m140058j().m135254a(lr0Var);
        return lr0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m138636a() {
        xk0 xk0Var = xk0.f160975c;
        sg2.m140723a(this.f155220a);
        JSONObject jSONObject = new JSONObject();
        dg2.m135463a(jSONObject, "interactionType", xk0Var);
        this.f155220a.m140058j().m135260a("adUserInteraction", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m138637a(float f3) {
        if (f3 < 0.0f || f3 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
        sg2.m140723a(this.f155220a);
        JSONObject jSONObject = new JSONObject();
        dg2.m135463a(jSONObject, "mediaPlayerVolume", Float.valueOf(f3));
        dg2.m135463a(jSONObject, C14170v8.i.f104230P, Float.valueOf(xg2.m142771a().m142776d()));
        this.f155220a.m140058j().m135260a("volumeChange", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final void m138638a(float f3, float f4) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
        if (f4 < 0.0f || f4 > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
        sg2.m140723a(this.f155220a);
        JSONObject jSONObject = new JSONObject();
        dg2.m135463a(jSONObject, IronSourceConstants.EVENTS_DURATION, Float.valueOf(f3));
        dg2.m135463a(jSONObject, "mediaPlayerVolume", Float.valueOf(f4));
        dg2.m135463a(jSONObject, C14170v8.i.f104230P, Float.valueOf(xg2.m142771a().m142776d()));
        this.f155220a.m140058j().m135260a("start", jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public final void m138639b() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a("bufferFinish");
    }

    /* JADX INFO: renamed from: c */
    public final void m138640c() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a("bufferStart");
    }

    /* JADX INFO: renamed from: d */
    public final void m138641d() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    }

    /* JADX INFO: renamed from: e */
    public final void m138642e() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a("firstQuartile");
    }

    /* JADX INFO: renamed from: f */
    public final void m138643f() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    }

    /* JADX INFO: renamed from: g */
    public final void m138644g() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    }

    /* JADX INFO: renamed from: h */
    public final void m138645h() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a(CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    }

    /* JADX INFO: renamed from: i */
    public final void m138646i() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a("skipped");
    }

    /* JADX INFO: renamed from: j */
    public final void m138647j() {
        sg2.m140723a(this.f155220a);
        this.f155220a.m140058j().m135258a("thirdQuartile");
    }
}
