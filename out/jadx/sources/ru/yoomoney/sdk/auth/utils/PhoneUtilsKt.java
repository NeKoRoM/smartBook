package ru.yoomoney.sdk.auth.utils;

import com.google.i18n.phonenumbers.PhoneNumberUtil;
import com.google.i18n.phonenumbers.Phonenumber;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\b"}, m150671d2 = {"phoneUtil", "Lcom/google/i18n/phonenumbers/PhoneNumberUtil;", "getPhoneUtil", "()Lcom/google/i18n/phonenumbers/PhoneNumberUtil;", "formatAndMaskNumber", "", "str", TtmlNode.TAG_REGION, "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneUtilsKt {

    @NotNull
    private static final PhoneNumberUtil phoneUtil;

    static {
        PhoneNumberUtil phoneNumberUtilM87542s = PhoneNumberUtil.m87542s();
        Intrinsics.m151743i(phoneNumberUtilM87542s, "getInstance()");
        phoneUtil = phoneNumberUtilM87542s;
    }

    @NotNull
    public static final String formatAndMaskNumber(@NotNull String str, @Nullable String str2) {
        Object objM150685b;
        Intrinsics.m151744j(str, "str");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM150685b = Result.m150685b(phoneUtil.m87559Y(str, str2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        if (Result.m150691i(objM150685b)) {
            objM150685b = phoneUtil.m87565k((Phonenumber.PhoneNumber) objM150685b, PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL);
        }
        Object objM150685b2 = Result.m150685b(objM150685b);
        Object obj = str;
        if (!Result.m150690g(objM150685b2)) {
            obj = objM150685b2;
        }
        return (String) obj;
    }

    public static /* synthetic */ String formatAndMaskNumber$default(String str, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        return formatAndMaskNumber(str, str2);
    }

    @NotNull
    public static final PhoneNumberUtil getPhoneUtil() {
        return phoneUtil;
    }
}
