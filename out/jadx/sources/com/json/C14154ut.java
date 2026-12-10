package com.json;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlayAdError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.ut */
/* JADX INFO: loaded from: classes12.dex */
public class C14154ut {

    /* JADX INFO: renamed from: a */
    private final C14237x1 f103931a;

    public C14154ut(C14237x1 c14237x1) {
        this.f103931a = c14237x1;
    }

    /* JADX INFO: renamed from: a */
    private String m98561a(long j3, long j4, long j5) {
        return "interval: " + j3 + ", remainingTime: " + j4 + ", timePassed: " + j5;
    }

    /* JADX INFO: renamed from: a */
    public void m98562a() {
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_LOAD, null);
    }

    /* JADX INFO: renamed from: a */
    public void m98563a(int i3, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i3));
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98564a(int i3, String str, String str2) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i3));
        map.put("reason", str);
        map.put(IronSourceConstants.EVENTS_EXT1, str2);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_NOTIFICATION_ERROR, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98565a(LevelPlayAdError levelPlayAdError) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(levelPlayAdError.getErrorCode()));
        map.put("reason", levelPlayAdError.getErrorMessage());
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_SHOW_FAILED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98566a(Long l2, long j3, boolean z2) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_DURATION, l2);
        map.put(IronSourceConstants.EVENTS_EXT1, "config:" + j3 + ", newLoad:" + (z2 ? 1 : 0));
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_LOAD_WHILE_LOADED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98567a(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_AD_EXPIRED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98568a(String str, long j3, long j4, long j5) {
        HashMap map = new HashMap();
        map.put("reason", str);
        map.put(IronSourceConstants.EVENTS_EXT1, m98561a(j3, j4, j5));
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_PAUSED, map);
    }

    /* JADX INFO: renamed from: a */
    public void m98569a(Map<String, Object> map, String str) {
        HashMap map2 = new HashMap();
        map2.put("reason", str);
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_BIDDING_DATA_MISSING, map2);
    }

    /* JADX INFO: renamed from: b */
    public void m98570b() {
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_LOAD_SUCCESS, null);
    }

    /* JADX INFO: renamed from: b */
    public void m98571b(int i3, String str) {
        HashMap map = new HashMap();
        map.put("errorCode", Integer.valueOf(i3));
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_LOAD_FAILED, map);
    }

    /* JADX INFO: renamed from: b */
    public void m98572b(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_IMPRESSION_TIMEOUT, map);
    }

    /* JADX INFO: renamed from: b */
    public void m98573b(String str, long j3, long j4, long j5) {
        HashMap map = new HashMap();
        map.put("reason", str);
        map.put(IronSourceConstants.EVENTS_EXT1, m98561a(j3, j4, j5));
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_RESUMED, map);
    }

    /* JADX INFO: renamed from: c */
    public void m98574c() {
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_SHOW, null);
    }

    /* JADX INFO: renamed from: c */
    public void m98575c(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_BN_RELOAD_EXCEPTION, map);
    }

    /* JADX INFO: renamed from: d */
    public void m98576d() {
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_SHOW_SUCCESS, null);
    }

    /* JADX INFO: renamed from: d */
    public void m98577d(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_PAUSE, map);
    }

    /* JADX INFO: renamed from: e */
    public void m98578e(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_BANNER_REFRESH_TRIGGER_RESUME, map);
    }

    /* JADX INFO: renamed from: f */
    public void m98579f(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_INTERNAL_ERROR, map);
    }

    /* JADX INFO: renamed from: g */
    public void m98580g(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, map);
    }

    /* JADX INFO: renamed from: h */
    public void m98581h(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, map);
    }

    /* JADX INFO: renamed from: i */
    public void m98582i(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, map);
    }

    /* JADX INFO: renamed from: j */
    public void m98583j(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_CLOSED, map);
    }

    /* JADX INFO: renamed from: k */
    public void m98584k(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, map);
    }

    /* JADX INFO: renamed from: l */
    public void m98585l(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, map);
    }

    /* JADX INFO: renamed from: m */
    public void m98586m(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, map);
    }

    /* JADX INFO: renamed from: n */
    public void m98587n(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, map);
    }

    /* JADX INFO: renamed from: o */
    public void m98588o(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_OPENED, map);
    }

    /* JADX INFO: renamed from: p */
    public void m98589p(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED, map);
    }

    /* JADX INFO: renamed from: q */
    public void m98590q(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS, map);
    }

    /* JADX INFO: renamed from: r */
    public void m98591r(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, map);
    }

    /* JADX INFO: renamed from: s */
    public void m98592s(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_UNEXPECTED_TIMEOUT, map);
    }

    /* JADX INFO: renamed from: t */
    public void m98593t(String str) {
        HashMap map = new HashMap();
        map.put("reason", str);
        this.f103931a.m98883a(EnumC14126u1.TROUBLESHOOT_WATERFALL_OVERHEAD, map);
    }
}
