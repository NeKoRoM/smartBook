package io.ktor.client.call;

import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.StringsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0003"}, m150671d2 = {"Lio/ktor/client/call/HttpClientCall;", "a", "(Lio/ktor/client/call/HttpClientCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SavedCallKt {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public static final Object m146116a(HttpClientCall httpClientCall, Continuation continuation) {
        SavedCallKt$save$1 savedCallKt$save$1;
        if (continuation instanceof SavedCallKt$save$1) {
            savedCallKt$save$1 = (SavedCallKt$save$1) continuation;
            int i3 = savedCallKt$save$1.f166412n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                savedCallKt$save$1.f166412n = i3 - Integer.MIN_VALUE;
            } else {
                savedCallKt$save$1 = new SavedCallKt$save$1(continuation);
            }
        } else {
            savedCallKt$save$1 = new SavedCallKt$save$1(continuation);
        }
        SavedCallKt$save$1 savedCallKt$save$2 = savedCallKt$save$1;
        Object objM148607a = savedCallKt$save$2.f166411m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = savedCallKt$save$2.f166412n;
        if (i4 == 0) {
            ResultKt.m150695b(objM148607a);
            ByteReadChannel content = httpClientCall.m146110f().getContent();
            savedCallKt$save$2.f166410l = httpClientCall;
            savedCallKt$save$2.f166412n = 1;
            objM148607a = ByteReadChannel.DefaultImpls.m148607a(content, 0L, savedCallKt$save$2, 1, null);
            if (objM148607a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpClientCall = (HttpClientCall) savedCallKt$save$2.f166410l;
            ResultKt.m150695b(objM148607a);
        }
        return new SavedHttpCall(httpClientCall.getClient(), httpClientCall.m146109e(), httpClientCall.m146110f(), StringsKt.m148965d((ByteReadPacket) objM148607a, 0, 1, null));
    }
}
