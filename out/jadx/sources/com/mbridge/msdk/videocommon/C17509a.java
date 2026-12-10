package com.mbridge.msdk.videocommon;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.videocommon.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C17509a {

    /* JADX INFO: renamed from: a */
    private static ConcurrentHashMap<String, a> f127046a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private static ConcurrentHashMap<String, a> f127047b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    private static ConcurrentHashMap<String, a> f127048c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    private static ConcurrentHashMap<String, a> f127049d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private static ConcurrentHashMap<String, a> f127050e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f */
    private static ConcurrentHashMap<String, a> f127051f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g */
    private static ConcurrentHashMap<String, a> f127052g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h */
    private static ConcurrentHashMap<String, a> f127053h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: i */
    private static ConcurrentHashMap<String, a> f127054i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: j */
    private static ConcurrentHashMap<String, a> f127055j = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.a$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private WindVaneWebView f127056a;

        /* JADX INFO: renamed from: b */
        private boolean f127057b;

        /* JADX INFO: renamed from: a */
        public final WindVaneWebView m115715a() {
            return this.f127056a;
        }

        /* JADX INFO: renamed from: a */
        public final void m115716a(WindVaneWebView windVaneWebView) {
            this.f127056a = windVaneWebView;
        }

        /* JADX INFO: renamed from: a */
        public final void m115717a(String str) {
            WindVaneWebView windVaneWebView = this.f127056a;
            if (windVaneWebView != null) {
                windVaneWebView.setTag(str);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m115718a(boolean z2) {
            this.f127057b = z2;
        }

        /* JADX INFO: renamed from: b */
        public final String m115719b() {
            WindVaneWebView windVaneWebView = this.f127056a;
            return windVaneWebView != null ? (String) windVaneWebView.getTag() : "";
        }

        /* JADX INFO: renamed from: c */
        public final boolean m115720c() {
            return this.f127057b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m115704a(int i3, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i3 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i3 != 94) {
                if (i3 != 287) {
                    if (i3 != 288) {
                        ConcurrentHashMap<String, a> concurrentHashMap = f127046a;
                        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                            return f127046a.get(requestIdNotice);
                        }
                    } else {
                        ConcurrentHashMap<String, a> concurrentHashMap2 = f127049d;
                        if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                            return f127049d.get(requestIdNotice);
                        }
                    }
                } else if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, a> concurrentHashMap3 = f127048c;
                    if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                        return f127048c.get(requestIdNotice);
                    }
                } else {
                    ConcurrentHashMap<String, a> concurrentHashMap4 = f127051f;
                    if (concurrentHashMap4 != null && concurrentHashMap4.size() > 0) {
                        return f127051f.get(requestIdNotice);
                    }
                }
            } else if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, a> concurrentHashMap5 = f127047b;
                if (concurrentHashMap5 != null && concurrentHashMap5.size() > 0) {
                    return f127047b.get(requestIdNotice);
                }
            } else {
                ConcurrentHashMap<String, a> concurrentHashMap6 = f127050e;
                if (concurrentHashMap6 != null && concurrentHashMap6.size() > 0) {
                    return f127050e.get(requestIdNotice);
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static a m115705a(String str) {
        if (f127052g.containsKey(str)) {
            return f127052g.get(str);
        }
        if (f127053h.containsKey(str)) {
            return f127053h.get(str);
        }
        if (f127054i.containsKey(str)) {
            return f127054i.get(str);
        }
        if (f127055j.containsKey(str)) {
            return f127055j.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m115706a() {
        f127054i.clear();
        f127055j.clear();
    }

    /* JADX INFO: renamed from: a */
    public static void m115707a(int i3, String str, a aVar) {
        try {
            if (i3 == 94) {
                if (f127047b == null) {
                    f127047b = new ConcurrentHashMap<>();
                }
                f127047b.put(str, aVar);
            } else {
                if (i3 != 287) {
                    return;
                }
                if (f127048c == null) {
                    f127048c = new ConcurrentHashMap<>();
                }
                f127048c.put(str, aVar);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m115708a(String str, a aVar, boolean z2, boolean z3) {
        if (z2) {
            if (z3) {
                f127053h.put(str, aVar);
                return;
            } else {
                f127052g.put(str, aVar);
                return;
            }
        }
        if (z3) {
            f127055j.put(str, aVar);
        } else {
            f127054i.put(str, aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m115709b(int i3, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i3 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i3 == 94) {
                if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, a> concurrentHashMap = f127047b;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, a> concurrentHashMap2 = f127050e;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (i3 != 287) {
                if (i3 != 288) {
                    ConcurrentHashMap<String, a> concurrentHashMap3 = f127046a;
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, a> concurrentHashMap4 = f127049d;
                if (concurrentHashMap4 != null) {
                    concurrentHashMap4.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, a> concurrentHashMap5 = f127048c;
                if (concurrentHashMap5 != null) {
                    concurrentHashMap5.remove(requestIdNotice);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, a> concurrentHashMap6 = f127051f;
            if (concurrentHashMap6 != null) {
                concurrentHashMap6.remove(requestIdNotice);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m115710b(int i3, String str, a aVar) {
        try {
            if (i3 == 94) {
                if (f127050e == null) {
                    f127050e = new ConcurrentHashMap<>();
                }
                f127050e.put(str, aVar);
            } else if (i3 == 287) {
                if (f127051f == null) {
                    f127051f = new ConcurrentHashMap<>();
                }
                f127051f.put(str, aVar);
            } else if (i3 != 288) {
                if (f127046a == null) {
                    f127046a = new ConcurrentHashMap<>();
                }
                f127046a.put(str, aVar);
            } else {
                if (f127049d == null) {
                    f127049d = new ConcurrentHashMap<>();
                }
                f127049d.put(str, aVar);
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m115711b(String str) {
        if (f127052g.containsKey(str)) {
            f127052g.remove(str);
        }
        if (f127054i.containsKey(str)) {
            f127054i.remove(str);
        }
        if (f127053h.containsKey(str)) {
            f127053h.remove(str);
        }
        if (f127055j.containsKey(str)) {
            f127055j.remove(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m115712c(String str) {
        if (TextUtils.isEmpty(str)) {
            f127052g.clear();
        } else {
            for (String str2 : f127052g.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    f127052g.remove(str2);
                }
            }
        }
        f127053h.clear();
    }

    /* JADX INFO: renamed from: d */
    public static void m115713d(String str) {
        for (Map.Entry<String, a> entry : f127052g.entrySet()) {
            if (entry.getKey().contains(str)) {
                f127052g.remove(entry.getKey());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m115714e(String str) {
        for (Map.Entry<String, a> entry : f127053h.entrySet()) {
            if (entry.getKey().contains(str)) {
                f127053h.remove(entry.getKey());
            }
        }
    }
}
