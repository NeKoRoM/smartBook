package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.AbstractC20690h5;
import com.yandex.metrica.impl.p356ob.C20471Z3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i5 */
/* JADX INFO: loaded from: classes10.dex */
public class C20717i5<T extends AbstractC20690h5, C extends C20471Z3> extends C20498a5<T, C> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i5$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements C20498a5.a<T> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20023H4 f147584a;

        a(C20717i5 c20717i5, C20023H4 c20023h4) {
            this.f147584a = c20023h4;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20498a5.a
        /* JADX INFO: renamed from: a */
        public boolean mo131776a(Object obj, C20766k0 c20766k0) {
            return ((AbstractC20690h5) obj).mo132213a(c20766k0, this.f147584a);
        }
    }

    public C20717i5(@NonNull AbstractC20636f5<T> abstractC20636f5, @NonNull C c3) {
        super(abstractC20636f5, c3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m132267a(@NonNull C20766k0 c20766k0, @NonNull C20023H4 c20023h4) {
        return m131775a(c20766k0, new a(this, c20023h4));
    }
}
