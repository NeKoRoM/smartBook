package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C17138m {

    /* JADX INFO: renamed from: b */
    private static final ConcurrentHashMap<String, C17138m> f125529b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    private final C17136k f125530a;

    private C17138m(String str, Context context, C17193w c17193w) {
        C17136k c17136k = new C17136k(str, this);
        this.f125530a = c17136k;
        c17136k.m114610a(context);
        c17136k.m114611a(c17193w);
    }

    /* JADX INFO: renamed from: a */
    public static C17138m m114634a(String str, Context context, C17193w c17193w) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, C17138m> concurrentHashMap = f125529b;
        C17138m c17138m = concurrentHashMap.get(str);
        if (!C17195y.m114871a(c17138m)) {
            return c17138m;
        }
        C17138m c17138m2 = new C17138m(str, context, c17193w);
        concurrentHashMap.put(str, c17138m2);
        return c17138m2;
    }

    /* JADX INFO: renamed from: b */
    private boolean m114636b(C17130e c17130e) {
        try {
            return m114637c(c17130e);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m114637c(C17130e c17130e) {
        if (C17195y.m114871a(c17130e) || TextUtils.isEmpty(c17130e.m114567a())) {
            return false;
        }
        return this.f125530a.m114613a(c17130e);
    }

    /* JADX INFO: renamed from: d */
    public static C17138m[] m114638d() {
        ConcurrentHashMap<String, C17138m> concurrentHashMap = f125529b;
        C17138m[] c17138mArr = new C17138m[concurrentHashMap.size()];
        try {
            Iterator<Map.Entry<String, C17138m>> it = concurrentHashMap.entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                c17138mArr[i3] = it.next().getValue();
                i3++;
            }
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "getAllTrackManager error", e3);
            }
        }
        return c17138mArr;
    }

    /* JADX INFO: renamed from: a */
    public final String m114639a() {
        if (!m114645e()) {
            return this.f125530a.m114609a();
        }
        if (C17126a.f125474a) {
            Log.e("TrackManager", "MBridgeTrackManager is already running");
        }
        return this.f125530a.m114614b();
    }

    /* JADX INFO: renamed from: a */
    public final void m114640a(final C17130e c17130e) {
        if (this.f125530a.m114630r()) {
            if (C17126a.f125474a) {
                Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
                return;
            }
            return;
        }
        try {
            this.f125530a.m114621i().m114607a(new Runnable() { // from class: com.mbridge.msdk.tracker.m.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C17138m.this.m114637c(c17130e)) {
                        C17138m.this.f125530a.m114620h().mo114591a(c17130e);
                        c17130e.m114578c(C17138m.this.f125530a.m114616d().f125747f);
                        JSONObject jSONObjectM114579d = c17130e.m114579d();
                        if (jSONObjectM114579d != null) {
                            try {
                                jSONObjectM114579d.put("session_id", C17138m.this.m114643b());
                                long[] jArrM114648h = C17138m.this.m114648h();
                                jSONObjectM114579d.put("track_time", jArrM114648h[0]);
                                jSONObjectM114579d.put("track_count", jArrM114648h[1]);
                            } catch (JSONException e3) {
                                e3.printStackTrace();
                            }
                            c17130e.m114572a(jSONObjectM114579d);
                        }
                        C17138m.this.f125530a.m114620h().mo114593b(c17130e);
                    }
                }
            });
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "trackEvent error", e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114641a(JSONObject jSONObject) {
        this.f125530a.m114612a(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m114642a(String str) {
        return m114636b(new C17130e(str));
    }

    /* JADX INFO: renamed from: b */
    public final String m114643b() {
        return this.f125530a.m114614b();
    }

    /* JADX INFO: renamed from: c */
    public final String m114644c() {
        return this.f125530a.m114615c();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m114645e() {
        return !this.f125530a.m114630r();
    }

    /* JADX INFO: renamed from: f */
    public final void m114646f() {
        try {
            this.f125530a.m114621i().m114607a(new Runnable() { // from class: com.mbridge.msdk.tracker.m.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C17190t.m114837a().m114842c();
                        C17138m.this.f125530a.m114627o().m114828b();
                    } catch (Exception e3) {
                        if (C17126a.f125474a) {
                            Log.e("TrackManager", "flush error", e3);
                        }
                    }
                }
            });
        } catch (Exception e3) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "flush error", e3);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final JSONObject m114647g() {
        return this.f125530a.m114618f();
    }

    /* JADX INFO: renamed from: h */
    public final long[] m114648h() {
        return this.f125530a.m114620h().mo114592a();
    }

    /* JADX INFO: renamed from: i */
    public final void m114649i() {
        this.f125530a.m114631s();
    }
}
