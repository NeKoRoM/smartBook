package com.google.android.exoplayer2.source.rtsp;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class RtspResponse {

    /* JADX INFO: renamed from: a */
    public final int f78450a;

    /* JADX INFO: renamed from: b */
    public final RtspHeaders f78451b;

    /* JADX INFO: renamed from: c */
    public final String f78452c;

    public RtspResponse(int i3, RtspHeaders rtspHeaders) {
        this(i3, rtspHeaders, "");
    }

    public RtspResponse(int i3, RtspHeaders rtspHeaders, String str) {
        this.f78450a = i3;
        this.f78451b = rtspHeaders;
        this.f78452c = str;
    }
}
