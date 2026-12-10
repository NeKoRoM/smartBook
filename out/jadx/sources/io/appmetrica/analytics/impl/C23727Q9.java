package io.appmetrica.analytics.impl;

import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Q9 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23727Q9 {

    /* JADX INFO: renamed from: a */
    public final C23833Uk f163755a = new C23833Uk();

    /* JADX INFO: renamed from: b */
    public C23774S9 f163756b = new C23774S9();

    /* JADX INFO: renamed from: a */
    public final synchronized void m144492a(C23774S9 c23774s9) {
        this.f163756b = c23774s9;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144493a(List list, HashMap map) {
        Boolean bool;
        String str;
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m151739e((String) it.next(), "appmetrica_lib_ssl_enabled") && (bool = this.f163756b.f163828a) != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    C23774S9 c23774s9 = this.f163756b;
                    IdentifierStatus identifierStatus = c23774s9.f163829b;
                    String str2 = c23774s9.f163830c;
                    if (zBooleanValue) {
                        str = C13781a.f101796g;
                    } else {
                        if (zBooleanValue) {
                            throw new NoWhenBranchMatchedException();
                        }
                        str = "false";
                    }
                    map.put("appmetrica_lib_ssl_enabled", this.f163755a.m144645a(new IdentifiersResult(str, identifierStatus, str2)));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
