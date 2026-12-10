package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class zzgu extends zzge {
    public final int zzb;

    public zzgu(zzgi zzgiVar, int i3, int i4) {
        super(zzb(AdError.REMOTE_ADS_SERVICE_ERROR, 1));
        this.zzb = 1;
    }

    public zzgu(IOException iOException, zzgi zzgiVar, int i3, int i4) {
        super(iOException, zzb(i3, i4));
        this.zzb = i4;
    }

    public zzgu(String str, zzgi zzgiVar, int i3, int i4) {
        super(str, zzb(i3, i4));
        this.zzb = i4;
    }

    public zzgu(String str, @Nullable IOException iOException, zzgi zzgiVar, int i3, int i4) {
        super(str, iOException, zzb(i3, i4));
        this.zzb = i4;
    }

    public static zzgu zza(IOException iOException, zzgi zzgiVar, int i3) {
        int i4;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i4 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i4 = 1004;
        } else {
            i4 = (message == null || !zzfwa.zza(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i4 == 2007 ? new zzgt(iOException, zzgiVar) : new zzgu(iOException, zzgiVar, i4, i3);
    }

    private static int zzb(int i3, int i4) {
        if (i3 == 2000) {
            return i4 != 1 ? 2000 : 2001;
        }
        return i3;
    }
}
