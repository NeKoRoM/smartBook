package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class UnrecognizedInputFormatException extends ParserException {

    /* JADX INFO: renamed from: d */
    public final Uri f77307d;

    public UnrecognizedInputFormatException(String str, Uri uri) {
        super(str, null, false, 1);
        this.f77307d = uri;
    }
}
