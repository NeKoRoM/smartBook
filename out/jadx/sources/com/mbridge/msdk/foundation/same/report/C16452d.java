package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import android.util.Log;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.tracker.C17126a;
import com.mbridge.msdk.tracker.C17130e;
import com.mbridge.msdk.tracker.C17134i;
import com.mbridge.msdk.tracker.C17138m;
import com.mbridge.msdk.tracker.InterfaceC17129d;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.d */
/* JADX INFO: loaded from: classes11.dex */
public final class C16452d implements InterfaceC17129d {
    /* JADX INFO: renamed from: a */
    private static String m112677a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, C13832nb.f102272N);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m112678a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> itKeys = jSONObject.keys();
        int i3 = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            i3++;
            if (i3 <= jSONObject.length() - 1) {
                sb.append(next);
                sb.append(C14170v8.i.f104242b);
                sb.append(m112677a(String.valueOf(jSONObject.opt(next))));
                sb.append(C14170v8.i.f104244c);
            } else {
                sb.append(next);
                sb.append(C14170v8.i.f104242b);
                sb.append(m112677a(String.valueOf(jSONObject.opt(next))));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static StringBuilder m112679a(List<C17134i> list) {
        C17130e c17130eM114602c;
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C17134i c17134i = list.get(i3);
            if (c17134i != null && (c17130eM114602c = c17134i.m114602c()) != null) {
                JSONObject jSONObjectM114579d = c17130eM114602c.m114579d();
                C16450c.m112669a(jSONObjectM114579d);
                if (jSONObjectM114579d == null) {
                    jSONObjectM114579d = new JSONObject();
                }
                try {
                    try {
                        jSONObjectM114579d.put("ts", c17130eM114602c.m114581f());
                        jSONObjectM114579d.put("rts", System.currentTimeMillis());
                        int iM114603d = c17134i.m114603d() - 1;
                        if (iM114603d >= 1) {
                            jSONObjectM114579d.put("retryed", iM114603d);
                        }
                        long jM114582g = c17130eM114602c.m114582g();
                        if (jM114582g > 0) {
                            jSONObjectM114579d.put(IronSourceConstants.EVENTS_DURATION, jM114582g);
                        }
                    } catch (Exception e3) {
                        if (C17126a.f125474a) {
                            Log.e("TrackManager", "decorateRequestParams: ", e3);
                        }
                    }
                    sb.append(m112678a(jSONObjectM114579d));
                    if (i3 < list.size() - 1) {
                        sb.append("\n");
                    }
                } catch (Throwable th) {
                    sb.append(m112678a(jSONObjectM114579d));
                    throw th;
                }
            }
        }
        return sb;
    }

    @Override // com.mbridge.msdk.tracker.InterfaceC17129d
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo112680a(C17138m c17138m, List<C17134i> list, JSONObject jSONObject) {
        HashMap map;
        if (list != null && list.size() != 0) {
            try {
                C16450c.m112669a(jSONObject);
                if (jSONObject == null) {
                    map = null;
                } else {
                    map = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, String.valueOf(jSONObject.opt(next)));
                    }
                }
                if (map == null) {
                    map = new HashMap();
                }
                StringBuilder sbM112679a = m112679a(list);
                map.put("tun", String.valueOf(C16485ab.m112924r()));
                map.put("data", sbM112679a.toString());
                return map;
            } catch (Exception unused) {
            } catch (OutOfMemoryError unused2) {
                if (c17138m != null) {
                    c17138m.m114649i();
                }
            } catch (Throwable unused3) {
                return null;
            }
        }
        return null;
    }
}
