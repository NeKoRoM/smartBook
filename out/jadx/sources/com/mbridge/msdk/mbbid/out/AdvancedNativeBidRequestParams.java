package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes6.dex */
public class AdvancedNativeBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: a */
    private int f124006a;

    /* JADX INFO: renamed from: b */
    private int f124007b;

    public AdvancedNativeBidRequestParams(String str, String str2, int i3, int i4) {
        super(str, str2);
        this.f124006a = i4;
        this.f124007b = i3;
    }

    public AdvancedNativeBidRequestParams(String str, String str2, String str3, int i3, int i4) {
        super(str, str2, str3);
        this.f124006a = i4;
        this.f124007b = i3;
    }

    public int getHeight() {
        return this.f124006a;
    }

    public int getWidth() {
        return this.f124007b;
    }

    public void setHeight(int i3) {
        this.f124006a = i3;
    }

    public void setWidth(int i3) {
        this.f124007b = i3;
    }
}
