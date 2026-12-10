package com.p346my.target;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.d7 */
/* JADX INFO: loaded from: classes14.dex */
public class C17759d7 extends AbstractC17951o {
    /* JADX INFO: renamed from: a */
    public static AbstractC17951o m116665a() {
        return new C17759d7();
    }

    @Override // com.p346my.target.AbstractC17951o
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C17793f7 mo116413a(String str, C18018s c18018s, C17793f7 c17793f7, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        C17904m c17904m;
        int i3;
        JSONObject jSONObjectM117485a = AbstractC17951o.m117485a(str, aVar, c18024s5, list, c17921n);
        if (jSONObjectM117485a == null) {
            c17904m = C17904m.f128499j;
        } else {
            JSONArray jSONArrayNames = jSONObjectM117485a.names();
            if (jSONArrayNames == null) {
                c17904m = C17904m.f128498i;
            } else {
                C17810g7 c17810g7M116851a = C17810g7.m116851a(c18018s, c17853j, context);
                boolean z2 = false;
                C17793f7 c17793f7M116667a = null;
                int i4 = 0;
                while (i4 < jSONArrayNames.length()) {
                    String strOptString = jSONArrayNames.optString(i4);
                    if ("appwall".equals(strOptString) || "showcaseApps".equals(strOptString) || "showcaseGames".equals(strOptString) || "showcase".equals(strOptString)) {
                        i3 = i4;
                        c17793f7M116667a = m116667a(strOptString, jSONObjectM117485a, c17810g7M116851a, c18018s, c17853j, context);
                        if (c17793f7M116667a != null && !c17793f7M116667a.m116771c().isEmpty()) {
                            z2 = true;
                            break;
                        }
                    } else {
                        i3 = i4;
                    }
                    i4 = i3 + 1;
                }
                if (z2) {
                    c17793f7M116667a.m116770a(c18018s.m117800E());
                    c17793f7M116667a.m116769a(jSONObjectM117485a);
                    return c17793f7M116667a;
                }
                c17904m = C17904m.f128502m;
            }
        }
        c17921n.m117358a(c17904m);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C17793f7 m116667a(String str, JSONObject jSONObject, C17810g7 c17810g7, C18018s c18018s, C17853j c17853j, Context context) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners")) == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        C17793f7 c17793f7M116766b = C17793f7.m116766b(str);
        c17810g7.m116852a(jSONObjectOptJSONObject, c17793f7M116766b);
        C17701a7 c17701a7M116430a = C17701a7.m116430a(c17793f7M116766b, c18018s, c17853j, context);
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject2 != null) {
                C18138z6 c18138z6NewBanner = C18138z6.newBanner();
                c17701a7M116430a.m116431a(jSONObjectOptJSONObject2, c18138z6NewBanner);
                String bundleId = c18138z6NewBanner.getBundleId();
                if (!TextUtils.isEmpty(bundleId)) {
                    c18138z6NewBanner.setAppInstalled(m116668a(context, bundleId));
                }
                c17793f7M116766b.m116768a(c18138z6NewBanner);
            }
        }
        return c17793f7M116766b;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116668a(Context context, String str) {
        List<ResolveInfo> listQueryIntentActivities;
        PackageManager packageManager = context.getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return false;
        }
        try {
            listQueryIntentActivities = packageManager.queryIntentActivities(launchIntentForPackage, 65536);
        } catch (Throwable unused) {
            listQueryIntentActivities = null;
        }
        return (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }
}
