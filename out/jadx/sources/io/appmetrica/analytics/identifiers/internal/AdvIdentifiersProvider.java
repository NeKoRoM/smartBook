package io.appmetrica.analytics.identifiers.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.identifiers.impl.C23308a;
import io.appmetrica.analytics.identifiers.impl.C23310c;
import io.appmetrica.analytics.identifiers.impl.C23311d;
import io.appmetrica.analytics.identifiers.impl.InterfaceC23309b;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AdvIdentifiersProvider {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f162931a = 0;
    private static final C23311d retriever = new C23311d();

    public static Bundle requestIdentifiers(@NonNull Context context, @NonNull Bundle bundle) {
        C23310c c23310cMo143920a;
        InterfaceC23309b interfaceC23309b = (InterfaceC23309b) retriever.f162914a.get(bundle.getString("io.appmetrica.analytics.identifiers.extra.PROVIDER"));
        if (interfaceC23309b == null || (c23310cMo143920a = interfaceC23309b.mo143920a(context)) == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        C23308a c23308a = c23310cMo143920a.f162912b;
        if (c23308a != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("io.appmetrica.analytics.identifiers.extra.PROVIDER", c23308a.f162908a);
            bundle3.putString("io.appmetrica.analytics.identifiers.extra.ID", c23308a.f162909b);
            Boolean bool = c23308a.f162910c;
            if (bool != null) {
                bundle3.putBoolean("io.appmetrica.analytics.identifiers.extra.LIMITED", bool.booleanValue());
            }
            bundle2.putBundle("io.appmetrica.analytics.identifiers.extra.TRACKING_INFO", bundle3);
        }
        bundle2.putString("io.appmetrica.analytics.identifiers.extra.STATUS", c23310cMo143920a.f162911a.getValue());
        bundle2.putString("io.appmetrica.analytics.identifiers.extra.ERROR_MESSAGE", c23310cMo143920a.f162913c);
        return bundle2;
    }
}
