package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.O2 */
/* JADX INFO: loaded from: classes9.dex */
public final class C20196O2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f145794a = 0;

    static {
        Pattern.compile("[^0-9a-zA-Z,`’\\.\\+\\-'\\s\"]");
        Pattern.compile("\\s+");
    }

    /* JADX INFO: renamed from: a */
    public static String m130860a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        char cCharAt = str.charAt(0);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        return Character.toUpperCase(cCharAt) + str.substring(1);
    }

    /* JADX INFO: renamed from: a */
    public static String m130861a(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m130862a(@NonNull byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b3 : bArr) {
            sb.append("0123456789abcdef".charAt((b3 & 240) >> 4));
            sb.append("0123456789abcdef".charAt(b3 & Ascii.f52489SI));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m130863b(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m130864c(@Nullable String str) {
        if (str != null) {
            try {
                return str.getBytes(C16907C.UTF8_NAME);
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static byte[] m130865d(@Nullable String str) {
        return str == null ? new byte[0] : str.getBytes();
    }
}
