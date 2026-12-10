package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fi */
/* JADX INFO: loaded from: classes9.dex */
public class C19987Fi {

    /* JADX INFO: renamed from: a */
    private final C20490Zm<String, InterfaceC20137Li> f145183a = new C20490Zm<>();

    /* JADX INFO: renamed from: b */
    private final HashMap<String, C20311Si> f145184b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private C20262Qi f145185c = null;

    /* JADX INFO: renamed from: d */
    private final InterfaceC20237Pi f145186d = new a();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fi$a */
    class a implements InterfaceC20237Pi {
        a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Fi$b */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        static final C19987Fi f145188a = new C19987Fi();
    }

    /* JADX INFO: renamed from: a */
    public static final C19987Fi m130310a() {
        return b.f145188a;
    }

    /* JADX INFO: renamed from: a */
    public C20311Si m130314a(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20783kh.b bVar) {
        C20311Si c20311Si = this.f145184b.get(c20553c4.m131879b());
        boolean z2 = true;
        if (c20311Si == null) {
            synchronized (this.f145184b) {
                try {
                    c20311Si = this.f145184b.get(c20553c4.m131879b());
                    if (c20311Si == null) {
                        c20311Si = new C20311Si(context, c20553c4.m131879b(), bVar, this.f145186d);
                        this.f145184b.put(c20553c4.m131879b(), c20311Si);
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z2) {
            c20311Si.m131305a(bVar);
        }
        return c20311Si;
    }

    /* JADX INFO: renamed from: a */
    public void m130315a(@NonNull C20553c4 c20553c4, @NonNull InterfaceC20137Li interfaceC20137Li) {
        synchronized (this.f145184b) {
            try {
                this.f145183a.m131741a(c20553c4.m131879b(), interfaceC20137Li);
                C20262Qi c20262Qi = this.f145185c;
                if (c20262Qi != null) {
                    interfaceC20137Li.mo130719a(c20262Qi);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
