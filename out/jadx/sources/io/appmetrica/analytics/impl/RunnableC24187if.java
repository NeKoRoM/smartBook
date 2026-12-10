package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.if */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC24187if implements Runnable {

    /* JADX INFO: renamed from: a */
    public final File f165059a;

    /* JADX INFO: renamed from: b */
    public final Function f165060b;

    /* JADX INFO: renamed from: c */
    public final Consumer f165061c;

    /* JADX INFO: renamed from: d */
    public final Consumer f165062d;

    public RunnableC24187if(File file, Function function, Consumer consumer, Consumer consumer2) {
        this.f165059a = file;
        this.f165060b = function;
        this.f165061c = consumer;
        this.f165062d = consumer2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f165059a.exists()) {
            try {
                Object objApply = this.f165060b.apply(this.f165059a);
                if (objApply != null) {
                    this.f165062d.consume(objApply);
                }
            } catch (Throwable unused) {
            }
            this.f165061c.consume(this.f165059a);
        }
    }
}
