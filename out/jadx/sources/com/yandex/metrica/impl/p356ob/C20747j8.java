package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j8 */
/* JADX INFO: loaded from: classes.dex */
public class C20747j8 {

    /* JADX INFO: renamed from: c */
    private static final C20747j8 f147665c = new C20747j8(new C20076J7());

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20076J7 f147666a;

    /* JADX INFO: renamed from: b */
    private a f147667b = a.BLANK;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j8$a */
    /* JADX INFO: loaded from: classes5.dex */
    private enum a {
        BLANK,
        LOADING_ERROR,
        LOADED
    }

    @VisibleForTesting
    C20747j8(@NonNull C20076J7 c20076j7) {
        this.f147666a = c20076j7;
    }

    /* JADX INFO: renamed from: a */
    public static C20747j8 m132300a() {
        return f147665c;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m132301b() {
        a aVar = this.f147667b;
        a aVar2 = a.LOADED;
        if (aVar == aVar2) {
            return true;
        }
        if (aVar == a.LOADING_ERROR) {
            return false;
        }
        try {
            this.f147666a.getClass();
            System.loadLibrary("appmetrica-service-native");
            this.f147667b = aVar2;
            return true;
        } catch (Throwable unused) {
            this.f147667b = a.LOADING_ERROR;
            return false;
        }
    }
}
