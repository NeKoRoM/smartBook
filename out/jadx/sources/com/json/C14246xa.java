package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import java.util.Random;
import org.json.JSONException;

/* JADX INFO: renamed from: com.ironsource.xa */
/* JADX INFO: loaded from: classes12.dex */
public class C14246xa {

    /* JADX INFO: renamed from: d */
    public static final int f104584d = 1;

    /* JADX INFO: renamed from: e */
    public static final int f104585e = 2;

    /* JADX INFO: renamed from: f */
    public static final String f104586f = "C38FB23A402222A0C17D34A92F971D1F";

    /* JADX INFO: renamed from: g */
    public static final String f104587g = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDaUZaiASqhU4+s3JiQaIzVYtC+rZiPX2K+ZRg4C21kBZDNQM5+SEkp5GT5a9W/IR2oz6Q/ucifXcc7QEo5Xl5GX1BAhFI+8KaxPmn5Km5zFdH0aCvrrpDYQpH239Q+2uuUC79G5MpfSIw0zixU4VkF0WbVdHDpgQDds39cPl6cTwIDAQAB";

    /* JADX INFO: renamed from: h */
    public static final String f104588h = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    /* JADX INFO: renamed from: i */
    public static final int f104589i = 32;

    /* JADX INFO: renamed from: j */
    private static final C14246xa f104590j = new C14246xa();

    /* JADX INFO: renamed from: a */
    private String f104591a = "";

    /* JADX INFO: renamed from: b */
    private String f104592b = "";

    /* JADX INFO: renamed from: c */
    private String f104593c = "";

    /* JADX INFO: renamed from: a */
    private String m98925a(String str, int i3) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(str.charAt(random.nextInt(str.length())));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static C14246xa m98926b() {
        return f104590j;
    }

    /* JADX INFO: renamed from: a */
    public String m98927a() throws JSONException {
        if (TextUtils.isEmpty(this.f104593c)) {
            try {
                this.f104593c = C13327bj.m93716a(m98929d(), f104587g);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                String str = "Session key encryption exception: " + e3.getLocalizedMessage();
                IronLog.INTERNAL.error(str);
                throw new JSONException(str);
            }
        }
        return this.f104593c;
    }

    /* JADX INFO: renamed from: c */
    public String m98928c() {
        if (TextUtils.isEmpty(this.f104591a)) {
            this.f104591a = f104586f;
        }
        return this.f104591a;
    }

    /* JADX INFO: renamed from: d */
    public synchronized String m98929d() {
        try {
            if (TextUtils.isEmpty(this.f104592b)) {
                this.f104592b = m98925a(f104588h, 32);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f104592b;
    }
}
