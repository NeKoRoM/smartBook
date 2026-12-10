package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.b1 */
/* JADX INFO: loaded from: classes13.dex */
public final class C18158b1 {

    /* JADX INFO: renamed from: a */
    private static volatile String f129769a;

    /* JADX INFO: renamed from: a */
    public static String m118520a(Context context) {
        String strM118904j = f129769a;
        if (strM118904j == null) {
            synchronized (C18158b1.class) {
                try {
                    strM118904j = f129769a;
                    if (strM118904j == null) {
                        strM118904j = C18237r0.m118877a(context).m118904j();
                        if (TextUtils.isEmpty(strM118904j)) {
                            strM118904j = UUID.randomUUID().toString();
                            C18237r0.m118877a(context).m118907k(strM118904j);
                            f129769a = strM118904j;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return strM118904j;
    }
}
