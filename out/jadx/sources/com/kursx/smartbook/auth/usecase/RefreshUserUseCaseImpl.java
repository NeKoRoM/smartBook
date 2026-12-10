package com.kursx.smartbook.auth.usecase;

import com.google.android.gms.common.Scopes;
import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.dto.UserResponse;
import com.kursx.smartbook.shared.dto.UserResponseKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import javax.inject.Provider;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096B¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/RefreshUserUseCaseImpl;", "Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "authApi", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "<init>", "(Ljavax/inject/Provider;Lcom/kursx/smartbook/shared/Profile;)V", "Lkotlin/Result;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljavax/inject/Provider;", "c", "Lcom/kursx/smartbook/shared/Profile;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RefreshUserUseCaseImpl implements RefreshUserUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Provider authApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: com.kursx.smartbook.auth.usecase.RefreshUserUseCaseImpl$invoke$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.auth.usecase.RefreshUserUseCaseImpl", m151441f = "RefreshUserUseCase.kt", m151442l = {25}, m151443m = "invoke-IoAF18A")
    static final class C144021 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f105911l;

        /* JADX INFO: renamed from: m */
        Object f105912m;

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f105913n;

        /* JADX INFO: renamed from: p */
        int f105915p;

        C144021(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f105913n = obj;
            this.f105915p |= Integer.MIN_VALUE;
            return RefreshUserUseCaseImpl.this.invoke(this);
        }
    }

    public RefreshUserUseCaseImpl(Provider authApi, Profile profile) {
        Intrinsics.m151744j(authApi, "authApi");
        Intrinsics.m151744j(profile, "profile");
        this.authApi = authApi;
        this.profile = profile;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00db  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0099, please report this as an issue */
    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(Continuation continuation) {
        C144021 c144021;
        RefreshUserUseCaseImpl refreshUserUseCaseImpl;
        String email;
        RefreshUserUseCaseImpl refreshUserUseCaseImpl2;
        Object objM150685b;
        Throwable thM150688e;
        HttpException httpException;
        UserDto userDto;
        String email2;
        if (continuation instanceof C144021) {
            c144021 = (C144021) continuation;
            int i3 = c144021.f105915p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c144021.f105915p = i3 - Integer.MIN_VALUE;
            } else {
                c144021 = new C144021(continuation);
            }
        } else {
            c144021 = new C144021(continuation);
        }
        Object objM100168d = c144021.f105913n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c144021.f105915p;
        if (i4 == 0) {
            ResultKt.m150695b(objM100168d);
            try {
                Result.Companion companion = Result.INSTANCE;
                UserDto userDto2 = (UserDto) this.profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    refreshUserUseCaseImpl = this;
                } else {
                    AuthApi authApi = (AuthApi) this.authApi.get();
                    String strM108765d = StringExtensionsKt.m108765d(email);
                    c144021.f105911l = this;
                    c144021.f105912m = this;
                    c144021.f105915p = 1;
                    objM100168d = authApi.m100168d(strM108765d, c144021);
                    if (objM100168d == objF) {
                        return objF;
                    }
                    refreshUserUseCaseImpl = this;
                    refreshUserUseCaseImpl2 = refreshUserUseCaseImpl;
                }
                objM150685b = Result.m150685b(Unit.f175455a);
            } catch (Throwable th) {
                th = th;
                refreshUserUseCaseImpl = this;
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            thM150688e = Result.m150688e(objM150685b);
            if (thM150688e != null) {
                if (thM150688e instanceof HttpException) {
                    httpException = (HttpException) thM150688e;
                    if (httpException.m165455a() != 401) {
                        userDto = (UserDto) refreshUserUseCaseImpl.profile.getUser().getValue();
                        if (userDto != null) {
                            email2 = userDto.getEmail();
                        } else {
                            email2 = null;
                        }
                        LoggerKt.m108356c(new SmartBookHttpException(httpException, "RefreshUserUseCaseImpl " + email2), null, 2, null);
                    }
                } else if (thM150688e instanceof IOException) {
                    thM150688e.printStackTrace();
                } else {
                    UserDto userDto3 = (UserDto) refreshUserUseCaseImpl.profile.getUser().getValue();
                    LoggerKt.m108355b(thM150688e, "RefreshUserUseCaseImpl " + (userDto3 != null ? userDto3.getEmail() : null));
                }
            }
            return Result.m150684a(objM150685b);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        refreshUserUseCaseImpl2 = (RefreshUserUseCaseImpl) c144021.f105912m;
        refreshUserUseCaseImpl = (RefreshUserUseCaseImpl) c144021.f105911l;
        try {
            ResultKt.m150695b(objM100168d);
        } catch (Throwable th2) {
            th = th2;
            Result.Companion companion3 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        refreshUserUseCaseImpl2.profile.m108394a(UserResponseKt.m108678a((UserResponse) objM100168d));
        objM150685b = Result.m150685b(Unit.f175455a);
        thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null) {
            if (thM150688e instanceof HttpException) {
                httpException = (HttpException) thM150688e;
                if (httpException.m165455a() != 401) {
                    userDto = (UserDto) refreshUserUseCaseImpl.profile.getUser().getValue();
                    if (userDto != null) {
                        email2 = userDto.getEmail();
                    } else {
                        email2 = null;
                    }
                    LoggerKt.m108356c(new SmartBookHttpException(httpException, "RefreshUserUseCaseImpl " + email2), null, 2, null);
                }
            } else if (thM150688e instanceof IOException) {
                thM150688e.printStackTrace();
            } else {
                UserDto userDto4 = (UserDto) refreshUserUseCaseImpl.profile.getUser().getValue();
                if (userDto4 != null) {
                }
                LoggerKt.m108355b(thM150688e, "RefreshUserUseCaseImpl " + (userDto4 != null ? userDto4.getEmail() : null));
            }
        }
        return Result.m150684a(objM150685b);
    }
}
