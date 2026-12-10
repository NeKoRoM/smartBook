package com.p346my.tracker.obfuscated;

import java.security.MessageDigest;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C18216n {
    /* JADX INFO: renamed from: a */
    public static String m118726a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b3 : bArrDigest) {
                sb.append(String.format("%02X", Byte.valueOf(b3)));
            }
            return sb.toString().toLowerCase();
        } catch (Throwable unused) {
            return null;
        }
    }
}
