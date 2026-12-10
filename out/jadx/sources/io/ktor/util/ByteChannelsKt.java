package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteChannelKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlin/Pair;", "a", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteChannelsKt {
    /* JADX INFO: renamed from: a */
    public static final Pair m148057a(ByteReadChannel byteReadChannel, CoroutineScope coroutineScope) {
        Intrinsics.m151744j(byteReadChannel, "<this>");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        final ByteChannel byteChannelM148487a = ByteChannelKt.m148487a(true);
        final ByteChannel byteChannelM148487a2 = ByteChannelKt.m148487a(true);
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new ByteChannelsKt$split$1(byteReadChannel, byteChannelM148487a, byteChannelM148487a2, null), 3, null).mo148635r(new Function1<Throwable, Unit>() { // from class: io.ktor.util.ByteChannelsKt$split$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                if (th == null) {
                    return;
                }
                byteChannelM148487a.mo148462m(th);
                byteChannelM148487a2.mo148462m(th);
            }
        });
        return TuplesKt.m150704a(byteChannelM148487a, byteChannelM148487a2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: b */
    public static final Object m148058b(ByteReadChannel byteReadChannel, Continuation continuation) {
        ByteChannelsKt$toByteArray$1 byteChannelsKt$toByteArray$1;
        if (continuation instanceof ByteChannelsKt$toByteArray$1) {
            byteChannelsKt$toByteArray$1 = (ByteChannelsKt$toByteArray$1) continuation;
            int i3 = byteChannelsKt$toByteArray$1.f169124m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannelsKt$toByteArray$1.f169124m = i3 - Integer.MIN_VALUE;
            } else {
                byteChannelsKt$toByteArray$1 = new ByteChannelsKt$toByteArray$1(continuation);
            }
        } else {
            byteChannelsKt$toByteArray$1 = new ByteChannelsKt$toByteArray$1(continuation);
        }
        ByteChannelsKt$toByteArray$1 byteChannelsKt$toByteArray$2 = byteChannelsKt$toByteArray$1;
        Object objM148607a = byteChannelsKt$toByteArray$2.f169123l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = byteChannelsKt$toByteArray$2.f169124m;
        if (i4 == 0) {
            ResultKt.m150695b(objM148607a);
            byteChannelsKt$toByteArray$2.f169124m = 1;
            objM148607a = ByteReadChannel.DefaultImpls.m148607a(byteReadChannel, 0L, byteChannelsKt$toByteArray$2, 1, null);
            if (objM148607a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM148607a);
        }
        return StringsKt.m148965d((ByteReadPacket) objM148607a, 0, 1, null);
    }
}
