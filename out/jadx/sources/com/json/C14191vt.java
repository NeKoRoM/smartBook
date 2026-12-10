package com.json;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.ironsource.vt */
/* JADX INFO: loaded from: classes5.dex */
public class C14191vt {
    /* JADX INFO: renamed from: a */
    public static void m98733a(Context context, String str) throws Exception {
        m98734a(context, str, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m98734a(Context context, String str, String str2) throws Exception {
        if (TextUtils.isEmpty(str)) {
            throw new Exception("url is null");
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        if (!TextUtils.isEmpty(str2)) {
            intent.setPackage(str2);
        }
        context.startActivity(intent);
    }
}
