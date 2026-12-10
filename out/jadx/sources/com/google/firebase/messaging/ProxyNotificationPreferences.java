package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.privacysandbox.ads.adservices.adid.ExecutorC3173e;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes2.dex */
final class ProxyNotificationPreferences {
    /* JADX INFO: renamed from: b */
    private static SharedPreferences m85445b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    /* JADX INFO: renamed from: c */
    static boolean m85446c(Context context) {
        return m85445b(context).getBoolean("proxy_notification_initialized", false);
    }

    /* JADX INFO: renamed from: d */
    static boolean m85447d(SharedPreferences sharedPreferences, boolean z2) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z2;
    }

    /* JADX INFO: renamed from: f */
    static void m85449f(Context context, boolean z2) {
        SharedPreferences.Editor editorEdit = m85445b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z2);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: g */
    static void m85450g(final Context context, GmsRpc gmsRpc, final boolean z2) {
        if (PlatformVersion.isAtLeastQ() && !m85447d(m85445b(context), z2)) {
            gmsRpc.m85360k(z2).addOnSuccessListener(new ExecutorC3173e(), new OnSuccessListener() { // from class: com.google.firebase.messaging.a0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    ProxyNotificationPreferences.m85451h(context, z2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h */
    public static void m85451h(Context context, boolean z2) {
        SharedPreferences.Editor editorEdit = m85445b(context).edit();
        editorEdit.putBoolean("proxy_retention", z2);
        editorEdit.apply();
    }
}
