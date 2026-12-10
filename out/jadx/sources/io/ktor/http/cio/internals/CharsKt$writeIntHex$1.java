package io.ktor.http.cio.internals;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.internals.CharsKt", m151441f = "Chars.kt", m151442l = {108, 116}, m151443m = "writeIntHex")
final class CharsKt$writeIntHex$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168279l;

    /* JADX INFO: renamed from: m */
    Object f168280m;

    /* JADX INFO: renamed from: n */
    int f168281n;

    /* JADX INFO: renamed from: o */
    int f168282o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f168283p;

    /* JADX INFO: renamed from: q */
    int f168284q;

    CharsKt$writeIntHex$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168283p = obj;
        this.f168284q |= Integer.MIN_VALUE;
        return CharsKt.m147464l(null, 0, this);
    }
}
