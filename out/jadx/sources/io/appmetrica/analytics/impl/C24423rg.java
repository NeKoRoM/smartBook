package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rg */
/* JADX INFO: loaded from: classes8.dex */
public final class C24423rg extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final C23534I8 f165645b;

    public C24423rg(@NonNull C24123g5 c24123g5) {
        this(c24123g5, c24123g5.m145171i());
    }

    public C24423rg(C24123g5 c24123g5, C23534I8 c23534i8) {
        super(c24123g5);
        this.f165645b = c23534i8;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        EnumC23967aa enumC23967aa;
        if (!TextUtils.isEmpty(c23794t5.getName())) {
            C23534I8 c23534i8 = this.f165645b;
            String name = c23794t5.getName();
            if (c23534i8.f163375c == null) {
                c23534i8.m144246a();
            }
            int iHashCode = name.hashCode();
            if (c23534i8.f163375c.f163489b.contains(Integer.valueOf(iHashCode))) {
                enumC23967aa = EnumC23967aa.NON_FIRST_OCCURENCE;
            } else {
                C23582K8 c23582k8 = c23534i8.f163375c;
                EnumC23967aa enumC23967aa2 = c23582k8.f163488a ? EnumC23967aa.FIRST_OCCURRENCE : EnumC23967aa.UNKNOWN;
                if (c23582k8.f163491d < 1000) {
                    c23582k8.f163489b.add(Integer.valueOf(iHashCode));
                    c23582k8.f163491d++;
                } else {
                    c23582k8.f163488a = false;
                }
                C23654N8 c23654n8 = c23534i8.f163374b;
                C23582K8 c23582k9 = c23534i8.f163375c;
                IBinaryDataHelper iBinaryDataHelper = c23654n8.f163603c;
                C23630M8 c23630m8 = c23654n8.f163602b;
                c23654n8.f163601a.getClass();
                C24390q9 c24390q9M144345a = C23606L8.m144345a(c23582k9);
                c23630m8.getClass();
                iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c24390q9M144345a));
                enumC23967aa = enumC23967aa2;
            }
            c23794t5.f163868k = enumC23967aa;
        }
        return false;
    }
}
