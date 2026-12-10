package com.bykv.p040vk.openvk.preload.geckox.logger;

import android.util.Log;
import com.bykv.p040vk.openvk.preload.geckox.p070c.C5609b;

/* JADX INFO: loaded from: classes13.dex */
class DefaultLogger implements Logger {
    DefaultLogger() {
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.logger.Logger
    /* JADX INFO: renamed from: d */
    public void mo56083d(String str, Object... objArr) {
        if (objArr == null) {
            Log.d(str, "null");
        } else {
            try {
                Log.d(str, C5609b.m56051a().f62767a.m55954a(objArr));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.logger.Logger
    /* JADX INFO: renamed from: e */
    public void mo56084e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.logger.Logger
    /* JADX INFO: renamed from: w */
    public void mo56085w(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        Log.w(str, str2);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.logger.Logger
    /* JADX INFO: renamed from: w */
    public void mo56086w(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }
}
