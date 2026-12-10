package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C23534I8 {

    /* JADX INFO: renamed from: a */
    public final int f163373a;

    /* JADX INFO: renamed from: b */
    public final C23654N8 f163374b;

    /* JADX INFO: renamed from: c */
    public C23582K8 f163375c;

    public C23534I8(C23654N8 c23654n8, int i3) {
        this.f163373a = i3;
        this.f163374b = c23654n8;
    }

    /* JADX INFO: renamed from: a */
    public final void m144246a() {
        C23582K8 c23582k8;
        C23654N8 c23654n8 = this.f163374b;
        c23654n8.getClass();
        try {
            byte[] bArr = c23654n8.f163603c.get("event_hashes");
            if (bArr == null || bArr.length == 0) {
                C23606L8 c23606l8 = c23654n8.f163601a;
                c23654n8.f163602b.getClass();
                C24390q9 c24390q9 = new C24390q9();
                c23606l8.getClass();
                c23582k8 = new C23582K8(c24390q9.f165573a, c24390q9.f165574b, c24390q9.f165575c, CollectionUtils.hashSetFromIntArray(c24390q9.f165576d));
            } else {
                C23606L8 c23606l9 = c23654n8.f163601a;
                C24390q9 state = c23654n8.f163602b.toState(bArr);
                c23606l9.getClass();
                c23582k8 = new C23582K8(state.f165573a, state.f165574b, state.f165575c, CollectionUtils.hashSetFromIntArray(state.f165576d));
            }
        } catch (Throwable unused) {
            C23606L8 c23606l10 = c23654n8.f163601a;
            c23654n8.f163602b.getClass();
            C24390q9 c24390q10 = new C24390q9();
            c23606l10.getClass();
            c23582k8 = new C23582K8(c24390q10.f165573a, c24390q10.f165574b, c24390q10.f165575c, CollectionUtils.hashSetFromIntArray(c24390q10.f165576d));
        }
        this.f163375c = c23582k8;
        int i3 = c23582k8.f163490c;
        int i4 = this.f163373a;
        if (i3 != i4) {
            c23582k8.f163490c = i4;
            c23582k8.f163491d = 0;
            C23654N8 c23654n9 = this.f163374b;
            IBinaryDataHelper iBinaryDataHelper = c23654n9.f163603c;
            C23630M8 c23630m8 = c23654n9.f163602b;
            c23654n9.f163601a.getClass();
            C24390q9 c24390q9M144345a = C23606L8.m144345a(c23582k8);
            c23630m8.getClass();
            iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c24390q9M144345a));
        }
    }
}
