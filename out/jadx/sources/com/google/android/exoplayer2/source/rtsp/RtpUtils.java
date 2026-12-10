package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class RtpUtils {
    /* JADX INFO: renamed from: a */
    public static DataSpec m71870a(int i3) {
        return new DataSpec(Uri.parse(Util.m73963D("%s:%d", "rtp://0.0.0.0", Integer.valueOf(i3))));
    }
}
