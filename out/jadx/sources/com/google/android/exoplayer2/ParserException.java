package com.google.android.exoplayer2;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class ParserException extends IOException {

    /* JADX INFO: renamed from: b */
    public final boolean f73978b;

    /* JADX INFO: renamed from: c */
    public final int f73979c;

    protected ParserException(String str, Throwable th, boolean z2, int i3) {
        super(str, th);
        this.f73978b = z2;
        this.f73979c = i3;
    }

    /* JADX INFO: renamed from: a */
    public static ParserException m67974a(String str, Throwable th) {
        return new ParserException(str, th, true, 1);
    }

    /* JADX INFO: renamed from: b */
    public static ParserException m67975b(String str, Throwable th) {
        return new ParserException(str, th, true, 0);
    }

    /* JADX INFO: renamed from: c */
    public static ParserException m67976c(String str, Throwable th) {
        return new ParserException(str, th, true, 4);
    }

    /* JADX INFO: renamed from: d */
    public static ParserException m67977d(String str, Throwable th) {
        return new ParserException(str, th, false, 4);
    }

    /* JADX INFO: renamed from: e */
    public static ParserException m67978e(String str) {
        return new ParserException(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + "{contentIsMalformed=" + this.f73978b + ", dataType=" + this.f73979c + "}";
    }
}
