package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.InterfaceC20743j4;
import com.yandex.metrica.impl.p356ob.InterfaceC20824m4;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s4 */
/* JADX INFO: loaded from: classes10.dex */
public class C20986s4<COMPONENT extends InterfaceC20824m4 & InterfaceC20743j4> implements InterfaceC20689h4<C20959r4> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20048I4<COMPONENT> f148607a;

    public C20986s4(@NonNull InterfaceC20048I4<COMPONENT> interfaceC20048I4) {
        this.f148607a = interfaceC20048I4;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20689h4
    /* JADX INFO: renamed from: a */
    public InterfaceC20797l4 mo131774a(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3 c20421x3) {
        return new C20959r4(context, c20553c4, c20421x3, new C21094w4(c20421x3.f146707b), this.f148607a, new C20581d4(), C19987Fi.m130310a());
    }
}
