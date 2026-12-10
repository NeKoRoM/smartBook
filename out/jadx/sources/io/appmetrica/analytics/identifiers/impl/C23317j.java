package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.j */
/* JADX INFO: loaded from: classes13.dex */
public final class C23317j implements InterfaceC23309b {

    /* JADX INFO: renamed from: a */
    public final C23313f f162923a;

    public C23317j() {
        this(new C23313f(AbstractC23318k.f162924a, C23316i.f162922a, "huawei"));
    }

    @VisibleForTesting
    public C23317j(@NotNull C23313f c23313f) {
        this.f162923a = c23313f;
    }

    @Override // io.appmetrica.analytics.identifiers.impl.InterfaceC23309b
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23310c mo143920a(@NotNull Context context) {
        C23310c c23310c;
        C23313f c23313f;
        try {
            try {
                try {
                    try {
                        C23320m c23320m = (C23320m) ((InterfaceC23322o) this.f162923a.m143922a(context));
                        c23310c = new C23310c(IdentifierStatus.OK, new C23308a("huawei", c23320m.m143925a(), Boolean.valueOf(c23320m.m143926b())), null, 4);
                        c23313f = this.f162923a;
                    } catch (C23314g e3) {
                        String message = e3.getMessage();
                        if (message == null) {
                            message = "unknown exception during binding huawei services";
                        }
                        c23310c = new C23310c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, message);
                        c23313f = this.f162923a;
                    }
                } catch (Throwable th) {
                    c23310c = new C23310c(IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, null, "exception while fetching hoaid: " + th.getMessage());
                    c23313f = this.f162923a;
                }
                c23313f.m143923b(context);
            } catch (Throwable th2) {
                try {
                    this.f162923a.m143923b(context);
                } catch (Throwable unused) {
                }
                throw th2;
            }
        } catch (Throwable unused2) {
        }
        return c23310c;
    }
}
