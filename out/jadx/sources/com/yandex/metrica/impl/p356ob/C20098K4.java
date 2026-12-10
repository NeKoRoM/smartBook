package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K4 */
/* JADX INFO: loaded from: classes4.dex */
class C20098K4 implements InterfaceC19973F4, InterfaceC20048I4<C20878o4> {
    C20098K4() {
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19973F4
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC19948E4 mo130237a(@NonNull Context context, @NonNull C20073J4 c20073j4, @NonNull C19898C4 c19898c4, @NonNull C20421X3 c20421x3) {
        return new C20123L4(context, c20073j4.m130592b(new C20932q4(c19898c4.m130126b(), c19898c4.m130125a()), c20421x3, new C20986s4(this)));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20048I4
    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceC20824m4 mo130094a(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20311Si c20311Si) {
        return new C20878o4(context, c20311Si.m131309c(), c20553c4, aVar, C20219P0.m130902i().m130918o(), C20219P0.m130902i().m130925v(), new C20436Xi(c20311Si));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20048I4
    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceC20770k4 mo130095b(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20311Si c20311Si) {
        return new C20322T4(context, c20553c4, aVar, c20311Si.m131309c(), new C20436Xi(c20311Si), CounterConfiguration.EnumC19767b.MAIN);
    }
}
