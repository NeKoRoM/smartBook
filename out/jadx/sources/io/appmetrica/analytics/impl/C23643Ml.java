package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ml */
/* JADX INFO: loaded from: classes4.dex */
public final class C23643Ml extends AbstractC23786Sl {
    @Override // io.appmetrica.analytics.impl.AbstractC23786Sl
    /* JADX INFO: renamed from: a */
    public final ProtobufStateStorage mo144352a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArrM145937a;
        byte[] bArrM145937a2;
        C23934Z1 c23934z1 = new C23934Z1();
        try {
            bArrM145937a = AbstractC24555wi.m145937a(context.getPackageName());
        } catch (Throwable unused) {
            bArrM145937a = new byte[16];
        }
        try {
            bArrM145937a2 = AbstractC24555wi.m145937a(new StringBuilder(context.getPackageName()).reverse().toString());
        } catch (Throwable unused2) {
            bArrM145937a2 = new byte[16];
        }
        return new C23999bf("app_permissions_state", iBinaryDataHelper, new C24571x8(c23934z1, new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bArrM145937a, bArrM145937a2)), new C23838V1(new C23382C2()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23786Sl
    /* JADX INFO: renamed from: c */
    public final IBinaryDataHelper mo144353c(Context context) {
        C24228k3 c24228k3;
        C23939Z6 c23939z6M144815a = C23939Z6.m144815a(context);
        synchronized (c23939z6M144815a) {
            try {
                if (c23939z6M144815a.f164267i == null) {
                    c23939z6M144815a.f164267i = new C24228k3(c23939z6M144815a.m144825g());
                }
                c24228k3 = c23939z6M144815a.f164267i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c24228k3;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23786Sl
    /* JADX INFO: renamed from: d */
    public final IBinaryDataHelper mo144354d(Context context) {
        IBinaryDataHelper iBinaryDataHelperM144825g;
        C23939Z6 c23939z6M144815a = C23939Z6.m144815a(context);
        synchronized (c23939z6M144815a) {
            iBinaryDataHelperM144825g = c23939z6M144815a.m144825g();
        }
        return iBinaryDataHelperM144825g;
    }
}
