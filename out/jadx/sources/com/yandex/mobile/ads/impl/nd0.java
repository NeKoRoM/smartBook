package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes13.dex */
public class nd0 extends C21626ft {

    /* JADX INFO: renamed from: d */
    public final int f155870d;

    public nd0(int i3) {
        super(m139115a(i3, 1));
        this.f155870d = 1;
    }

    public nd0(IOException iOException, int i3, int i4) {
        super(iOException, m139115a(i3, i4));
        this.f155870d = i4;
    }

    public nd0(String str, int i3) {
        super(m139115a(i3, 1), str);
        this.f155870d = 1;
    }

    public nd0(String str, @Nullable IOException iOException, int i3) {
        super(m139115a(i3, 1), str, iOException);
        this.f155870d = 1;
    }

    /* JADX INFO: renamed from: a */
    private static int m139115a(int i3, int i4) {
        if (i3 == 2000 && i4 == 1) {
            return 2001;
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static nd0 m139116a(IOException iOException, int i3) {
        int i4;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i4 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i4 = 1004;
        } else {
            i4 = (message == null || !C21863je.m137755b(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i4 == 2007 ? new md0(iOException) : new nd0(iOException, i4, i3);
    }
}
