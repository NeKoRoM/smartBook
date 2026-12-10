package com.applovin.sdk;

import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Locale;

/* JADX INFO: loaded from: classes14.dex */
public class AppLovinAdSize {
    public static final int SPAN = -1;

    /* JADX INFO: renamed from: a */
    private final String f61068a;

    /* JADX INFO: renamed from: b */
    private final int f61069b;

    /* JADX INFO: renamed from: c */
    private final int f61070c;
    public static final AppLovinAdSize BANNER = new AppLovinAdSize(-1, 50, C13775l.f101742a);
    public static final AppLovinAdSize LEADER = new AppLovinAdSize(-1, 90, "LEADER");
    public static final AppLovinAdSize MREC = new AppLovinAdSize(300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, "MREC");
    public static final AppLovinAdSize INTERSTITIAL = new AppLovinAdSize(-1, -1, "INTER");
    public static final AppLovinAdSize NATIVE = new AppLovinAdSize(-1, -1, "NATIVE");

    private AppLovinAdSize(int i3, int i4, String str) {
        this.f61069b = i3;
        this.f61070c = i4;
        this.f61068a = str;
    }

    public static AppLovinAdSize fromString(String str) {
        if (C13775l.f101742a.equalsIgnoreCase(str)) {
            return BANNER;
        }
        if ("MREC".equalsIgnoreCase(str)) {
            return MREC;
        }
        if ("LEADER".equalsIgnoreCase(str)) {
            return LEADER;
        }
        if ("INTERSTITIAL".equalsIgnoreCase(str) || "INTER".equalsIgnoreCase(str)) {
            return INTERSTITIAL;
        }
        if ("NATIVE".equalsIgnoreCase(str)) {
            return NATIVE;
        }
        throw new IllegalArgumentException("Unknown Ad Size: " + str);
    }

    public int getHeight() {
        return this.f61070c;
    }

    public String getLabel() {
        return this.f61068a.toUpperCase(Locale.ENGLISH);
    }

    public int getWidth() {
        return this.f61069b;
    }

    public String toString() {
        return getLabel();
    }
}
