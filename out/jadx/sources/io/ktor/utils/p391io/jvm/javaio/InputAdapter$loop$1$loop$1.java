package io.ktor.utils.p391io.jvm.javaio;

import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.jvm.javaio.InputAdapter$loop$1", m151441f = "Blocking.kt", m151442l = {319, C24020c9.f164484K}, m151443m = "loop")
final class InputAdapter$loop$1$loop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170268l;

    /* JADX INFO: renamed from: m */
    Object f170269m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170270n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ InputAdapter$loop$1 f170271o;

    /* JADX INFO: renamed from: p */
    int f170272p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InputAdapter$loop$1$loop$1(InputAdapter$loop$1 inputAdapter$loop$1, Continuation continuation) {
        super(continuation);
        this.f170271o = inputAdapter$loop$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170270n = obj;
        this.f170272p |= Integer.MIN_VALUE;
        return this.f170271o.mo149141j(this);
    }
}
