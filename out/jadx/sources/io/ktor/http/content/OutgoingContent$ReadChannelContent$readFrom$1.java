package io.ktor.http.content;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelJVMKt;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.WriterScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.LongRange;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.content.OutgoingContent$ReadChannelContent$readFrom$1", m151441f = "OutgoingContent.kt", m151442l = {93, 95}, m151443m = "invokeSuspend")
final class OutgoingContent$ReadChannelContent$readFrom$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f168316l;

    /* JADX INFO: renamed from: m */
    int f168317m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f168318n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ OutgoingContent.ReadChannelContent f168319o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ LongRange f168320p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OutgoingContent$ReadChannelContent$readFrom$1(OutgoingContent.ReadChannelContent readChannelContent, LongRange longRange, Continuation continuation) {
        super(2, continuation);
        this.f168319o = readChannelContent;
        this.f168320p = longRange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OutgoingContent$ReadChannelContent$readFrom$1 outgoingContent$ReadChannelContent$readFrom$1 = new OutgoingContent$ReadChannelContent$readFrom$1(this.f168319o, this.f168320p, continuation);
        outgoingContent$ReadChannelContent$readFrom$1.f168318n = obj;
        return outgoingContent$ReadChannelContent$readFrom$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((OutgoingContent$ReadChannelContent$readFrom$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ByteReadChannel byteReadChannelMo146131d;
        WriterScope writerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f168317m;
        if (i3 != 0) {
            if (i3 == 1) {
                byteReadChannelMo146131d = (ByteReadChannel) this.f168316l;
                writerScope = (WriterScope) this.f168318n;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        WriterScope writerScope2 = (WriterScope) this.f168318n;
        byteReadChannelMo146131d = this.f168319o.mo146131d();
        long jLongValue = this.f168320p.getStart().longValue();
        this.f168318n = writerScope2;
        this.f168316l = byteReadChannelMo146131d;
        this.f168317m = 1;
        if (byteReadChannelMo146131d.mo148467r(jLongValue, this) == objF) {
            return objF;
        }
        writerScope = writerScope2;
        long jLongValue2 = (this.f168320p.getEndInclusive().longValue() - this.f168320p.getStart().longValue()) + 1;
        ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
        this.f168318n = null;
        this.f168316l = null;
        this.f168317m = 2;
        if (ByteReadChannelJVMKt.m148610c(byteReadChannelMo146131d, byteWriteChannelMo148651y, jLongValue2, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
