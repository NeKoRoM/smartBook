package com.p346my.target;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.m9 */
/* JADX INFO: loaded from: classes2.dex */
public final class C17914m9 {
    /* JADX INFO: renamed from: a */
    public C17897l9 m117347a(String str) {
        try {
            String string = new JSONObject(str).getString("id");
            if (!TextUtils.isEmpty(string)) {
                return new C17897l9(string);
            }
            AbstractC17864ja.m117087a("ShoppablePostMessageParamsParser: can't parse shoppablePostMessageParams – shoppableAdsDataId is empty");
            return null;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ShoppablePostMessageParamsParser: can't parse shoppablePostMessageParams – " + th.getMessage());
            return null;
        }
    }
}
