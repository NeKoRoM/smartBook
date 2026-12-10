package com.bykv.p040vk.openvk.YFl.YFl.YFl.DSW;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.YFl.DSW.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C5495Sg {

    /* JADX INFO: renamed from: a */
    private static final MessageDigest f62268a = m55681c();

    /* JADX INFO: renamed from: b */
    private static final char[] f62269b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static String m55679a(String str) {
        byte[] bArrDigest;
        MessageDigest messageDigest = f62268a;
        if (messageDigest == null || TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes(Charset.forName(C16907C.UTF8_NAME));
        synchronized (C5495Sg.class) {
            bArrDigest = messageDigest.digest(bytes);
        }
        return m55680b(bArrDigest);
    }

    /* JADX INFO: renamed from: b */
    public static String m55680b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i4 = i3 + 1;
            char[] cArr2 = f62269b;
            cArr[i3] = cArr2[(b3 & 240) >> 4];
            i3 += 2;
            cArr[i4] = cArr2[b3 & Ascii.f52489SI];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: c */
    private static MessageDigest m55681c() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
