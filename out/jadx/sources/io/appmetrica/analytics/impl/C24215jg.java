package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jg */
/* JADX INFO: loaded from: classes7.dex */
public final class C24215jg implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24319ng f165105a;

    public C24215jg(C24319ng c24319ng) {
        this.f165105a = c24319ng;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        C24075eb c24075eb = (C24075eb) obj;
        C24319ng c24319ng = this.f165105a;
        String str = c24075eb.f164696h;
        String str2 = c24075eb.f164693e;
        Integer num = c24075eb.f164694f;
        String str3 = c24075eb.f164695g;
        C24068e4 c24068e4 = new C24068e4(str, str2, num, str3, c24075eb.f164697i);
        String str4 = c24075eb.f164690b;
        byte[] bArr = c24075eb.f164689a;
        int i3 = c24075eb.f164691c;
        HashMap map = c24075eb.f164692d;
        String str5 = c24075eb.f164698j;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(str);
        Set set = AbstractC24442s9.f165690a;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        C23988b4 c23988b4 = new C23988b4(bArr, str4, 5889, orCreatePublicLogger);
        c23988b4.f164388q = map;
        c23988b4.f163864g = i3;
        c23988b4.f163860c = str5;
        C23409D4 c23409d4 = new C23409D4(new C23978al(), new C23384C4(), null);
        c24319ng.f165424c.m145655a(c24068e4, c23409d4).mo144237a(c23988b4, c23409d4);
        c24319ng.f165424c.m145656a(num.intValue(), str2, str3);
    }
}
