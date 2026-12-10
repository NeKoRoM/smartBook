package io.ktor.util.cio;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "limit", "", "a", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ReadersKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m148184a(ByteReadChannel byteReadChannel, int i3, Continuation continuation) {
        ReadersKt$toByteArray$1 readersKt$toByteArray$1;
        if (continuation instanceof ReadersKt$toByteArray$1) {
            readersKt$toByteArray$1 = (ReadersKt$toByteArray$1) continuation;
            int i4 = readersKt$toByteArray$1.f169283m;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                readersKt$toByteArray$1.f169283m = i4 - Integer.MIN_VALUE;
            } else {
                readersKt$toByteArray$1 = new ReadersKt$toByteArray$1(continuation);
            }
        } else {
            readersKt$toByteArray$1 = new ReadersKt$toByteArray$1(continuation);
        }
        Object objMo148413B = readersKt$toByteArray$1.f169282l;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = readersKt$toByteArray$1.f169283m;
        if (i5 == 0) {
            ResultKt.m150695b(objMo148413B);
            readersKt$toByteArray$1.f169283m = 1;
            objMo148413B = byteReadChannel.mo148413B(i3, readersKt$toByteArray$1);
            if (objMo148413B == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objMo148413B);
        }
        return StringsKt.m148965d((ByteReadPacket) objMo148413B, 0, 1, null);
    }
}
