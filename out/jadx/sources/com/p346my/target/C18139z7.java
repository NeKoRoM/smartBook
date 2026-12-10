package com.p346my.target;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.my.target.z7 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18139z7 {
    /* JADX INFO: renamed from: a */
    public C18107x7 m118408a(String str, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(str)) {
                AbstractC17864ja.m117087a("PostMessageParser: can't parse postMessage – type is empty");
                return null;
            }
            if (TextUtils.isEmpty(str2)) {
                AbstractC17864ja.m117087a("PostMessageParser: can't parse postMessage – action is empty");
                return null;
            }
            if (!TextUtils.isEmpty(str3)) {
                return C18107x7.m118250a(str, str2, str3);
            }
            AbstractC17864ja.m117087a("PostMessageParser: can't parse postMessage – params is empty");
            return null;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("PostMessageParser: can't parse postMessage – " + th.getMessage());
            return null;
        }
    }
}
