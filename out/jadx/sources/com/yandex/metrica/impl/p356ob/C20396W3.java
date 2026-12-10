package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.W3 */
/* JADX INFO: loaded from: classes3.dex */
public class C20396W3 extends C20635f4 {
    public C20396W3(@NonNull Context context, @NonNull C20262Qi c20262Qi, @NonNull C20553c4 c20553c4, @NonNull C20421X3.a aVar, @NonNull C20756jh.e eVar, @NonNull AbstractC20411Wi abstractC20411Wi) {
        this(context, c20553c4, new C20371V3(), new C20270R2(), new C20662g4(context, c20553c4, aVar, abstractC20411Wi, c20262Qi, eVar, C20219P0.m130902i().m130922s().m133553e(), C20345U2.m131422b(context, c20553c4.m131879b()), C20219P0.m130902i().m130913j()));
    }

    @VisibleForTesting
    C20396W3(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20371V3 c20371v3, @NonNull C20270R2 c20270r2, @NonNull C20662g4 c20662g4) {
        super(context, c20553c4, c20371v3, c20270r2, c20662g4);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20635f4
    @NonNull
    /* JADX INFO: renamed from: s */
    public CounterConfiguration.EnumC19767b mo131556s() {
        return CounterConfiguration.EnumC19767b.APPMETRICA;
    }
}
