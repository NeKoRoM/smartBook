package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes13.dex */
public class BannerBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: a */
    private int f124008a;

    /* JADX INFO: renamed from: b */
    private int f124009b;

    public BannerBidRequestParams(String str, String str2, int i3, int i4) {
        super(str, str2);
        this.f124008a = i4;
        this.f124009b = i3;
    }

    public BannerBidRequestParams(String str, String str2, String str3, int i3, int i4) {
        super(str, str2, str3);
        this.f124008a = i4;
        this.f124009b = i3;
    }

    public int getHeight() {
        return this.f124008a;
    }

    public int getWidth() {
        return this.f124009b;
    }

    public void setHeight(int i3) {
        this.f124008a = i3;
    }

    public void setWidth(int i3) {
        this.f124009b = i3;
    }
}
