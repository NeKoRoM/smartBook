package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w5 */
/* JADX INFO: loaded from: classes2.dex */
public class C21095w5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20664g6 f149117b;

    public C21095w5(@NonNull C20635f4 c20635f4) {
        this(c20635f4, c20635f4.m132093j());
    }

    @VisibleForTesting
    C21095w5(@NonNull C20635f4 c20635f4, @NonNull C20664g6 c20664g6) {
        super(c20635f4);
        this.f149117b = c20664g6;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        if (TextUtils.isEmpty(c20766k0.m132424g())) {
            return false;
        }
        c20766k0.m132411a(this.f149117b.m132163a(c20766k0.m132424g()));
        return false;
    }
}
