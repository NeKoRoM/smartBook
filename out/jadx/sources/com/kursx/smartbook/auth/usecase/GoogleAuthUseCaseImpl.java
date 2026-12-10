package com.kursx.smartbook.auth.usecase;

import com.google.android.gms.common.Scopes;
import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.dto.UserResponse;
import com.kursx.smartbook.shared.dto.UserResponseKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096B¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/GoogleAuthUseCaseImpl;", "Lcom/kursx/smartbook/auth/usecase/GoogleAuthUseCase;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "authApi", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lcom/kursx/smartbook/auth/server/AuthApi;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "token", "Lcom/kursx/smartbook/common/UserDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "c", "Lcom/kursx/smartbook/shared/Profile;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/Preferences;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleAuthUseCaseImpl implements GoogleAuthUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AuthApi authApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: com.kursx.smartbook.auth.usecase.GoogleAuthUseCaseImpl$invoke$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.auth.usecase.GoogleAuthUseCaseImpl", m151441f = "GoogleAuthUseCase.kt", m151442l = {21}, m151443m = "invoke")
    static final class C144001 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f105894l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f105895m;

        /* JADX INFO: renamed from: o */
        int f105897o;

        C144001(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f105895m = obj;
            this.f105897o |= Integer.MIN_VALUE;
            return GoogleAuthUseCaseImpl.this.invoke(null, this);
        }
    }

    public GoogleAuthUseCaseImpl(AuthApi authApi, Profile profile, Preferences prefs) {
        Intrinsics.m151744j(authApi, "authApi");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(prefs, "prefs");
        this.authApi = authApi;
        this.profile = profile;
        this.prefs = prefs;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(String str, Continuation continuation) {
        C144001 c144001;
        GoogleAuthUseCaseImpl googleAuthUseCaseImpl;
        if (continuation instanceof C144001) {
            c144001 = (C144001) continuation;
            int i3 = c144001.f105897o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c144001.f105897o = i3 - Integer.MIN_VALUE;
            } else {
                c144001 = new C144001(continuation);
            }
        } else {
            c144001 = new C144001(continuation);
        }
        Object objM100170f = c144001.f105895m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c144001.f105897o;
        if (i4 == 0) {
            ResultKt.m150695b(objM100170f);
            AuthApi authApi = this.authApi;
            String strM108731c = ExtensionsKt.m108731c(DateTime.f117260a.m108206f(this.prefs));
            c144001.f105894l = this;
            c144001.f105897o = 1;
            objM100170f = authApi.m100170f(str, strM108731c, c144001);
            if (objM100170f == objF) {
                return objF;
            }
            googleAuthUseCaseImpl = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            googleAuthUseCaseImpl = (GoogleAuthUseCaseImpl) c144001.f105894l;
            ResultKt.m150695b(objM100170f);
        }
        UserDto userDtoM108678a = UserResponseKt.m108678a((UserResponse) objM100170f);
        googleAuthUseCaseImpl.profile.m108394a(userDtoM108678a);
        return userDtoM108678a;
    }
}
