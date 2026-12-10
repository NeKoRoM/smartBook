package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes11.dex */
public class AlY {
    private static volatile int AlY = 0;

    /* JADX INFO: renamed from: Sg */
    private static volatile String f66950Sg = "";
    private static volatile String YFl = "";

    /* JADX INFO: renamed from: tN */
    private static String f66951tN;

    public static String AlY() {
        if (TextUtils.isEmpty(f66951tN)) {
            f66951tN = C6707lG.YFl().getPackageManager().getInstallerPackageName(Sco.m60132wN());
        }
        if (f66951tN == null) {
            f66951tN = "";
        }
        return f66951tN;
    }

    /* JADX INFO: renamed from: Sg */
    public static String m59611Sg() {
        if (AlY != 0) {
            return YFl;
        }
        YFl();
        return YFl;
    }

    public static void YFl() {
        try {
            AppSet.getClient(C6707lG.YFl()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                @Keep
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = AlY.YFl = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = AlY.f66950Sg = appSetIdInfo.getId();
                    int unused3 = AlY.AlY = 1;
                }
            });
        } catch (Throwable unused) {
            AlY = 2;
        }
    }

    /* JADX INFO: renamed from: tN */
    public static String m59613tN() {
        if (AlY != 0) {
            return f66950Sg;
        }
        YFl();
        return f66950Sg;
    }
}
