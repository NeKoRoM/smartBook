package com.json;

import android.app.Activity;
import android.text.TextUtils;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C13609j0 {

    /* JADX INFO: renamed from: a */
    private final C14237x1 f100766a;

    public C13609j0(C14237x1 c14237x1) {
        this.f100766a = c14237x1;
    }

    /* JADX INFO: renamed from: a */
    public void m95424a() {
        this.f100766a.m98883a(EnumC14126u1.SESSION_CAPPED, null);
    }

    /* JADX INFO: renamed from: a */
    public void m95425a(Activity activity, String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        if (activity != null) {
            map.put(IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW);
        }
        this.f100766a.m98883a(EnumC14126u1.SHOW_AD, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95426a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.f100766a.m98883a(EnumC14126u1.AD_CLICKED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95427a(String str, int i3, String str2, String str3) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        map.put("errorCode", Integer.valueOf(i3));
        map.put("reason", str2);
        if (!TextUtils.isEmpty(str3)) {
            map.put(IronSourceConstants.EVENTS_EXT1, str3);
        }
        this.f100766a.m98883a(EnumC14126u1.SHOW_AD_FAILED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95428a(String str, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put(IronSourceConstants.EVENTS_EXT1, str2);
        }
        this.f100766a.m98883a(EnumC14126u1.AD_CLOSED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95429a(String str, String str2, int i3, long j3, String str3, long j4, Map<String, Object> map, String str4) {
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map2.put("placement", str);
        }
        map2.put(IronSourceConstants.EVENTS_REWARD_NAME, str2);
        map2.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(i3));
        map2.put(IronSourceConstants.EVENTS_TRANS_ID, str3);
        if (j4 != 0) {
            map2.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j4));
        }
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, str4);
        }
        this.f100766a.m98884a(EnumC14126u1.AD_REWARDED, map2, j3);
    }

    /* JADX INFO: renamed from: a */
    public void m95430a(String str, String str2, boolean z2) {
        HashMap map = new HashMap();
        map.put("isMultipleAdUnits", 1);
        map.put("placement", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("reason", str2);
        }
        map.put(IronSourceConstants.EVENTS_EXT1, z2 ? C13781a.f101796g : "false");
        map.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        this.f100766a.m98883a(EnumC14126u1.CHECK_PLACEMENT_CAPPED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m95431a(boolean z2) {
        HashMap map = new HashMap();
        map.put("status", z2 ? C13781a.f101796g : "false");
        this.f100766a.m98883a(EnumC14126u1.SHOW_AD_CHANCE, map);
    }

    /* JADX INFO: renamed from: b */
    public void m95432b(String str) {
        m95428a(str, (String) null);
    }

    /* JADX INFO: renamed from: b */
    public void m95433b(String str, String str2) {
        HashMap map = new HashMap();
        map.put("placement", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("reason", str2);
        }
        this.f100766a.m98883a(EnumC14126u1.PLACEMENT_CAPPED, map);
    }

    /* JADX INFO: renamed from: c */
    public void m95434c(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.f100766a.m98883a(EnumC14126u1.AD_DISMISS_SCREEN, map);
    }

    /* JADX INFO: renamed from: d */
    public void m95435d(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.f100766a.m98883a(EnumC14126u1.AD_ENDED, map);
    }

    /* JADX INFO: renamed from: e */
    public void m95436e(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.f100766a.m98883a(EnumC14126u1.AD_INFO_CHANGED, map);
    }

    /* JADX INFO: renamed from: f */
    public void m95437f(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.f100766a.m98883a(EnumC14126u1.AD_LEFT_APPLICATION, map);
    }

    /* JADX INFO: renamed from: g */
    public void m95438g(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.f100766a.m98883a(EnumC14126u1.AD_OPENED, map);
    }

    /* JADX INFO: renamed from: h */
    public void m95439h(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.f100766a.m98883a(EnumC14126u1.AD_PRESENT_SCREEN, map);
    }

    /* JADX INFO: renamed from: i */
    public void m95440i(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.f100766a.m98883a(EnumC14126u1.AD_STARTED, map);
    }

    /* JADX INFO: renamed from: j */
    public void m95441j(String str) {
        HashMap map = new HashMap();
        map.put("placement", str);
        this.f100766a.m98883a(EnumC14126u1.AD_VIEW_BOUND, map);
    }

    /* JADX INFO: renamed from: k */
    public void m95442k(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.f100766a.m98883a(EnumC14126u1.AD_VISIBLE, map);
    }

    /* JADX INFO: renamed from: l */
    public void m95443l(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put("placement", str);
        }
        this.f100766a.m98883a(EnumC14126u1.SHOW_AD_SUCCESS, map);
    }
}
