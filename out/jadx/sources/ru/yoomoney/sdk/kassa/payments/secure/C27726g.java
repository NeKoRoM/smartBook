package ru.yoomoney.sdk.kassa.payments.secure;

import android.content.Context;
import android.util.Base64;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ru.yoomoney.sdk.kassa.payments.extensions.C27264e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.g */
/* JADX INFO: loaded from: classes12.dex */
public final class C27726g {

    /* JADX INFO: renamed from: a */
    public static String f193777a;

    /* JADX INFO: renamed from: a */
    public static final String m167143a(Context context) {
        Intrinsics.m151744j(context, "context");
        if (f193777a == null) {
            StringBuilder sb = new StringBuilder(C27264e.m166999b(context));
            String strM167000c = C27264e.m167000c(context);
            if (strM167000c.length() > 0) {
                sb.append(':');
                sb.append(strM167000c);
            }
            String data = sb.toString();
            Intrinsics.m151743i(data, "builder.toString()");
            Intrinsics.m151744j(data, "data");
            byte[] data2 = data.getBytes(Charsets.UTF_8);
            Intrinsics.m151743i(data2, "this as java.lang.String).getBytes(charset)");
            Intrinsics.m151744j(data2, "data");
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(data2);
            Intrinsics.m151743i(bArrDigest, "getInstance(\"SHA-256\").digest(data)");
            String strEncodeToString = Base64.encodeToString(bArrDigest, 2);
            Intrinsics.m151743i(strEncodeToString, "encodeToString(sha256(da….UTF_8)), Base64.NO_WRAP)");
            f193777a = strEncodeToString;
        }
        String str = f193777a;
        if (str != null) {
            return str;
        }
        Intrinsics.m151734B("password");
        return null;
    }
}
