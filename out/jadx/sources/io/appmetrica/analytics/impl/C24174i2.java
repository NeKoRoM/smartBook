package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashSet;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.i2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24174i2 extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final C24482tn f165009b;

    /* JADX INFO: renamed from: c */
    public final C24244kj f165010c;

    public C24174i2(@NonNull C24123g5 c24123g5) {
        this(c24123g5, c24123g5.m145183u(), C24244kj.m145405c());
    }

    public C24174i2(C24123g5 c24123g5, C24482tn c24482tn, C24244kj c24244kj) {
        super(c24123g5);
        this.f165009b = c24482tn;
        this.f165010c = c24244kj;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        C24123g5 c24123g5 = this.f165063a;
        if (!this.f165009b.m145859c() && !this.f165009b.m145860d()) {
            if (((C23446Eg) c24123g5.f164848l.m145868a()).f163179f) {
                this.f165010c.m145409b();
            }
            C23534I8 c23534i8 = this.f165063a.f164849m;
            if (c23534i8.f163375c == null) {
                c23534i8.m144246a();
            }
            C23582K8 c23582k8 = c23534i8.f163375c;
            c23582k8.getClass();
            c23582k8.f163489b = new HashSet();
            c23582k8.f163491d = 0;
            C23582K8 c23582k9 = c23534i8.f163375c;
            c23582k9.f163488a = true;
            C23654N8 c23654n8 = c23534i8.f163374b;
            IBinaryDataHelper iBinaryDataHelper = c23654n8.f163603c;
            C23630M8 c23630m8 = c23654n8.f163602b;
            c23654n8.f163601a.getClass();
            C24390q9 c24390q9M144345a = C23606L8.m144345a(c23582k9);
            c23630m8.getClass();
            iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c24390q9M144345a));
        }
        return false;
    }
}
