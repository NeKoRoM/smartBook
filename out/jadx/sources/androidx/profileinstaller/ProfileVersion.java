package androidx.profileinstaller;

import androidx.annotation.RestrictTo;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class ProfileVersion {

    /* JADX INFO: renamed from: a */
    static final byte[] f46384a = {48, 49, 53, 0};

    /* JADX INFO: renamed from: b */
    static final byte[] f46385b = {48, 49, 48, 0};

    /* JADX INFO: renamed from: c */
    static final byte[] f46386c = {48, 48, 57, 0};

    /* JADX INFO: renamed from: d */
    static final byte[] f46387d = {48, 48, 53, 0};

    /* JADX INFO: renamed from: e */
    static final byte[] f46388e = {48, 48, 49, 0};

    /* JADX INFO: renamed from: f */
    static final byte[] f46389f = {48, 48, 49, 0};

    /* JADX INFO: renamed from: g */
    static final byte[] f46390g = {48, 48, 50, 0};

    /* JADX INFO: renamed from: a */
    static String m39543a(byte[] bArr) {
        return (Arrays.equals(bArr, f46388e) || Arrays.equals(bArr, f46387d)) ? StringUtils.PROCESS_POSTFIX_DELIMITER : "!";
    }
}
