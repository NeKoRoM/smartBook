package io.ktor.util.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.ktor.util.BufferViewJvmKt;
import io.ktor.utils.p391io.WriterScope;
import io.ktor.utils.p391io.WriterSuspendSession;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import java.io.IOException;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterSuspendSession;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.util.cio.FileChannelsKt$readChannel$1$3$1", m151441f = "FileChannels.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
final class FileChannelsKt$readChannel$1$3$1 extends SuspendLambda implements Function2<WriterSuspendSession, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f169260l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f169261m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WriterScope f169262n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FileChannel f169263o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileChannelsKt$readChannel$1$3$1(WriterScope writerScope, FileChannel fileChannel, Continuation continuation) {
        super(2, continuation);
        this.f169262n = writerScope;
        this.f169263o = fileChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FileChannelsKt$readChannel$1$3$1 fileChannelsKt$readChannel$1$3$1 = new FileChannelsKt$readChannel$1$3$1(this.f169262n, this.f169263o, continuation);
        fileChannelsKt$readChannel$1$3$1.f169261m = obj;
        return fileChannelsKt$readChannel$1$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(WriterSuspendSession writerSuspendSession, Continuation continuation) {
        return ((FileChannelsKt$readChannel$1$3$1) create(writerSuspendSession, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        WriterSuspendSession writerSuspendSession;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f169260l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            writerSuspendSession = (WriterSuspendSession) this.f169261m;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            writerSuspendSession = (WriterSuspendSession) this.f169261m;
            ResultKt.m150695b(obj);
        }
        while (true) {
            ChunkBuffer chunkBufferMo148588a = writerSuspendSession.mo148588a(1);
            if (chunkBufferMo148588a == null) {
                this.f169262n.mo148651y().flush();
                this.f169261m = writerSuspendSession;
                this.f169260l = 1;
                if (writerSuspendSession.mo148590c(1, this) == objF) {
                    return objF;
                }
            } else {
                int iM148056a = BufferViewJvmKt.m148056a(this.f169263o, chunkBufferMo148588a);
                if (iM148056a == -1) {
                    return Unit.f175455a;
                }
                writerSuspendSession.mo148589b(iM148056a);
            }
        }
    }
}
