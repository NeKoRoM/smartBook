package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.ParserKt", m151441f = "Parser.kt", m151442l = {147, 148}, m151443m = "readShortCompatible")
final class ParserKt$readShortCompatible$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168713l;

    /* JADX INFO: renamed from: m */
    int f168714m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168715n;

    /* JADX INFO: renamed from: o */
    int f168716o;

    ParserKt$readShortCompatible$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168715n = obj;
        this.f168716o |= Integer.MIN_VALUE;
        return ParserKt.m147819d(null, this);
    }
}
