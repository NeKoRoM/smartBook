package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.ParserKt", m151441f = "Parser.kt", m151442l = {19, 20, 22, 25}, m151443m = "readTLSRecord")
final class ParserKt$readTLSRecord$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168717l;

    /* JADX INFO: renamed from: m */
    Object f168718m;

    /* JADX INFO: renamed from: n */
    Object f168719n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f168720o;

    /* JADX INFO: renamed from: p */
    int f168721p;

    ParserKt$readTLSRecord$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168720o = obj;
        this.f168721p |= Integer.MIN_VALUE;
        return ParserKt.m147822g(null, this);
    }
}
