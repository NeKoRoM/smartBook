package com.p346my.target.common;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.p346my.target.C17779ea;
import com.p346my.target.C18003r1;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MyTargetUtils {
    private MyTargetUtils() {
    }

    @NonNull
    @WorkerThread
    public static Map<String, String> collectInfo(@NonNull Context context) {
        return C18003r1.m117713b().m117718a(MyTargetManager.getSdkConfig(), MyTargetPrivacy.currentPrivacy(), null, context);
    }

    public static void sendStat(@NonNull String str, @NonNull Context context) {
        C17779ea.m116731c(str, context);
    }
}
