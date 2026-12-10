package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.em */
/* JADX INFO: loaded from: classes8.dex */
public final class C21557em {

    /* JADX INFO: renamed from: a */
    public static final Charset f152017a = Charset.forName(C16907C.ASCII_NAME);

    /* JADX INFO: renamed from: b */
    public static final Charset f152018b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c */
    public static final Charset f152019c = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: d */
    public static final Charset f152020d;

    /* JADX INFO: renamed from: e */
    public static final Charset f152021e;

    static {
        Charset.forName("UTF-16BE");
        f152020d = Charset.forName("UTF-16LE");
        f152021e = Charset.forName(C16907C.UTF16_NAME);
    }
}
