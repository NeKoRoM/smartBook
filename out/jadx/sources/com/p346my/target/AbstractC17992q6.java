package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.p346my.target.common.models.Disclaimer;
import com.p346my.target.nativeads.banners.NativeBanner;
import com.p346my.target.nativeads.banners.NativePromoBanner;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.q6 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC17992q6 {
    /* JADX INFO: renamed from: a */
    public static String m117672a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Disclaimer disclaimer, String str9, float f3, int i3, boolean z2, Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("instance_id", C18003r1.m117713b().m117716a(context));
            jSONObject.put("network", str);
            jSONObject.put("navigationType", str2);
            m117676a(jSONObject, "storeType", str3);
            m117676a(jSONObject, "title", str4);
            m117676a(jSONObject, "ctaText", str5);
            m117676a(jSONObject, C14170v8.i.f104218D, str6);
            m117676a(jSONObject, "ageRestrictions", str7);
            m117676a(jSONObject, "disclaimer", str8);
            if (disclaimer != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("disclaimerType", disclaimer.disclaimerType);
                jSONObject2.put("disclaimerText", disclaimer.text);
                jSONObject.put("disclaimerInfo", jSONObject2);
            }
            if (f3 > 0.0f) {
                jSONObject.put(CampaignEx.JSON_KEY_STAR, String.valueOf(f3));
            }
            if (i3 > 0) {
                jSONObject.put("votes", String.valueOf(i3));
            }
            m117676a(jSONObject, "description", str9);
            if (z2) {
                jSONObject.put("hasVideo", C13781a.f101796g);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m117673a(String str, Context context) {
        if (str == null) {
            return;
        }
        C17696a2.m116404a().m116485a("https://ad.mail.ru/mobile/adcontext", AbstractC17923n1.m117365b(str), context);
    }

    /* JADX INFO: renamed from: a */
    public static void m117676a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m117677b(final String str, final NativeBanner nativeBanner, final Context context) {
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.he
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                NativeBanner nativeBanner2 = nativeBanner;
                Context context2 = context;
                AbstractC17992q6.m117673a(AbstractC17992q6.m117672a(str2, nativeBanner2.getNavigationType(), nativeBanner2.getStoreType(), nativeBanner2.getTitle(), nativeBanner2.getCtaText(), nativeBanner2.getDomain(), nativeBanner2.getAgeRestrictions(), nativeBanner2.getDisclaimer(), nativeBanner2.getDisclaimerInfo(), nativeBanner2.getDescription(), nativeBanner2.getRating(), nativeBanner2.getVotes(), false, context2), context2);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m117678b(final String str, final NativePromoBanner nativePromoBanner, final Context context) {
        AbstractC17733c0.m116552d(new Runnable() { // from class: com.my.target.ie
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                NativePromoBanner nativePromoBanner2 = nativePromoBanner;
                Context context2 = context;
                AbstractC17992q6.m117673a(AbstractC17992q6.m117672a(str2, nativePromoBanner2.getNavigationType(), nativePromoBanner2.getStoreType(), nativePromoBanner2.getTitle(), nativePromoBanner2.getCtaText(), nativePromoBanner2.getDomain(), nativePromoBanner2.getAgeRestrictions(), nativePromoBanner2.getDisclaimer(), nativePromoBanner2.getDisclaimerInfo(), nativePromoBanner2.getDescription(), nativePromoBanner2.getRating(), nativePromoBanner2.getVotes(), nativePromoBanner2.hasVideo(), context2), context2);
            }
        });
    }
}
