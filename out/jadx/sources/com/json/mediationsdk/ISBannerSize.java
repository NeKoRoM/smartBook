package com.json.mediationsdk;

import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes4.dex */
public class ISBannerSize {

    /* JADX INFO: renamed from: a */
    private final int f101350a;

    /* JADX INFO: renamed from: b */
    private final int f101351b;

    /* JADX INFO: renamed from: c */
    private final String f101352c;
    public ISContainerParams containerParams;

    /* JADX INFO: renamed from: d */
    private boolean f101353d;
    public static final ISBannerSize BANNER = C13775l.m96465a(C13775l.f101742a, 320, 50);
    public static final ISBannerSize LARGE = C13775l.m96465a(C13775l.f101743b, 320, 90);
    public static final ISBannerSize RECTANGLE = C13775l.m96465a(C13775l.f101744c, 300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);

    /* JADX INFO: renamed from: e */
    protected static final ISBannerSize f101349e = C13775l.m96464a();
    public static final ISBannerSize SMART = C13775l.m96465a(C13775l.f101746e, 0, 0);

    public ISBannerSize(int i3, int i4) {
        this(C13775l.f101747f, i3, i4);
    }

    public ISBannerSize(String str, int i3, int i4) {
        this.f101352c = str;
        this.f101350a = i3;
        this.f101351b = i4;
        this.containerParams = new ISContainerParams(i3, i4);
    }

    public static int getMaximalAdaptiveHeight(int i3) {
        return C13775l.m96477b(i3);
    }

    public String getDescription() {
        return this.f101352c;
    }

    public int getHeight() {
        return this.f101351b;
    }

    public int getWidth() {
        return this.f101350a;
    }

    public boolean isAdaptive() {
        return this.f101353d;
    }

    public boolean isSmart() {
        return this.f101352c.equals(C13775l.f101746e);
    }

    public void setAdaptive(boolean z2) {
        this.f101353d = z2;
    }

    public void setContainerParams(ISContainerParams iSContainerParams) {
        if (C13775l.m96476a(iSContainerParams, this.f101350a, this.f101351b)) {
            this.containerParams = iSContainerParams;
        }
    }
}
