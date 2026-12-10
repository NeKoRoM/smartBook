package com.mbridge.msdk.mbbid.common;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbid.common.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC16583c {

    /* JADX INFO: renamed from: a */
    private String f124002a;

    /* JADX INFO: renamed from: b */
    private String f124003b;

    /* JADX INFO: renamed from: c */
    private String f124004c;

    public AbstractC16583c(String str, String str2) {
        this.f124002a = str;
        this.f124003b = str2;
    }

    public AbstractC16583c(String str, String str2, String str3) {
        this.f124002a = str;
        this.f124003b = str2;
        this.f124004c = str3;
    }

    public String getmFloorPrice() {
        return this.f124004c;
    }

    public String getmPlacementId() {
        return this.f124002a;
    }

    public String getmUnitId() {
        return this.f124003b;
    }

    public void setmFloorPrice(String str) {
        this.f124004c = str;
    }

    public void setmPlacementId(String str) {
        this.f124002a = str;
    }

    public void setmUnitId(String str) {
        this.f124003b = str;
    }
}
