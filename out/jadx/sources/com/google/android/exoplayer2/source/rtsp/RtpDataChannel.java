package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.upstream.DataSource;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
interface RtpDataChannel extends DataSource {

    /* JADX INFO: loaded from: classes7.dex */
    public interface Factory {
        /* JADX INFO: renamed from: a */
        Factory mo71825a();

        /* JADX INFO: renamed from: b */
        RtpDataChannel mo71826b(int i3);
    }

    /* JADX INFO: renamed from: c */
    int mo71821c();

    /* JADX INFO: renamed from: e */
    String mo71822e();

    /* JADX INFO: renamed from: f */
    boolean mo71823f();

    /* JADX INFO: renamed from: h */
    RtspMessageChannel.InterleavedBinaryDataListener mo71824h();
}
