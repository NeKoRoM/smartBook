package com.mbridge.msdk.mbsignalcommon.mraid;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.mbsignalcommon.windvane.C16627a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mraid.c */
/* JADX INFO: loaded from: classes13.dex */
public final class C16622c {

    /* JADX INFO: renamed from: a */
    private static volatile ConcurrentHashMap<String, String> f124108a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private static ArrayList<String> f124109b = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public static C16627a m113532a(WindVaneWebView windVaneWebView, String str) {
        Set<String> setUnmodifiableSet;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.contains(CampaignEx.JSON_KEY_MRAID)) {
            return null;
        }
        C16627a c16627a = new C16627a();
        c16627a.f124145d = C16528z.m113184a("n+ztLkxpVTzBLkxgHN==");
        c16627a.f124146e = uri.getHost();
        int i3 = 0;
        if (f124109b.size() == 0) {
            for (Method method : InterfaceC16621b.class.getDeclaredMethods()) {
                f124109b.add(method.getName());
            }
        }
        if (!f124109b.contains(c16627a.f124146e) && windVaneWebView != null) {
            String campaignId = windVaneWebView.getCampaignId();
            String str2 = c16627a.f124146e;
            if (!TextUtils.isEmpty(campaignId)) {
                if (f124108a.containsKey(campaignId)) {
                    String strConcat = f124108a.get(campaignId);
                    if (!TextUtils.isEmpty(str2) && !strConcat.contains(str2)) {
                        if (strConcat.length() > 0) {
                            strConcat = strConcat.concat(StringUtils.COMMA);
                        }
                        f124108a.put(campaignId, strConcat.concat(str2));
                    }
                } else {
                    f124108a.put(campaignId, str2);
                }
            }
            C16620a.a.f124107a.m113524a(windVaneWebView, c16627a.f124146e);
            C16620a.a.f124107a.m113525a(windVaneWebView, c16627a.f124146e, "Specified command is not implemented");
            return null;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            setUnmodifiableSet = Collections.emptySet();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            do {
                int iIndexOf = encodedQuery.indexOf(38, i3);
                if (iIndexOf == -1) {
                    iIndexOf = encodedQuery.length();
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i3);
                if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                    iIndexOf2 = iIndexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i3, iIndexOf2)));
                i3 = iIndexOf + 1;
            } while (i3 < encodedQuery.length());
            setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str3 : setUnmodifiableSet) {
                jSONObject.put(str3, uri.getQueryParameter(str3));
            }
            c16627a.f124147f = jSONObject.toString();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return c16627a;
    }

    /* JADX INFO: renamed from: a */
    public static String m113533a(String str) {
        if (f124108a.containsKey(str)) {
            return f124108a.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m113534b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f124108a.remove(str);
    }
}
