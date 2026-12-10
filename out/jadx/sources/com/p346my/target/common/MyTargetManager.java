package com.p346my.target.common;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.p346my.target.AbstractC17733c0;
import com.p346my.target.AbstractC17738c5;
import com.p346my.target.AbstractC17826h6;
import com.p346my.target.AbstractC17864ja;
import com.p346my.target.AbstractC17889l1;
import com.p346my.target.C18003r1;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes14.dex */
public final class MyTargetManager {
    private static final AtomicBoolean INITIALIZED = new AtomicBoolean();

    @NonNull
    private static volatile MyTargetConfig myTargetConfig = new MyTargetConfig.Builder().build();

    private MyTargetManager() {
    }

    @NonNull
    @WorkerThread
    public static String getBidderToken(@NonNull Context context) {
        return C18003r1.m117713b().m117717a(myTargetConfig, MyTargetPrivacy.currentPrivacy(), context);
    }

    @NonNull
    public static MyTargetConfig getSdkConfig() {
        return myTargetConfig;
    }

    @AnyThread
    public static void initSdk(@NonNull Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            AbstractC17864ja.m117090c("MyTarget cannot be initialized due to a null application context");
        } else if (INITIALIZED.compareAndSet(false, true)) {
            AbstractC17864ja.m117090c("MyTarget initialization");
            AbstractC17733c0.m116550b(new Runnable() { // from class: com.my.target.common.b
                @Override // java.lang.Runnable
                public final void run() {
                    MyTargetManager.lambda$initSdk$0(applicationContext);
                }
            });
        }
    }

    public static boolean isSdkInitialized() {
        return INITIALIZED.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initSdk$0(Context context) {
        AbstractC17889l1.m117205a(context);
        AbstractC17738c5.m116592c(context);
        C18003r1.m117713b().m117719a(myTargetConfig, context);
        AbstractC17826h6.m116927a(context);
        AbstractC17733c0.m116549b();
    }

    public static void setDebugMode(boolean z2) {
        AbstractC17864ja.f128336a = z2;
        if (z2) {
            AbstractC17864ja.m117087a("Debug mode enabled");
        }
    }

    public static void setSdkConfig(@NonNull MyTargetConfig myTargetConfig2) {
        myTargetConfig = myTargetConfig2;
    }
}
