package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.Logger;

/* JADX INFO: loaded from: classes9.dex */
public class PackageManagerHelper {

    /* JADX INFO: renamed from: a */
    private static final String f49336a = Logger.m41906i("PackageManagerHelper");

    /* JADX INFO: renamed from: a */
    private static int m42479a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m42480b(int i3, boolean z2) {
        if (i3 == 0) {
            return z2;
        }
        return i3 == 1;
    }

    /* JADX INFO: renamed from: c */
    public static void m42481c(Context context, Class cls, boolean z2) {
        try {
            if (z2 == m42480b(m42479a(context, cls.getName()), false)) {
                Logger.m41904e().mo41907a(f49336a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z2 ? 1 : 2, 1);
            Logger loggerM41904e = Logger.m41904e();
            String str = f49336a;
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" ");
            sb.append(z2 ? "enabled" : "disabled");
            loggerM41904e.mo41907a(str, sb.toString());
        } catch (Exception e3) {
            Logger loggerM41904e2 = Logger.m41904e();
            String str2 = f49336a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            sb2.append(z2 ? "enabled" : "disabled");
            loggerM41904e2.mo41908b(str2, sb2.toString(), e3);
        }
    }
}
