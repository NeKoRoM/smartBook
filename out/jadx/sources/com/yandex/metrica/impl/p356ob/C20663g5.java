package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.impl.p356ob.C20635f4;
import com.yandex.metrica.impl.p356ob.InterfaceC20852n5;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g5 */
/* JADX INFO: loaded from: classes6.dex */
public class C20663g5<T extends InterfaceC20852n5, C extends C20635f4> extends C20498a5<T, C> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g5$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements C20498a5.a<T> {
        a(C20663g5 c20663g5) {
        }

        @Override // com.yandex.metrica.impl.p356ob.C20498a5.a
        /* JADX INFO: renamed from: a */
        public boolean mo131776a(Object obj, C20766k0 c20766k0) {
            return ((InterfaceC20852n5) obj).mo130021a(c20766k0);
        }
    }

    public C20663g5(AbstractC20636f5<T> abstractC20636f5, C c3) {
        super(abstractC20636f5, c3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m132161a(C20766k0 c20766k0) {
        return m131775a(c20766k0, new a(this));
    }
}
