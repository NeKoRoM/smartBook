package com.kursx.smartbook.auth.usecase;

import com.kursx.smartbook.auth.server.AuthApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096B¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/ResetPasswordUseCaseImpl;", "Lcom/kursx/smartbook/auth/usecase/ResetPasswordUseCase;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "authApi", "<init>", "(Lcom/kursx/smartbook/auth/server/AuthApi;)V", "", "email", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ResetPasswordUseCaseImpl implements ResetPasswordUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AuthApi authApi;

    /* JADX INFO: renamed from: com.kursx.smartbook.auth.usecase.ResetPasswordUseCaseImpl$invoke$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.auth.usecase.ResetPasswordUseCaseImpl", m151441f = "ResetPasswordUseCase.kt", m151442l = {13}, m151443m = "invoke")
    static final class C144041 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f105927l;

        /* JADX INFO: renamed from: n */
        int f105929n;

        C144041(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f105927l = obj;
            this.f105929n |= Integer.MIN_VALUE;
            return ResetPasswordUseCaseImpl.this.invoke(null, this);
        }
    }

    public ResetPasswordUseCaseImpl(AuthApi authApi) {
        Intrinsics.m151744j(authApi, "authApi");
        this.authApi = authApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(String str, Continuation continuation) {
        C144041 c144041;
        if (continuation instanceof C144041) {
            c144041 = (C144041) continuation;
            int i3 = c144041.f105929n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c144041.f105929n = i3 - Integer.MIN_VALUE;
            } else {
                c144041 = new C144041(continuation);
            }
        } else {
            c144041 = new C144041(continuation);
        }
        Object obj = c144041.f105927l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c144041.f105929n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            AuthApi authApi = this.authApi;
            c144041.f105929n = 1;
            if (authApi.m100165a(str, c144041) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
