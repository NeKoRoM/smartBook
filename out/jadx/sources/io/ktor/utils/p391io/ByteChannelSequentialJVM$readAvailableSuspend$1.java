package io.ktor.utils.p391io;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialJVM", m151441f = "ByteChannelSequentialJVM.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "readAvailableSuspend")
final class ByteChannelSequentialJVM$readAvailableSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169923l;

    /* JADX INFO: renamed from: m */
    Object f169924m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169925n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialJVM f169926o;

    /* JADX INFO: renamed from: p */
    int f169927p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialJVM$readAvailableSuspend$1(ByteChannelSequentialJVM byteChannelSequentialJVM, Continuation continuation) {
        super(continuation);
        this.f169926o = byteChannelSequentialJVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169925n = obj;
        this.f169927p |= Integer.MIN_VALUE;
        return this.f169926o.m148598P1(null, this);
    }
}
