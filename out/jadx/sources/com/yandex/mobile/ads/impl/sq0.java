package com.yandex.mobile.ads.impl;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes6.dex */
public class sq0 extends C21373bw {

    /* JADX INFO: renamed from: b */
    @Nullable
    public final String f158430b;

    public sq0(IllegalStateException illegalStateException, @Nullable tq0 tq0Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(tq0Var == null ? null : tq0Var.f158901a);
        super(sb.toString(), illegalStateException);
        this.f158430b = u12.f159069a >= 21 ? m140813a(illegalStateException) : null;
    }

    @Nullable
    @RequiresApi
    /* JADX INFO: renamed from: a */
    private static String m140813a(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        return null;
    }
}
