package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialJVM", m151441f = "ByteChannelSequentialJVM.kt", m151442l = {40, 41}, m151443m = "writeAvailableSuspend")
final class ByteChannelSequentialJVM$writeAvailableSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169940l;

    /* JADX INFO: renamed from: m */
    Object f169941m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169942n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialJVM f169943o;

    /* JADX INFO: renamed from: p */
    int f169944p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialJVM$writeAvailableSuspend$1(ByteChannelSequentialJVM byteChannelSequentialJVM, Continuation continuation) {
        super(continuation);
        this.f169943o = byteChannelSequentialJVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169942n = obj;
        this.f169944p |= Integer.MIN_VALUE;
        return this.f169943o.m148602U1(null, this);
    }
}
