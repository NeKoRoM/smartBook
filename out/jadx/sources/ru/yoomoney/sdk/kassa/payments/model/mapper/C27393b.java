package ru.yoomoney.sdk.kassa.payments.model.mapper;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthTypeStateResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthTypes;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.ErrorCodeNetwork;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27372d;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27401n;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.b */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C27393b {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.b$a */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f192772a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f192773b;

        static {
            int[] iArr = new int[EnumC27372d.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[AuthTypes.values().length];
            try {
                iArr2[AuthTypes.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AuthTypes.EMERGENCY.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AuthTypes.TOTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[AuthTypes.SECURE_PASSWORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[AuthTypes.PUSH.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[AuthTypes.OAUTH_TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[AuthTypes.PUSH_CODE.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[AuthTypes.UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            f192772a = iArr2;
            int[] iArr3 = new int[ErrorCodeNetwork.values().length];
            try {
                iArr3[ErrorCodeNetwork.INVALID_CONTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[ErrorCodeNetwork.UNSUPPORTED_AUTH_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[ErrorCodeNetwork.INVALID_ANSWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[ErrorCodeNetwork.VERIFY_ATTEMPTS_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[ErrorCodeNetwork.SESSION_DOES_NOT_EXIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[ErrorCodeNetwork.SESSION_EXPIRED.ordinal()] = 6;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[ErrorCodeNetwork.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused23) {
            }
            f192773b = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC27374e m167033a(AuthTypeStateResponse authTypeStateResponse) {
        Intrinsics.m151744j(authTypeStateResponse, "<this>");
        switch (a.f192772a[authTypeStateResponse.getType().ordinal()]) {
            case 1:
                return new AbstractC27374e.e(authTypeStateResponse.getNextSessionTimeLeft(), authTypeStateResponse.getCodeLength(), authTypeStateResponse.getAttemptsCount(), authTypeStateResponse.getAttemptsLeft());
            case 2:
                return AbstractC27374e.a.f192723a;
            case 3:
                return AbstractC27374e.g.f192732a;
            case 4:
                return AbstractC27374e.f.f192731a;
            case 5:
                return AbstractC27374e.d.f192726a;
            case 6:
                return AbstractC27374e.c.f192725a;
            case 7:
            default:
                return AbstractC27374e.h.f192733a;
            case 8:
                return AbstractC27374e.b.f192724a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC27401n m167034b(ErrorCodeNetwork errorCodeNetwork) {
        Intrinsics.m151744j(errorCodeNetwork, "<this>");
        switch (a.f192773b[errorCodeNetwork.ordinal()]) {
            case 1:
                return EnumC27401n.INVALID_CONTEXT;
            case 2:
                return EnumC27401n.UNSUPPORTED_AUTH_TYPE;
            case 3:
                return EnumC27401n.INVALID_ANSWER;
            case 4:
                return EnumC27401n.VERIFY_ATTEMPTS_EXCEEDED;
            case 5:
                return EnumC27401n.SESSION_DOES_NOT_EXIST;
            case 6:
                return EnumC27401n.SESSION_EXPIRED;
            case 7:
                return EnumC27401n.UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
