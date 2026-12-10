package com.kursx.smartbook.auth.usecase;

import com.google.android.gms.common.Scopes;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.auth.server.RegistrationRequest;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.dto.UserResponse;
import com.kursx.smartbook.shared.dto.UserResponseKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/auth/usecase/RegistrationUseCaseImpl;", "Lcom/kursx/smartbook/auth/usecase/RegistrationUseCase;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "authApi", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "<init>", "(Lcom/kursx/smartbook/auth/server/AuthApi;Lcom/kursx/smartbook/shared/Profile;)V", "", "email", "password", "Lcom/kursx/smartbook/shared/dto/UserResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "c", "Lcom/kursx/smartbook/shared/Profile;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RegistrationUseCaseImpl implements RegistrationUseCase {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AuthApi authApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: com.kursx.smartbook.auth.usecase.RegistrationUseCaseImpl$invoke$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.auth.usecase.RegistrationUseCaseImpl", m151441f = "RegistrationUseCase.kt", m151442l = {21}, m151443m = "invoke")
    static final class C144031 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f105920l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f105921m;

        /* JADX INFO: renamed from: o */
        int f105923o;

        C144031(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f105921m = obj;
            this.f105923o |= Integer.MIN_VALUE;
            return RegistrationUseCaseImpl.this.invoke(null, null, this);
        }
    }

    public RegistrationUseCaseImpl(AuthApi authApi, Profile profile) {
        Intrinsics.m151744j(authApi, "authApi");
        Intrinsics.m151744j(profile, "profile");
        this.authApi = authApi;
        this.profile = profile;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(String str, String str2, Continuation continuation) {
        C144031 c144031;
        RegistrationUseCaseImpl registrationUseCaseImpl;
        if (continuation instanceof C144031) {
            c144031 = (C144031) continuation;
            int i3 = c144031.f105923o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c144031.f105923o = i3 - Integer.MIN_VALUE;
            } else {
                c144031 = new C144031(continuation);
            }
        } else {
            c144031 = new C144031(continuation);
        }
        Object objM100173i = c144031.f105921m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c144031.f105923o;
        if (i4 == 0) {
            ResultKt.m150695b(objM100173i);
            AuthApi authApi = this.authApi;
            RegistrationRequest registrationRequest = new RegistrationRequest(StringExtensionsKt.m108765d(str), StringExtensionsKt.m108766e(EncrDataImpl.INSTANCE.m108271a(97, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, 100, IronSourceConstants.FIRST_INSTANCE_RESULT, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 105, 100) + str2));
            c144031.f105920l = this;
            c144031.f105923o = 1;
            objM100173i = authApi.m100173i(registrationRequest, c144031);
            if (objM100173i == objF) {
                return objF;
            }
            registrationUseCaseImpl = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            registrationUseCaseImpl = (RegistrationUseCaseImpl) c144031.f105920l;
            ResultKt.m150695b(objM100173i);
        }
        registrationUseCaseImpl.profile.m108394a(UserResponseKt.m108678a((UserResponse) objM100173i));
        return objM100173i;
    }
}
