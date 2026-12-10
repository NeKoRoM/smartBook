package io.ktor.client.statement;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelKt;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m150671d2 = {"Lio/ktor/client/statement/HttpResponse;", "", "count", "", "a", "(Lio/ktor/client/statement/HttpResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ReadersKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m146816a(HttpResponse httpResponse, int i3, Continuation continuation) {
        ReadersKt$readBytes$1 readersKt$readBytes$1;
        if (continuation instanceof ReadersKt$readBytes$1) {
            readersKt$readBytes$1 = (ReadersKt$readBytes$1) continuation;
            int i4 = readersKt$readBytes$1.f167572n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                readersKt$readBytes$1.f167572n = i4 - Integer.MIN_VALUE;
            } else {
                readersKt$readBytes$1 = new ReadersKt$readBytes$1(continuation);
            }
        } else {
            readersKt$readBytes$1 = new ReadersKt$readBytes$1(continuation);
        }
        Object obj = readersKt$readBytes$1.f167571m;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = readersKt$readBytes$1.f167572n;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byte[] bArr = (byte[]) readersKt$readBytes$1.f167570l;
            ResultKt.m150695b(obj);
            return bArr;
        }
        ResultKt.m150695b(obj);
        byte[] bArr2 = new byte[i3];
        ByteReadChannel content = httpResponse.getContent();
        readersKt$readBytes$1.f167570l = bArr2;
        readersKt$readBytes$1.f167572n = 1;
        return ByteReadChannelKt.m148620h(content, bArr2, readersKt$readBytes$1) == objF ? objF : bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: b */
    public static final Object m146817b(HttpResponse httpResponse, Continuation continuation) {
        ReadersKt$readBytes$3 readersKt$readBytes$3;
        if (continuation instanceof ReadersKt$readBytes$3) {
            readersKt$readBytes$3 = (ReadersKt$readBytes$3) continuation;
            int i3 = readersKt$readBytes$3.f167574m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                readersKt$readBytes$3.f167574m = i3 - Integer.MIN_VALUE;
            } else {
                readersKt$readBytes$3 = new ReadersKt$readBytes$3(continuation);
            }
        } else {
            readersKt$readBytes$3 = new ReadersKt$readBytes$3(continuation);
        }
        ReadersKt$readBytes$3 readersKt$readBytes$4 = readersKt$readBytes$3;
        Object objM148607a = readersKt$readBytes$4.f167573l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = readersKt$readBytes$4.f167574m;
        if (i4 == 0) {
            ResultKt.m150695b(objM148607a);
            ByteReadChannel content = httpResponse.getContent();
            readersKt$readBytes$4.f167574m = 1;
            objM148607a = ByteReadChannel.DefaultImpls.m148607a(content, 0L, readersKt$readBytes$4, 1, null);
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
