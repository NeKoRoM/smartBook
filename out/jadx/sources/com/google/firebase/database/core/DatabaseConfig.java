package com.google.firebase.database.core;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.Logger;

/* JADX INFO: loaded from: classes13.dex */
public class DatabaseConfig extends Context {

    /* JADX INFO: renamed from: com.google.firebase.database.core.DatabaseConfig$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C119351 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90322a;

        static {
            int[] iArr = new int[Logger.Level.values().length];
            f90322a = iArr;
            try {
                iArr[Logger.Level.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90322a[Logger.Level.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90322a[Logger.Level.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90322a[Logger.Level.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90322a[Logger.Level.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m84171J(TokenProvider tokenProvider) {
        this.f90307d = tokenProvider;
    }

    /* JADX INFO: renamed from: K */
    public void m84172K(TokenProvider tokenProvider) {
        this.f90306c = tokenProvider;
    }

    /* JADX INFO: renamed from: L */
    public synchronized void m84173L(FirebaseApp firebaseApp) {
        this.f90315l = firebaseApp;
    }

    /* JADX INFO: renamed from: M */
    public synchronized void m84174M(String str) {
        m84153b();
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Session identifier is not allowed to be empty or null!");
        }
        this.f90309f = str;
    }
}
