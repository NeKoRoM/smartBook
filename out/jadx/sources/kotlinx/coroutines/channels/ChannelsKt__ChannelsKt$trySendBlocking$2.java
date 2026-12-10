package kotlinx.coroutines.channels;

import com.google.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Lkotlinx/coroutines/channels/ChannelResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", m151441f = "Channels.kt", m151442l = {DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ChannelsKt__ChannelsKt$trySendBlocking$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChannelResult<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: l */
    int f180940l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f180941m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SendChannel f180942n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Object f180943o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__ChannelsKt$trySendBlocking$2(SendChannel sendChannel, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f180942n = sendChannel;
        this.f180943o = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ChannelsKt__ChannelsKt$trySendBlocking$2 channelsKt__ChannelsKt$trySendBlocking$2 = new ChannelsKt__ChannelsKt$trySendBlocking$2(this.f180942n, this.f180943o, continuation);
        channelsKt__ChannelsKt$trySendBlocking$2.f180941m = obj;
        return channelsKt__ChannelsKt$trySendBlocking$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChannelsKt__ChannelsKt$trySendBlocking$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM150685b;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f180940l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SendChannel sendChannel = this.f180942n;
                Object obj2 = this.f180943o;
                Result.Companion companion = Result.INSTANCE;
                this.f180940l = 1;
                if (sendChannel.mo147631H(obj2, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return ChannelResult.m158893b(Result.m150691i(objM150685b) ? ChannelResult.INSTANCE.m158907c(Unit.f175455a) : ChannelResult.INSTANCE.m158905a(Result.m150688e(objM150685b)));
    }
}
