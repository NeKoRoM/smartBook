package kotlinx.p402io;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001c\u0010\u0005\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "", "a", "(Ljava/lang/AssertionError;)Z", "isAndroidGetsocknameError", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class JvmCoreKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m159790a(AssertionError assertionError) {
        Intrinsics.m151744j(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? StringsKt.m158007W(message, "getsockname failed", false, 2, null) : false;
    }
}
