package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.DelimitedKt", m151441f = "Delimited.kt", m151442l = {75, 105}, m151443m = "readUntilDelimiterSuspend")
final class DelimitedKt$readUntilDelimiterSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170035l;

    /* JADX INFO: renamed from: m */
    Object f170036m;

    /* JADX INFO: renamed from: n */
    Object f170037n;

    /* JADX INFO: renamed from: o */
    int f170038o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f170039p;

    /* JADX INFO: renamed from: q */
    int f170040q;

    DelimitedKt$readUntilDelimiterSuspend$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170039p = obj;
        this.f170040q |= Integer.MIN_VALUE;
        return DelimitedKt.m148667f(null, null, null, 0, this);
    }
}
