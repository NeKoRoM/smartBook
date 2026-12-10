package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.lg */
/* JADX INFO: loaded from: classes10.dex */
public final class C24267lg implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24537w0 f165277a;

    public C24267lg(C24537w0 c24537w0) {
        this.f165277a = c24537w0;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Function
    public final Object apply(Object obj) {
        String str = (String) obj;
        C24537w0 c24537w0 = this.f165277a;
        String str2 = c24537w0.f165887c;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(c24537w0.f165890f.f165926a);
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        Bundle bundle = new Bundle();
        bundle.putString("payload_crash_id", str2);
        C23988b4 c23988b4 = new C23988b4("", "", 5898, 0, orCreatePublicLogger);
        if (str != null) {
            c23988b4.m144901f(str);
        }
        c23988b4.f163870m = bundle;
        c23988b4.f163860c = this.f165277a.f165890f.f165931f;
        return c23988b4;
    }
}
