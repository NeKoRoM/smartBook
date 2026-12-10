package io.ktor.client.content;

import io.ktor.http.content.OutgoingContent;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.content.ObservableContent$content$1", m151441f = "ObservableContent.kt", m151442l = {36}, m151443m = "invokeSuspend")
final class ObservableContent$content$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f166432l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f166433m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OutgoingContent f166434n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ObservableContent$content$1(OutgoingContent outgoingContent, Continuation continuation) {
        super(2, continuation);
        this.f166434n = outgoingContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ObservableContent$content$1 observableContent$content$1 = new ObservableContent$content$1(this.f166434n, continuation);
        observableContent$content$1.f166433m = obj;
        return observableContent$content$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterScope writerScope, Continuation continuation) {
        return ((ObservableContent$content$1) create(writerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f166432l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WriterScope writerScope = (WriterScope) this.f166433m;
            OutgoingContent.WriteChannelContent writeChannelContent = (OutgoingContent.WriteChannelContent) this.f166434n;
            ByteWriteChannel byteWriteChannelMo148651y = writerScope.mo148651y();
            this.f166432l = 1;
            if (writeChannelContent.mo146788d(byteWriteChannelMo148651y, this) == objF) {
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
