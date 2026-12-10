package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.model.NetworkSettings;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.i1 */
/* JADX INFO: loaded from: classes14.dex */
public class C13574i1 {

    /* JADX INFO: renamed from: a */
    private IronSource.AD_UNIT f100611a;

    /* JADX INFO: renamed from: b */
    private String f100612b;

    /* JADX INFO: renamed from: c */
    private NetworkSettings f100613c;

    /* JADX INFO: renamed from: d */
    private int f100614d;

    /* JADX INFO: renamed from: e */
    private int f100615e;

    /* JADX INFO: renamed from: f */
    private JSONObject f100616f;

    /* JADX INFO: renamed from: g */
    private String f100617g;

    /* JADX INFO: renamed from: h */
    private int f100618h;

    /* JADX INFO: renamed from: i */
    private String f100619i;

    public C13574i1(IronSource.AD_UNIT ad_unit, String str, int i3, JSONObject jSONObject, String str2, int i4, String str3, NetworkSettings networkSettings, int i5) {
        this.f100611a = ad_unit;
        this.f100612b = str;
        this.f100615e = i3;
        this.f100616f = jSONObject;
        this.f100617g = str2;
        this.f100618h = i4;
        this.f100619i = str3;
        this.f100613c = networkSettings;
        this.f100614d = i5;
    }

    /* JADX INFO: renamed from: a */
    public IronSource.AD_UNIT m95278a() {
        return this.f100611a;
    }

    /* JADX INFO: renamed from: b */
    public String m95279b() {
        return this.f100619i;
    }

    /* JADX INFO: renamed from: c */
    public String m95280c() {
        return this.f100617g;
    }

    /* JADX INFO: renamed from: d */
    public int m95281d() {
        return this.f100618h;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m95282e() {
        return this.f100616f;
    }

    /* JADX INFO: renamed from: f */
    public int m95283f() {
        return this.f100614d;
    }

    /* JADX INFO: renamed from: g */
    public NetworkSettings m95284g() {
        return this.f100613c;
    }

    /* JADX INFO: renamed from: h */
    public int m95285h() {
        return this.f100615e;
    }

    /* JADX INFO: renamed from: i */
    public String m95286i() {
        return this.f100612b;
    }
}
