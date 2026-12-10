package io.ktor.util;

import com.json.InterfaceC13347c3;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.WriterScope;
import io.ktor.utils.p391io.pool.ObjectPool;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.DeflaterKt$deflated$1", m151441f = "Deflater.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS}, m151443m = "invokeSuspend")
final class DeflaterKt$deflated$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169157l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f169158m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ByteReadChannel f169159n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f169160o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ObjectPool f169161p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeflaterKt$deflated$1(ByteReadChannel byteReadChannel, boolean z2, ObjectPool objectPool, Continuation continuation) {
        super(2, continuation);
        this.f169159n = byteReadChannel;
        this.f169160o = z2;
        this.f169161p = objectPool;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeflaterKt$deflated$1 deflaterKt$deflated$1 = new DeflaterKt$deflated$1(this.f169159n, this.f169160o, this.f169161p, continuation);
        deflaterKt$deflated$1.f169158m = obj;
        return deflaterKt$deflated$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((DeflaterKt$deflated$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169157l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope = (WriterScope) this.f169158m;
            ByteReadChannel byteReadChannel = this.f169159n;
            ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
            boolean z2 = this.f169160o;
            ObjectPool objectPool = this.f169161p;
            this.f169157l = 1;
            if (DeflaterKt.m148097e(byteReadChannel, byteWriteChannelMo148651y, z2, objectPool, this) == objF) {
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
