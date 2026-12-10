package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.SparseArray;
import io.appmetrica.analytics.AppMetrica;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.uc */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC24497uc {
    /* JADX INFO: renamed from: a */
    public final int m145883a() {
        return AppMetrica.getLibraryApiLevel();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo145355a(int i3);

    /* JADX INFO: renamed from: a */
    public final synchronized void m145884a(Context context) {
        try {
            int iMo145356b = mo145356b();
            int libraryApiLevel = AppMetrica.getLibraryApiLevel();
            if (iMo145356b != libraryApiLevel) {
                if (iMo145356b < libraryApiLevel) {
                    SparseArray sparseArrayMo145357c = mo145357c();
                    while (true) {
                        iMo145356b++;
                        if (iMo145356b > libraryApiLevel) {
                            break;
                        }
                        InterfaceC24471tc interfaceC24471tc = (InterfaceC24471tc) sparseArrayMo145357c.get(iMo145356b);
                        if (interfaceC24471tc != null) {
                            interfaceC24471tc.mo145833a(context);
                        }
                    }
                }
                mo145355a(libraryApiLevel);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo145356b();

    /* JADX INFO: renamed from: c */
    public abstract SparseArray mo145357c();
}
