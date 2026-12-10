package com.mbridge.msdk.mbsignalcommon.windvane;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.e */
/* JADX INFO: loaded from: classes12.dex */
public enum EnumC16631e {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    PNG("png", "image/png"),
    WEBP("webp", "image/webp"),
    GIF("gif", "image/gif"),
    HTM("htm", "text/html"),
    HTML("html", "text/html");


    /* JADX INFO: renamed from: j */
    private String f124159j;

    /* JADX INFO: renamed from: k */
    private String f124160k;

    EnumC16631e(String str, String str2) {
        this.f124159j = str;
        this.f124160k = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m113550a() {
        return this.f124159j;
    }

    /* JADX INFO: renamed from: b */
    public final String m113551b() {
        return this.f124160k;
    }
}
