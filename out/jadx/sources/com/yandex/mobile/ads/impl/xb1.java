package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class xb1 extends Exception implements InterfaceC21614fk {

    /* JADX INFO: renamed from: b */
    public final int f160832b;

    /* JADX INFO: renamed from: c */
    public final long f160833c;

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.rw2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return new xb1(bundle);
            }
        };
    }

    protected xb1(Bundle bundle) {
        this(bundle.getString(m142699a(2)), m142700a(bundle), bundle.getInt(m142699a(0), 1000), bundle.getLong(m142699a(1), SystemClock.elapsedRealtime()));
    }

    protected xb1(@Nullable String str, @Nullable Throwable th, int i3, long j3) {
        super(str, th);
        this.f160832b = i3;
        this.f160833c = j3;
    }

    /* JADX INFO: renamed from: a */
    protected static String m142699a(int i3) {
        return Integer.toString(i3, 36);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Throwable m142700a(Bundle bundle) {
        String string = bundle.getString(Integer.toString(3, 36));
        String string2 = bundle.getString(Integer.toString(4, 36));
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, xb1.class.getClassLoader());
            Throwable th = Throwable.class.isAssignableFrom(cls) ? (Throwable) cls.getConstructor(String.class).newInstance(string2) : null;
            return th == null ? new RemoteException(string2) : th;
        } catch (Throwable unused) {
            return new RemoteException(string2);
        }
    }
}
