package com.fasterxml.jackson.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes6.dex */
public enum JsonEncoding {
    UTF8(C16907C.UTF8_NAME, false, 8),
    UTF16_BE("UTF-16BE", true, 16),
    UTF16_LE("UTF-16LE", false, 16),
    UTF32_BE("UTF-32BE", true, 32),
    UTF32_LE("UTF-32LE", false, 32);


    /* JADX INFO: renamed from: b */
    private final String f69378b;

    /* JADX INFO: renamed from: c */
    private final boolean f69379c;

    /* JADX INFO: renamed from: d */
    private final int f69380d;

    JsonEncoding(String str, boolean z2, int i3) {
        this.f69378b = str;
        this.f69379c = z2;
        this.f69380d = i3;
    }

    /* JADX INFO: renamed from: a */
    public int m61870a() {
        return this.f69380d;
    }

    /* JADX INFO: renamed from: b */
    public String m61871b() {
        return this.f69378b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m61872c() {
        return this.f69379c;
    }
}
