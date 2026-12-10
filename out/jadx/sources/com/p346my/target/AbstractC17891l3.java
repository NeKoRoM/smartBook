package com.p346my.target;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: renamed from: com.my.target.l3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC17891l3 {
    /* JADX INFO: renamed from: a */
    public static boolean m117208a(Intent intent, Context context) {
        return m117211a(null, null, intent, null, context);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117209a(String str, Context context) {
        return m117211a(str, null, null, null, context);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117210a(String str, String str2, Context context) {
        return m117211a(str, str2, null, null, context);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117211a(String str, String str2, Intent intent, Bundle bundle, Context context) {
        if (intent == null) {
            try {
                intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("IntentUtils: Unable to open link - " + th.getMessage());
                return false;
            }
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(DriveFile.MODE_READ_ONLY);
        }
        if (str2 != null) {
            intent.setPackage(str2);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117212a(String str, String str2, Bundle bundle, Context context) {
        return m117211a(str, str2, null, bundle, context);
    }
}
