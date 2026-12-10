package com.kursx.smartbook.auth.usecase;

import com.google.android.gms.common.Scopes;
import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.ActivateTrialUseCase;
import com.kursx.smartbook.shared.Profile;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096B¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/ActivateTrialUseCaseImpl;", "Lcom/kursx/smartbook/entities/ActivateTrialUseCase;", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/auth/server/AuthApi;", "authApi", "<init>", "(Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/auth/server/AuthApi;)V", "Lkotlin/Result;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/shared/Profile;", "c", "Lcom/kursx/smartbook/auth/server/AuthApi;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ActivateTrialUseCaseImpl implements ActivateTrialUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AuthApi authApi;

    /* JADX INFO: renamed from: com.kursx.smartbook.auth.usecase.ActivateTrialUseCaseImpl$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.auth.usecase.ActivateTrialUseCaseImpl", m151441f = "ActivateTrialUseCase.kt", m151442l = {15}, m151443m = "invoke-IoAF18A")
    static final class C143981 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f105876l;

        /* JADX INFO: renamed from: n */
        int f105878n;

        C143981(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f105876l = obj;
            this.f105878n |= Integer.MIN_VALUE;
            return ActivateTrialUseCaseImpl.this.invoke(this);
        }
    }

    public ActivateTrialUseCaseImpl(Profile profile, AuthApi authApi) {
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(authApi, "authApi");
        this.profile = profile;
        this.authApi = authApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(Continuation continuation) {
        C143981 c143981;
        Object objM150685b;
        String email;
        if (continuation instanceof C143981) {
            c143981 = (C143981) continuation;
            int i3 = c143981.f105878n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c143981.f105878n = i3 - Integer.MIN_VALUE;
            } else {
                c143981 = new C143981(continuation);
            }
        } else {
            c143981 = new C143981(continuation);
        }
        Object objM100167c = c143981.f105876l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c143981.f105878n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(objM100167c);
                Result.Companion companion = Result.INSTANCE;
                UserDto userDto = (UserDto) this.profile.getUser().getValue();
                if (userDto != null && (email = userDto.getEmail()) != null) {
                    AuthApi authApi = this.authApi;
                    c143981.f105878n = 1;
                    objM100167c = authApi.m100167c(email, c143981);
                    if (objM100167c == objF) {
                        return objF;
                    }
                }
                objM150685b = Result.m150685b(Unit.f175455a);
                return Result.m150684a(objM150685b);
            }
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM100167c);
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        return Result.m150684a(objM150685b);
    }
}
