package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nb */
/* JADX INFO: loaded from: classes.dex */
public final class C20180Nb {

    /* JADX INFO: renamed from: a */
    private final C20155Mb.b f145729a = new C20155Mb.b(false, 1);

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C20155Mb m130818a(@NotNull C21054ui c21054ui) {
        C20155Mb.b bVar = this.f145729a;
        Random.Companion companion = Random.INSTANCE;
        C20219P0 c20219p0M130902i = C20219P0.m130902i();
        Intrinsics.m151743i(c20219p0M130902i, "GlobalServiceLocator.getInstance()");
        C21194zn c21194znM130922s = c20219p0M130902i.m130922s();
        Intrinsics.m151743i(c21194znM130922s, "GlobalServiceLocator.get…).serviceExecutorProvider");
        InterfaceExecutorC21005sn interfaceExecutorC21005snM133556h = c21194znM130922s.m133556h();
        Intrinsics.m151743i(interfaceExecutorC21005snM133556h, "GlobalServiceLocator.get…ortDataCollectingExecutor");
        C20205Ob c20205Ob = new C20205Ob(c21054ui);
        InterfaceC20393W0 interfaceC20393W0M130885a = C20211Oh.m130885a();
        Intrinsics.m151743i(interfaceC20393W0M130885a, "YandexMetricaSelfReportFacade.getReporter()");
        return new C20155Mb(c21054ui, bVar, companion, interfaceExecutorC21005snM133556h, new C20279Rb(c20205Ob, new C20255Qb(c21054ui, interfaceC20393W0M130885a)));
    }
}
