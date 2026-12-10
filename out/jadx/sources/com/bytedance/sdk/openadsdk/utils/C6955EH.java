package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.os.Build;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.EH */
/* JADX INFO: loaded from: classes4.dex */
public class C6955EH {
    /* JADX INFO: renamed from: Sg */
    private static List<String> m60075Sg() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[Catch: all -> 0x00b0, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:35:0x0089, B:38:0x0091), top: B:46:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x0091, please report this as an issue */
    public static void YFl() {
        int i3;
        Context contextYFl = C6707lG.YFl();
        if (contextYFl != null && com.bytedance.sdk.component.utils.YoT.AlY()) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "The pangolin sdk access, the environment is debug, the initial configuration detection starts");
            String packageName = contextYFl.getPackageName();
            int i4 = contextYFl.getApplicationInfo().targetSdkVersion;
            boolean z2 = true;
            try {
                String[] strArr = contextYFl.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr == null || strArr.length <= 0) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "The uses-permission configuration in AndroidManifest.xml is missing, please refer to the access documentation");
                } else {
                    List<String> listM60075Sg = m60075Sg();
                    for (String str : strArr) {
                        if (str != null) {
                            listM60075Sg.remove(str);
                        }
                    }
                    if (listM60075Sg.isEmpty()) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "AndroidManifest.xml permissions configuration is normal");
                    } else {
                        Iterator<String> it = listM60075Sg.iterator();
                        while (it.hasNext()) {
                            try {
                                com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "    May be missing permissions：" + it.next() + "，Please refer to the access documentation");
                                z2 = false;
                            } catch (Throwable th) {
                                th = th;
                                z2 = false;
                                com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "The usage-permission configuration error in AndroidManifest.xml, please refer to the access documentation", th);
                                i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 23) {
                                    com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "No adaptation required for dynamic permissions：target=" + i4 + "&phone=" + i3 + ", require=23");
                                } else {
                                    com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "No adaptation required for dynamic permissions：target=" + i4 + "&phone=" + i3 + ", require=23");
                                }
                                if (!z2) {
                                    com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "You have not configured permission, please refer to the access documentation, otherwise it will affect the conversion");
                                }
                                com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "End of pangolin sdk initial configuration test");
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 23 || i4 < 23) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "No adaptation required for dynamic permissions：target=" + i4 + "&phone=" + i3 + ", require=23");
                }
            } catch (Throwable th3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "The dynamic permission is abnormal. Please check and read the access document in detail： ", th3);
            }
            if (!z2) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "You have not configured permission, please refer to the access documentation, otherwise it will affect the conversion");
            }
            com.bytedance.sdk.component.utils.YoT.YFl("TTAdSdk-InitChecker", "End of pangolin sdk initial configuration test");
        }
    }
}
