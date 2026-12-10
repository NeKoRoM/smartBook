package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class RtspRequest {

    /* JADX INFO: renamed from: a */
    public final Uri f78446a;

    /* JADX INFO: renamed from: b */
    public final int f78447b;

    /* JADX INFO: renamed from: c */
    public final RtspHeaders f78448c;

    /* JADX INFO: renamed from: d */
    public final String f78449d;

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Method {
    }

    public RtspRequest(Uri uri, int i3, RtspHeaders rtspHeaders, String str) {
        this.f78446a = uri;
        this.f78447b = i3;
        this.f78448c = rtspHeaders;
        this.f78449d = str;
    }
}
