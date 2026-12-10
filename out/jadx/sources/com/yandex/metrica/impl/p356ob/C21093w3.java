package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.billing_interface.C19802a;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w3 */
/* JADX INFO: loaded from: classes.dex */
public class C21093w3 implements InterfaceC21035u {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20253Q9 f149114a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private C20958r3 f149115b;

    public C21093w3(@NonNull Context context) {
        this(InterfaceC20154Ma.b.m130783a(C20958r3.class).mo130781a(context));
    }

    @VisibleForTesting
    C21093w3(@NonNull C20253Q9 c20253q9) {
        this.f149114a = c20253q9;
        this.f149115b = (C20958r3) c20253q9.m130988b();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public List<C19802a> m133310a() {
        return this.f149115b.f148532a;
    }

    /* JADX INFO: renamed from: a */
    public void m133311a(@NonNull List<C19802a> list, boolean z2) {
        for (C19802a c19802a : list) {
        }
        C20958r3 c20958r3 = new C20958r3(list, z2);
        this.f149115b = c20958r3;
        this.f149114a.m130987a(c20958r3);
    }

    /* JADX INFO: renamed from: b */
    public boolean m133312b() {
        return this.f149115b.f148533b;
    }
}
