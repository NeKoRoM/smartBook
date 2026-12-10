package io.ktor.util;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.ReaderScope;
import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.DeflaterKt$deflated$2", m151441f = "Deflater.kt", m151442l = {123}, m151443m = "invokeSuspend")
final class DeflaterKt$deflated$2 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169162l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f169163m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteWriteChannel f169164n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f169165o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ObjectPool f169166p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeflaterKt$deflated$2(ByteWriteChannel byteWriteChannel, boolean z2, ObjectPool objectPool, Continuation continuation) {
        super(2, continuation);
        this.f169164n = byteWriteChannel;
        this.f169165o = z2;
        this.f169166p = objectPool;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeflaterKt$deflated$2 deflaterKt$deflated$2 = new DeflaterKt$deflated$2(this.f169164n, this.f169165o, this.f169166p, continuation);
        deflaterKt$deflated$2.f169163m = obj;
        return deflaterKt$deflated$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ReaderScope readerScope, Continuation continuation) {
        return ((DeflaterKt$deflated$2) create(readerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169162l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ByteReadChannel byteReadChannelMo148651y = ((ReaderScope) this.f169163m).mo148651y();
            ByteWriteChannel byteWriteChannel = this.f169164n;
            boolean z2 = this.f169165o;
            ObjectPool objectPool = this.f169166p;
            this.f169162l = 1;
            if (DeflaterKt.m148097e(byteReadChannelMo148651y, byteWriteChannel, z2, objectPool, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
