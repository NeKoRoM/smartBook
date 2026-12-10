package com.google.android.exoplayer2.upstream;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class DataSourceException extends IOException {

    /* JADX INFO: renamed from: b */
    public final int f80028b;

    public DataSourceException(int i3) {
        this.f80028b = i3;
    }

    public DataSourceException(String str, int i3) {
        super(str);
        this.f80028b = i3;
    }

    public DataSourceException(String str, Throwable th, int i3) {
        super(str, th);
        this.f80028b = i3;
    }

    public DataSourceException(Throwable th, int i3) {
        super(th);
        this.f80028b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m73284a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f80028b == 2008) {
                return true;
            }
        }
        return false;
    }
}
