package com.p346my.target;

import android.content.Context;

/* JADX INFO: renamed from: com.my.target.q1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC17987q1 {
    /* JADX INFO: renamed from: a */
    public static boolean m117617a(String str, Context context) {
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("FPDataProvider: Unable to check " + str + " permission! Unexpected throwable in Context.checkCallingOrSelfPermission() method - " + th.getMessage());
        }
    }
}
