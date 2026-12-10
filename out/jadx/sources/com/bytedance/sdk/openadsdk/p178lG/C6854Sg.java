package com.bytedance.sdk.openadsdk.p178lG;

import android.content.Context;
import android.location.Address;
import android.text.TextUtils;
import com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT;
import com.bytedance.sdk.openadsdk.multipro.AlY.YFl;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.lG.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6854Sg implements InterfaceC5920Sg {
    public static String YFl = "sp_multi_ttadnet_config";

    /* JADX INFO: renamed from: Sg */
    private final Context f67159Sg;

    public C6854Sg(Context context) {
        this.f67159Sg = context;
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    public int AlY() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    /* JADX INFO: renamed from: Sg */
    public String mo56739Sg() {
        return "pangle_sdk";
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    public int YFl() {
        return Integer.parseInt("1371");
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    public Address YFl(Context context) {
        return null;
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    public String YFl(Context context, String str, String str2) {
        return YFl.m59807Sg(YFl, str, str2);
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    public void YFl(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        YFl.YFl(YFl, entry.getKey(), (Integer) value);
                    } else if (value instanceof Long) {
                        YFl.YFl(YFl, entry.getKey(), (Long) value);
                    } else if (value instanceof Float) {
                        YFl.YFl(YFl, entry.getKey(), (Float) value);
                    } else if (value instanceof Boolean) {
                        YFl.YFl(YFl, entry.getKey(), (Boolean) value);
                    } else if (value instanceof String) {
                        YFl.YFl(YFl, entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    /* JADX INFO: renamed from: tN */
    public String mo56740tN() {
        return "android";
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    /* JADX INFO: renamed from: vc */
    public String[] mo56741vc() {
        String[] strArr = {"tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com", "tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com"};
        String strMo59666mB = C6707lG.AlY().mo59666mB();
        if (!TextUtils.isEmpty(strMo59666mB)) {
            return ("SG".equals(strMo59666mB) || "CN".equals(strMo59666mB)) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
        }
        int iRkt = Sco.rkt();
        return (iRkt == 2 || iRkt == 1) ? new String[]{"tnc16-alisg.isnssdk.com", "tnc16-alisg.byteoversea.com", "tnc16-useast1a.isnssdk.com", "tnc16-useast1a.byteoversea.com"} : strArr;
    }

    @Override // com.bytedance.sdk.component.DSW.p112tN.InterfaceC5920Sg
    /* JADX INFO: renamed from: wN */
    public String mo56742wN() {
        return YoT.YFl(this.f67159Sg);
    }
}
