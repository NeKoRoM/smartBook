package com.json.sdk.controller;

import android.webkit.JavascriptInterface;
import com.json.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.b */
/* JADX INFO: loaded from: classes12.dex */
class C14032b {

    /* JADX INFO: renamed from: b */
    private static final String f103063b = "b";

    /* JADX INFO: renamed from: a */
    private final C14057v.r f103064a;

    C14032b(C14057v.r rVar) {
        this.f103064a = rVar;
    }

    /* JADX INFO: renamed from: a */
    void m97887a(String str) {
        C14057v.r rVar = this.f103064a;
        if (rVar != null) {
            rVar.m98213c(str);
        }
    }

    /* JADX INFO: renamed from: a */
    synchronized void m97888a(String str, String str2) throws Exception {
        if (this.f103064a == null) {
            Logger.m98224e(f103063b, "!!! nativeAPI == null !!!");
            return;
        }
        Method declaredMethod = C14057v.r.class.getDeclaredMethod(str, String.class);
        if (declaredMethod.isAnnotationPresent(JavascriptInterface.class)) {
            declaredMethod.invoke(this.f103064a, str2);
            return;
        }
        throw new AccessControlException("Trying to access a private function: " + str);
    }
}
