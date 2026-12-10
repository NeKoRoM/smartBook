package com.json.adqualitysdk.sdk;

import android.content.Context;
import com.json.adqualitysdk.sdk.p209i.C13276r;

/* JADX INFO: loaded from: classes5.dex */
public abstract class IronSourceAdQuality {
    public static final String TAG = "ISAdQuality Agent SDK";
    public static final String VERSION = "7.22.0";

    public static IronSourceAdQuality getInstance() {
        return C13276r.m93362();
    }

    public static String getSDKVersion() {
        return "7.22.0";
    }

    public abstract void changeUserId(String str);

    public abstract void initialize(Context context, String str);

    public abstract void initialize(Context context, String str, ISAdQualityConfig iSAdQualityConfig);

    public abstract void sendCustomMediationRevenue(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue);

    public abstract void setAdListener(ISAdQualityAdListener iSAdQualityAdListener);

    public abstract void setSegment(ISAdQualitySegment iSAdQualitySegment);

    @Deprecated
    public abstract void setUserConsent(boolean z2);

    public abstract void shutdown();
}
