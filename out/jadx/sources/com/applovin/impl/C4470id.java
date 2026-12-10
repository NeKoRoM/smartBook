package com.applovin.impl;

import android.media.MediaCodec;

/* JADX INFO: renamed from: com.applovin.impl.id */
/* JADX INFO: loaded from: classes10.dex */
public class C4470id extends AbstractC4747n5 {

    /* JADX INFO: renamed from: a */
    public final C4506jd f55207a;

    /* JADX INFO: renamed from: b */
    public final String f55208b;

    public C4470id(Throwable th, C4506jd c4506jd) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(c4506jd == null ? null : c4506jd.f55459a);
        super(sb.toString(), th);
        this.f55207a = c4506jd;
        this.f55208b = AbstractC5288xp.f60487a >= 21 ? m48802a(th) : null;
    }

    /* JADX INFO: renamed from: a */
    private static String m48802a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
