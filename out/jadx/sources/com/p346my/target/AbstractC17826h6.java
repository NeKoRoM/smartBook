package com.p346my.target;

import android.app.Application;
import android.content.Context;
import com.p346my.tracker.MyTracker;

/* JADX INFO: renamed from: com.my.target.h6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17826h6 {

    /* JADX INFO: renamed from: a */
    public static boolean f128196a;

    /* JADX INFO: renamed from: a */
    public static void m116927a(Context context) {
        if (f128196a) {
            return;
        }
        try {
            String str = (String) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get("com.my.target.myTrackerSdkKey");
            if (str != null) {
                MyTracker.initTracker(str, (Application) context.getApplicationContext());
            } else {
                AbstractC17864ja.m117087a("MyTrackerUtils: myTracker SDK key is not provided");
            }
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("MyTrackerUtils: Unable to initialize myTracker - " + th.getMessage());
        }
        f128196a = true;
    }
}
