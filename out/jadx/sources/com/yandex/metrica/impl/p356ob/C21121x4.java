package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x4 */
/* JADX INFO: loaded from: classes7.dex */
public class C21121x4 extends C20635f4 {

    /* JADX INFO: renamed from: A */
    private final C20146M2 f149189A;

    /* JADX INFO: renamed from: z */
    private final String f149190z;

    @VisibleForTesting
    C21121x4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20371V3 c20371v3, @NonNull C20270R2 c20270r2, @NonNull C20662g4 c20662g4, @NonNull C20146M2 c20146m2) {
        super(context, c20553c4, c20371v3, c20270r2, c20662g4);
        this.f149190z = c20553c4.m131878a();
        this.f149189A = c20146m2;
    }

    public C21121x4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20146M2 c20146m2, @NonNull C20262Qi c20262Qi, @NonNull AbstractC20411Wi abstractC20411Wi) {
        this(context, c20553c4, new C20371V3(), new C20270R2(), new C20662g4(context, c20553c4, aVar, abstractC20411Wi, c20262Qi, new C21067v4(c20146m2), C20219P0.m130902i().m130922s().m133553e(), C20345U2.m131422b(context, c20553c4.m131879b()), C20219P0.m130902i().m130913j()), c20146m2);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20635f4, com.yandex.metrica.impl.p356ob.InterfaceC20824m4
    /* JADX INFO: renamed from: a */
    public synchronized void mo131344a(@NonNull C20421X3.a aVar) {
        super.mo131344a(aVar);
        this.f149189A.m130769a(this.f149190z, aVar.f146720l);
    }
}
