package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C24067e3 implements BillingInfoStorage {

    /* JADX INFO: renamed from: a */
    public final ProtobufStateStorage f164635a;

    /* JADX INFO: renamed from: b */
    public C24409r2 f164636b;

    public C24067e3(@NonNull Context context) {
        this(C23762Rl.m144537a(C24409r2.class).m144573a(context));
    }

    public C24067e3(ProtobufStateStorage protobufStateStorage) {
        this.f164635a = protobufStateStorage;
        this.f164636b = (C24409r2) protobufStateStorage.read();
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    @NonNull
    public final List<BillingInfo> getBillingInfo() {
        return this.f164636b.f165629a;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    public final boolean isFirstInappCheckOccurred() {
        return this.f164636b.f165630b;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    public final void saveInfo(@NonNull List<BillingInfo> list, boolean z2) {
        for (BillingInfo billingInfo : list) {
        }
        C24409r2 c24409r2 = new C24409r2(list, z2);
        this.f164636b = c24409r2;
        this.f164635a.save(c24409r2);
    }
}
