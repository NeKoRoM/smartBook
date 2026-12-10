package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ol */
/* JADX INFO: loaded from: classes4.dex */
public final class C23691Ol extends AbstractC23786Sl {
    @Override // io.appmetrica.analytics.impl.AbstractC23786Sl
    /* JADX INFO: renamed from: a */
    public final ProtobufStateStorage mo144352a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArrM145937a;
        byte[] bArrM145937a2;
        C24513v2 c24513v2 = new C24513v2();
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
        return new C23999bf("auto_inapp_collecting_info_data", iBinaryDataHelper, new C24571x8(c24513v2, new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bArrM145937a, bArrM145937a2)), new C24435s2(new C23987b3()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23786Sl
    /* JADX INFO: renamed from: c */
    public final IBinaryDataHelper mo144353c(Context context) {
        C24228k3 c24228k3;
        C23939Z6 c23939z6M144815a = C23939Z6.m144815a(context);
        synchronized (c23939z6M144815a) {
            try {
                if (c23939z6M144815a.f164269k == null) {
                    c23939z6M144815a.f164269k = new C24228k3(c23939z6M144815a.m144823e());
                }
                c24228k3 = c23939z6M144815a.f164269k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c24228k3;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23786Sl
    /* JADX INFO: renamed from: d */
    public final IBinaryDataHelper mo144354d(Context context) {
        IBinaryDataHelper iBinaryDataHelperM144823e;
        C23939Z6 c23939z6M144815a = C23939Z6.m144815a(context);
        synchronized (c23939z6M144815a) {
            iBinaryDataHelperM144823e = c23939z6M144815a.m144823e();
        }
        return iBinaryDataHelperM144823e;
    }
}
