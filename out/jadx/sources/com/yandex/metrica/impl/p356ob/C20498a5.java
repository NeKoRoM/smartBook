package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.InterfaceC20743j4;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a5 */
/* JADX INFO: loaded from: classes10.dex */
public class C20498a5<T, C extends InterfaceC20743j4> {

    /* JADX INFO: renamed from: a */
    private final AbstractC20636f5<T> f146993a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a5$a */
    protected interface a<T> {
        /* JADX INFO: renamed from: a */
        boolean mo131776a(T t2, C20766k0 c20766k0);
    }

    protected C20498a5(AbstractC20636f5<T> abstractC20636f5, C c3) {
        this.f146993a = abstractC20636f5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    protected boolean m131775a(@NonNull C20766k0 c20766k0, @NonNull a<T> aVar) {
        Iterator<Object> it = this.f146993a.mo131855a(c20766k0.m132431n()).m131881a().iterator();
        while (it.hasNext()) {
            if (aVar.mo131776a(it.next(), c20766k0)) {
                return true;
            }
        }
        return false;
    }
}
