package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Om */
/* JADX INFO: loaded from: classes8.dex */
public final class C23692Om {

    /* JADX INFO: renamed from: a */
    public final C24129gb f163687a;

    public C23692Om() {
        this(new C24129gb());
    }

    public C23692Om(C24129gb c24129gb) {
        this.f163687a = c24129gb;
    }

    /* JADX INFO: renamed from: a */
    public final C23710Pg m144454a(C23644Mm c23644Mm, C23925Yg c23925Yg) {
        String str;
        C23402Cm c23402Cm = c23644Mm.f163586a;
        String str2 = c23402Cm == null ? "" : (String) WrapUtils.getOrDefault(c23402Cm.f163071a, "");
        byte[] bArrFromModel = this.f163687a.fromModel(c23644Mm);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(c23925Yg.f164187b.getApiKey());
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(bArrFromModel, str2, 5891, orCreatePublicLogger);
        c23988b4.f163860c = c23925Yg.m144790d();
        HashMap map = c23988b4.f164388q;
        C23755Re c23755Re = new C23755Re(c23925Yg.f164186a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(c23925Yg.f164187b);
        synchronized (c23925Yg) {
            str = c23925Yg.f164216f;
        }
        return new C23710Pg(c23988b4, true, 1, map, new C23925Yg(c23755Re, counterConfiguration, str));
    }
}
