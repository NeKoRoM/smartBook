package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fj */
/* JADX INFO: loaded from: classes12.dex */
public class C19988Fj {

    /* JADX INFO: renamed from: b */
    @Nullable
    private static volatile C19988Fj f145189b;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20516an f145190a;

    @VisibleForTesting
    C19988Fj(@NonNull C20516an c20516an) {
        this.f145190a = c20516an;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C19988Fj m130316a(@NonNull Context context) {
        if (f145189b == null) {
            synchronized (C19988Fj.class) {
                try {
                    if (f145189b == null) {
                        f145189b = new C19988Fj(new C20516an(context, "uuid.dat"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f145189b;
    }

    /* JADX INFO: renamed from: a */
    public C19963Ej m130317a(@NonNull Context context, @NonNull InterfaceC19913Cj interfaceC19913Cj) {
        return new C19963Ej(interfaceC19913Cj, new C20038Hj(context, new C20119L0()), this.f145190a, new C20013Gj(context, new C20119L0(), new C20290Rm()));
    }

    /* JADX INFO: renamed from: b */
    public C19963Ej m130318b(@NonNull Context context, @NonNull InterfaceC19913Cj interfaceC19913Cj) {
        return new C19963Ej(interfaceC19913Cj, new C19888Bj(), this.f145190a, new C20013Gj(context, new C20119L0(), new C20290Rm()));
    }
}
