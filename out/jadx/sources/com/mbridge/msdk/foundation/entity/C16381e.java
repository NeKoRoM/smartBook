package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.entity.e */
/* JADX INFO: loaded from: classes14.dex */
public final class C16381e {

    /* JADX INFO: renamed from: a */
    private String f122935a;

    /* JADX INFO: renamed from: b */
    private String f122936b;

    /* JADX INFO: renamed from: c */
    private String f122937c;

    /* JADX INFO: renamed from: d */
    private int f122938d;

    /* JADX INFO: renamed from: e */
    private int f122939e;

    /* JADX INFO: renamed from: f */
    private String f122940f;

    /* JADX INFO: renamed from: g */
    private String f122941g;

    /* JADX INFO: renamed from: h */
    private String f122942h;

    /* JADX INFO: renamed from: i */
    private int f122943i;

    /* JADX INFO: renamed from: j */
    private String f122944j;

    /* JADX INFO: renamed from: k */
    private int f122945k;

    /* JADX INFO: renamed from: l */
    private String f122946l;

    /* JADX INFO: renamed from: m */
    private int f122947m;

    /* JADX INFO: renamed from: n */
    private String f122948n;

    /* JADX INFO: renamed from: o */
    private String f122949o;

    /* JADX INFO: renamed from: p */
    private int f122950p;

    /* JADX INFO: renamed from: q */
    private String f122951q;

    /* JADX INFO: renamed from: a */
    public static ArrayList<JSONObject> m112286a(List<C16381e> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<JSONObject> arrayList = new ArrayList<>();
        for (C16381e c16381e : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rid", c16381e.f122948n);
                jSONObject.put("rid_n", c16381e.f122949o);
                jSONObject.put(BidResponsedEx.KEY_CID, c16381e.f122935a);
                jSONObject.put("click_type", c16381e.f122938d);
                jSONObject.put("type", c16381e.f122950p);
                jSONObject.put("click_duration", c16381e.f122936b);
                jSONObject.put(C14170v8.h.f104159W, "2000013");
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16381e.f122951q);
                jSONObject.put("last_url", c16381e.f122944j);
                jSONObject.put("content", c16381e.f122940f);
                jSONObject.put("code", c16381e.f122939e);
                jSONObject.put("exception", c16381e.f122941g);
                jSONObject.put("header", c16381e.f122942h);
                jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, c16381e.f122943i);
                jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, c16381e.f122945k);
                jSONObject.put("click_time", c16381e.f122937c);
                if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", c16381e.f122947m);
                    jSONObject.put("network_str", c16381e.f122946l);
                }
                String str = c16381e.f122951q;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = AbstractC16310a.f122711b.get(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put("u_stid", str2);
                }
                arrayList.add(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b("ClickTime", th.getMessage());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m112287a(C16381e c16381e) {
        if (c16381e == null) {
            return null;
        }
        String str = c16381e.f122944j;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rid", c16381e.f122948n);
            jSONObject.put("rid_n", c16381e.f122949o);
            jSONObject.put("click_type", c16381e.f122938d);
            jSONObject.put("type", c16381e.f122950p);
            jSONObject.put(BidResponsedEx.KEY_CID, c16381e.f122935a);
            jSONObject.put("click_duration", c16381e.f122936b);
            jSONObject.put(C14170v8.h.f104159W, "2000012");
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, c16381e.f122951q);
            jSONObject.put("last_url", str);
            jSONObject.put("code", c16381e.f122939e);
            jSONObject.put("exception", c16381e.f122941g);
            jSONObject.put(CampaignEx.JSON_KEY_LANDING_TYPE, c16381e.f122943i);
            jSONObject.put(CampaignEx.JSON_KEY_LINK_TYPE, c16381e.f122945k);
            jSONObject.put("click_time", c16381e.f122937c);
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("network_type", c16381e.f122947m);
                jSONObject.put("network_str", c16381e.f122946l);
            }
            return jSONObject;
        } catch (Throwable th) {
            C16489af.m112967b("ClickTime", th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112288a(int i3) {
        this.f122947m = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m112289a(String str) {
        this.f122951q = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m112290b(int i3) {
        this.f122938d = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m112291b(String str) {
        this.f122948n = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m112292c(int i3) {
        this.f122950p = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m112293c(String str) {
        this.f122946l = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m112294d(int i3) {
        this.f122943i = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m112295d(String str) {
        this.f122941g = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m112296e(int i3) {
        this.f122945k = i3;
    }

    /* JADX INFO: renamed from: e */
    public final void m112297e(String str) {
        this.f122937c = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m112298f(int i3) {
        this.f122939e = i3;
    }

    /* JADX INFO: renamed from: f */
    public final void m112299f(String str) {
        this.f122942h = str;
    }

    /* JADX INFO: renamed from: g */
    public final void m112300g(String str) {
        this.f122940f = str;
    }

    /* JADX INFO: renamed from: h */
    public final void m112301h(String str) {
        this.f122944j = str;
    }

    /* JADX INFO: renamed from: i */
    public final void m112302i(String str) {
        this.f122936b = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m112303j(String str) {
        this.f122935a = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m112304k(String str) {
        this.f122949o = str;
    }

    public final String toString() {
        return "ClickTime [campaignId=" + this.f122935a + ", click_duration=" + this.f122936b + ", lastUrl=" + this.f122944j + ", code=" + this.f122939e + ", excepiton=" + this.f122941g + ", header=" + this.f122942h + ", content=" + this.f122940f + ", type=" + this.f122950p + ", click_type=" + this.f122938d + C14170v8.i.f104248e;
    }
}
