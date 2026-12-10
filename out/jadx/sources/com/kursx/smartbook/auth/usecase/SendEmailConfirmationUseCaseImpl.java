package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096B¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/SendEmailConfirmationUseCaseImpl;", "Lcom/kursx/smartbook/auth/usecase/SendEmailConfirmationUseCase;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "authApi", "<init>", "(Lcom/kursx/smartbook/auth/server/AuthApi;)V", "", "email", "Lkotlin/Result;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SendEmailConfirmationUseCaseImpl implements SendEmailConfirmationUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AuthApi authApi;

    /* JADX INFO: renamed from: com.kursx.smartbook.auth.usecase.SendEmailConfirmationUseCaseImpl$invoke$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.auth.usecase.SendEmailConfirmationUseCaseImpl", m151441f = "SendEmailConfirmationUseCase.kt", m151442l = {16}, m151443m = "invoke-gIAlu-s")
    static final class C144051 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f105932l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f105933m;

        /* JADX INFO: renamed from: o */
        int f105935o;

        C144051(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f105933m = obj;
            this.f105935o |= Integer.MIN_VALUE;
            return SendEmailConfirmationUseCaseImpl.this.invoke(null, this);
        }
    }

    public SendEmailConfirmationUseCaseImpl(AuthApi authApi) {
        Intrinsics.m151744j(authApi, "authApi");
        this.authApi = authApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(String str, Continuation continuation) {
        C144051 c144051;
        Object objM150685b;
        if (continuation instanceof C144051) {
            c144051 = (C144051) continuation;
            int i3 = c144051.f105935o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c144051.f105935o = i3 - Integer.MIN_VALUE;
            } else {
                c144051 = new C144051(continuation);
            }
        } else {
            c144051 = new C144051(continuation);
        }
        Object obj = c144051.f105933m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c144051.f105935o;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                Result.Companion companion = Result.INSTANCE;
                AuthApi authApi = this.authApi;
                c144051.f105932l = str;
                c144051.f105935o = 1;
                if (authApi.m100169e(str, c144051) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c144051.f105932l;
                ResultKt.m150695b(obj);
            }
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            if (thM150688e instanceof HttpException) {
                LoggerKt.m108356c(new SmartBookHttpException((HttpException) thM150688e, "SendEmailConfirmationUseCase " + str), null, 2, null);
            } else {
                LoggerKt.m108356c(thM150688e, null, 2, null);
            }
        }
        return Result.m150684a(objM150685b);
    }
}
