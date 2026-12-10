package com.json.sdk.controller;

import com.json.C13329bl;
import com.json.C13582i9;
import com.json.mediationsdk.logger.IronLog;
import java.security.MessageDigest;
import java.util.UUID;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.s */
/* JADX INFO: loaded from: classes12.dex */
final class C14054s {

    /* JADX INFO: renamed from: b */
    private static final String f103292b = "MD5";

    /* JADX INFO: renamed from: a */
    private String f103293a;

    C14054s(String str) {
        this.f103293a = str;
    }

    /* JADX INFO: renamed from: a */
    static String m98022a() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: a */
    private String m98023a(String str) {
        try {
            return C13329bl.m93722a(str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return m98025b(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m98024a(byte[] bArr) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte b3 : bArr) {
            String hexString = Integer.toHexString(b3 & 255);
            if (hexString.length() < 2) {
                hexString = "0" + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private String m98025b(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return m98024a(messageDigest.digest());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m98026a(String str, String str2, String str3) {
        try {
            return str3.equalsIgnoreCase(m98023a(str + str2 + this.f103293a));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    String m98027b() {
        return this.f103293a;
    }
}
