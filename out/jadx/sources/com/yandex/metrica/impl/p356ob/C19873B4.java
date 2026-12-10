package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.B4 */
/* JADX INFO: loaded from: classes8.dex */
class C19873B4 extends C20198O4 {
    C19873B4() {
    }

    @Override // com.yandex.metrica.impl.p356ob.C20198O4, com.yandex.metrica.impl.p356ob.InterfaceC20048I4
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20824m4 mo130094a(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20311Si c20311Si) {
        return new C20396W3(context, c20311Si.m131309c(), c20553c4, aVar, new C21148y4(C20219P0.m130902i().m130925v()), new C20512aj());
    }

    @Override // com.yandex.metrica.impl.p356ob.C20198O4, com.yandex.metrica.impl.p356ob.InterfaceC20048I4
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC20770k4 mo130095b(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20311Si c20311Si) {
        return new C20322T4(context, c20553c4, aVar, c20311Si.m131309c(), new C20512aj(), CounterConfiguration.EnumC19767b.APPMETRICA);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20198O4
    @NonNull
    /* JADX INFO: renamed from: c */
    public C20635f4 mo130094a(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20311Si c20311Si) {
        return new C20396W3(context, c20311Si.m131309c(), c20553c4, aVar, new C21148y4(C20219P0.m130902i().m130925v()), new C20512aj());
    }

    @Override // com.yandex.metrica.impl.p356ob.C20198O4
    @NonNull
    /* JADX INFO: renamed from: d */
    public C20322T4 mo130095b(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20311Si c20311Si) {
        return new C20322T4(context, c20553c4, aVar, c20311Si.m131309c(), new C20512aj(), CounterConfiguration.EnumC19767b.APPMETRICA);
    }
}
