package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Fc */
/* JADX INFO: loaded from: classes10.dex */
public final class C23466Fc implements ModuleEventServiceHandlerReporter {

    /* JADX INFO: renamed from: a */
    public final C24181i9 f163228a;

    /* JADX INFO: renamed from: b */
    public final C23794T5 f163229b;

    public C23466Fc(@NotNull C24181i9 c24181i9, @NotNull C23794T5 c23794t5) {
        this.f163228a = c24181i9;
        this.f163229b = c23794t5;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final void report(@NotNull CounterReportApi counterReportApi) {
        C23794T5 c23794t5M144595d = C23794T5.m144595d(this.f163229b);
        c23794t5M144595d.f163861d = counterReportApi.getType();
        c23794t5M144595d.f163862e = counterReportApi.getCustomType();
        c23794t5M144595d.setName(counterReportApi.getName());
        c23794t5M144595d.setValue(counterReportApi.getValue());
        c23794t5M144595d.setValueBytes(counterReportApi.getValueBytes());
        c23794t5M144595d.f163864g = counterReportApi.getBytesTruncated();
        C24181i9 c24181i9 = this.f163228a;
        c24181i9.m145325a(c23794t5M144595d, C23832Uj.m144639a(c24181i9.f165040c.m144643b(c23794t5M144595d), c23794t5M144595d.f163866i));
    }
}
