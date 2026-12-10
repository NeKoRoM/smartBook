package com.applovin.sdk;

import android.content.Context;
import androidx.annotation.Nullable;
import com.applovin.impl.AbstractC4123a4;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;

/* JADX INFO: loaded from: classes8.dex */
public class AppLovinPrivacySettings {
    @Nullable
    public static Boolean getAdditionalConsentStatus(int i3) {
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j != null) {
            return c5018j.m52068j0().m50889a(i3);
        }
        C5030n.m52223h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getAdditionalConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    @Nullable
    public static Boolean getPurposeConsentStatus(int i3) {
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j != null) {
            return c5018j.m52068j0().m50891b(i3);
        }
        C5030n.m52223h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getPurposeConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    @Nullable
    public static Boolean getSpecialFeatureOptInStatus(int i3) {
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j != null) {
            return c5018j.m52068j0().m50893c(i3);
        }
        C5030n.m52223h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getSpecialFeatureOptInStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    @Nullable
    public static Boolean getTcfVendorConsentStatus(int i3) {
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j != null) {
            return c5018j.m52068j0().m50895d(i3);
        }
        C5030n.m52223h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getTcfVendorConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    }

    public static boolean hasUserConsent(Context context) {
        Boolean boolM45770b = AbstractC4123a4.m45764b().m45770b(context);
        if (boolM45770b != null) {
            return boolM45770b.booleanValue();
        }
        return false;
    }

    public static boolean isDoNotSell(Context context) {
        Boolean boolM45770b = AbstractC4123a4.m45759a().m45770b(context);
        if (boolM45770b != null) {
            return boolM45770b.booleanValue();
        }
        return false;
    }

    public static boolean isDoNotSellSet(Context context) {
        return AbstractC4123a4.m45759a().m45770b(context) != null;
    }

    public static boolean isUserConsentSet(Context context) {
        return AbstractC4123a4.m45764b().m45770b(context) != null;
    }

    public static void setDoNotSell(boolean z2, Context context) {
        C5030n.m52222g("AppLovinPrivacySettings", "setDoNotSell()");
        if (AbstractC4123a4.m45763a(z2, context)) {
            AppLovinSdk.reinitializeAll(null, Boolean.valueOf(z2));
        }
    }

    public static void setHasUserConsent(boolean z2, Context context) {
        C5030n.m52222g("AppLovinPrivacySettings", "setHasUserConsent()");
        if (AbstractC4123a4.m45765b(z2, context)) {
            AppLovinSdk.reinitializeAll(Boolean.valueOf(z2), null);
        }
    }
}
