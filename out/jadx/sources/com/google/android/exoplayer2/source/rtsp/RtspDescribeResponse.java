package com.google.android.exoplayer2.source.rtsp;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
final class RtspDescribeResponse {

    /* JADX INFO: renamed from: a */
    public final RtspHeaders f78350a;

    /* JADX INFO: renamed from: b */
    public final int f78351b;

    /* JADX INFO: renamed from: c */
    public final SessionDescription f78352c;

    public RtspDescribeResponse(RtspHeaders rtspHeaders, int i3, SessionDescription sessionDescription) {
        this.f78350a = rtspHeaders;
        this.f78351b = i3;
        this.f78352c = sessionDescription;
    }
}
