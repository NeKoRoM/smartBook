package ru.yoomoney.sdk.auth.transferData;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepository;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketVerifyRequest;
import ru.yoomoney.sdk.auth.api.sessionTicket.method.SessionTicketVerifyResponse;

/* JADX INFO: renamed from: ru.yoomoney.sdk.auth.transferData.a */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl$prepareData$1$2$1", m151441f = "TransferDataRepositoryImpl.kt", m151442l = {21}, m151443m = "invokeSuspend")
public final class C26853a extends SuspendLambda implements Function1<Continuation<? super Result<? extends SessionTicketVerifyResponse>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f189565a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TransferDataRepositoryImpl f189566b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f189567c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26853a(String str, Continuation continuation, TransferDataRepositoryImpl transferDataRepositoryImpl) {
        super(1, continuation);
        this.f189566b = transferDataRepositoryImpl;
        this.f189567c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new C26853a(this.f189567c, continuation, this.f189566b);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C26853a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f189565a;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SessionTicketRepository sessionTicketRepository = this.f189566b.sessionTicketRepository;
            SessionTicketVerifyRequest sessionTicketVerifyRequest = new SessionTicketVerifyRequest(this.f189567c);
            this.f189565a = 1;
            obj = sessionTicketRepository.verify(sessionTicketVerifyRequest, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
