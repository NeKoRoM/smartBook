package com.kursx.smartbook.p225ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class ExtensionsKt$debounceClickable$1 implements Function0<Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.LongRef f121272b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ long f121273c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function0 f121274d;

    /* JADX INFO: renamed from: b */
    public final void m111054b() {
        long jM111058a = Extensions_androidKt.m111058a();
        Ref.LongRef longRef = this.f121272b;
        if (jM111058a - longRef.f175968b < this.f121273c) {
            return;
        }
        longRef.f175968b = jM111058a;
        this.f121274d.invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m111054b();
        return Unit.f175455a;
    }
}
