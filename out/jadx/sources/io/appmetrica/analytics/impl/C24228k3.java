package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24228k3 implements IBinaryDataHelper {

    /* JADX INFO: renamed from: a */
    public final IBinaryDataHelper f165152a;

    public C24228k3(IBinaryDataHelper iBinaryDataHelper) {
        this.f165152a = iBinaryDataHelper;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final byte[] get(String str) {
        return this.f165152a.get(str);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void insert(String str, byte[] bArr) {
        this.f165152a.insert(str, bArr);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void remove(String str) {
        this.f165152a.remove(str);
    }
}
