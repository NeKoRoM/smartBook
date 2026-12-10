package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class DataSourceException extends IOException {

    /* JADX INFO: renamed from: b */
    public final int f40067b;

    public DataSourceException(int i3) {
        this.f40067b = i3;
    }

    public DataSourceException(String str, int i3) {
        super(str);
        this.f40067b = i3;
    }

    public DataSourceException(String str, Throwable th, int i3) {
        super(str, th);
        this.f40067b = i3;
    }

    public DataSourceException(Throwable th, int i3) {
        super(th);
        this.f40067b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33119a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f40067b == 2008) {
                return true;
            }
        }
        return false;
    }
}
