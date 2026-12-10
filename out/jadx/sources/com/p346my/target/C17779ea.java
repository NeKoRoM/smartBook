package com.p346my.target;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.ea */
/* JADX INFO: loaded from: classes7.dex */
public class C17779ea {

    /* JADX INFO: renamed from: a */
    public static final C17779ea f128075a = new C17779ea();

    /* JADX INFO: renamed from: a */
    public static void m116729a(C17743ca c17743ca, Context context) {
        f128075a.m116740b(c17743ca, (Map) null, context);
    }

    /* JADX INFO: renamed from: a */
    public static void m116730a(List list, Context context) {
        f128075a.m116742b(list, (Map) null, context);
    }

    /* JADX INFO: renamed from: c */
    public static void m116731c(String str, Context context) {
        f128075a.m116741b(str, context);
    }

    /* JADX INFO: renamed from: c */
    public static void m116732c(List list, Map map, Context context) {
        f128075a.m116742b(list, map, context);
    }

    /* JADX INFO: renamed from: a */
    public String m116733a(String str) {
        return m116734a(str, true);
    }

    /* JADX INFO: renamed from: a */
    public String m116734a(String str, boolean z2) {
        if (z2) {
            str = C17898la.m117273a(str);
        }
        if (URLUtil.isNetworkUrl(str)) {
            return str;
        }
        AbstractC17864ja.m117087a("StatResolver: Invalid stat url: " + str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m116735a(C17743ca c17743ca) {
        String str;
        if (c17743ca instanceof C17724b8) {
            str = "StatResolver: Tracking progress stat value - " + ((C17724b8) c17743ca).m116515e() + ", url - " + c17743ca.m116623b();
        } else if (c17743ca instanceof C18059u7) {
            C18059u7 c18059u7 = (C18059u7) c17743ca;
            str = "StatResolver: Tracking ovv stat percent - " + c18059u7.f127857d + ", value - " + c18059u7.m118037f() + ", ovv - " + c18059u7.m118038g() + ", url - " + c17743ca.m116623b();
        } else if (c17743ca instanceof C17700a6) {
            C17700a6 c17700a6 = (C17700a6) c17743ca;
            str = "StatResolver: Tracking mrc stat percent - , percent - " + c17700a6.f127857d + ", duration - " + c17700a6.f127850f + ", url - " + c17743ca.m116623b();
        } else {
            str = "StatResolver: Tracking stat type - " + c17743ca.m116621a() + ", url - " + c17743ca.m116623b();
        }
        AbstractC17864ja.m117087a(str);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116736a(C17743ca c17743ca, Map map, Context context) {
        m116737a(c17743ca, map, null, context);
    }

    /* JADX INFO: renamed from: a */
    public final void m116737a(C17743ca c17743ca, Map map, C17754d2 c17754d2, Context context) {
        m116735a(c17743ca);
        String strM116734a = m116734a(c17743ca.m116623b(), c17743ca.m116624c());
        if (strM116734a == null) {
            return;
        }
        if (map != null && !map.isEmpty()) {
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry entry : map.entrySet()) {
                builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            strM116734a = strM116734a + builder.build().toString();
        }
        Context applicationContext = context.getApplicationContext();
        if (c17754d2 == null) {
            c17754d2 = C17754d2.m116649a();
        }
        c17754d2.m116485a(strM116734a, null, applicationContext);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116738a(String str, Context context) {
        String strM116733a = m116733a(str);
        if (strM116733a != null) {
            C17754d2.m116649a().m116485a(strM116733a, null, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116739a(List list, Map map, Context context) {
        C17754d2 c17754d2M116649a = C17754d2.m116649a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m116737a((C17743ca) it.next(), map, c17754d2M116649a, context);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m116740b(final C17743ca c17743ca, final Map map, final Context context) {
        if (c17743ca == null) {
            return;
        }
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.yb
            @Override // java.lang.Runnable
            public final void run() {
                this.f129632b.m116736a(c17743ca, map, context);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m116741b(final String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.wb
            @Override // java.lang.Runnable
            public final void run() {
                this.f129418b.m116738a(str, applicationContext);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m116742b(final List list, final Map map, final Context context) {
        if (list == null || list.size() == 0) {
            AbstractC17864ja.m117087a("No stats here, nothing to send");
        } else {
            AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.xb
                @Override // java.lang.Runnable
                public final void run() {
                    this.f129549b.m116739a(list, map, context);
                }
            });
        }
    }
}
