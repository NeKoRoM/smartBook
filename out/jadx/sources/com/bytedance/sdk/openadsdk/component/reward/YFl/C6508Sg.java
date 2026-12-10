package com.bytedance.sdk.openadsdk.component.reward.YFl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C6679bZ;
import com.bytedance.sdk.openadsdk.core.model.C6719qO;
import com.bytedance.sdk.openadsdk.core.p161GA.AlY.InterfaceC6596Sg;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.google.android.gms.drive.DriveFile;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.YFl.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C6508Sg {
    private static final SparseArray<WeakReference<com.bytedance.sdk.openadsdk.core.model.Wwa>> YFl = new SparseArray<>();

    public static com.bytedance.sdk.openadsdk.core.model.Wwa YFl(Intent intent, Bundle bundle, InterfaceC6596Sg interfaceC6596Sg) {
        com.bytedance.sdk.openadsdk.core.model.Wwa c6719qO = null;
        if (!C6863Sg.m59812tN()) {
            com.bytedance.sdk.openadsdk.core.model.YFl yFlDSW = C6679bZ.YFl().DSW();
            c6719qO = yFlDSW != null ? new C6719qO(yFlDSW) : null;
            if (interfaceC6596Sg != null) {
                interfaceC6596Sg.YFl(bundle);
            }
            C6679bZ.YFl().m59086vc();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    c6719qO = new C6719qO(com.bytedance.sdk.openadsdk.core.model.YFl.m59401Sg(new JSONObject(stringExtra)));
                }
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFDM", "", e3);
            }
        }
        if (bundle != null) {
            try {
                WeakReference<com.bytedance.sdk.openadsdk.core.model.Wwa> weakReference = YFl.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    c6719qO = weakReference.get();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFDM", "", th);
            }
        }
        if (c6719qO != null) {
            c6719qO.YFl(c6719qO.mo59322lG(), 7);
        }
        return c6719qO;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    public static void YFl(Intent intent, Activity activity, boolean z2, com.bytedance.sdk.openadsdk.core.model.YFl yFl, String str) {
        int rotation;
        JSONObject jSONObjectYoT;
        if (activity != null) {
            try {
                rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFDM", "", e3);
                rotation = 0;
            }
            intent.putExtra("orientation_angle", rotation);
            intent.putExtra("video_is_cached", z2);
            if (C6863Sg.m59812tN()) {
                C6679bZ.YFl().m59086vc();
                C6679bZ.YFl().YFl(yFl);
                return;
            }
            jSONObjectYoT = yFl.YoT();
            if (jSONObjectYoT == null) {
                com.bytedance.sdk.component.utils.YoT.m57490Sg("toJsonObj return null");
            } else {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_AD_INFO, jSONObjectYoT.toString());
                intent.putExtra("multi_process_listener_key", str);
            }
        }
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        rotation = 0;
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("video_is_cached", z2);
        if (C6863Sg.m59812tN()) {
            C6679bZ.YFl().m59086vc();
            C6679bZ.YFl().YFl(yFl);
            return;
        }
        jSONObjectYoT = yFl.YoT();
        if (jSONObjectYoT == null) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg("toJsonObj return null");
        } else {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_AD_INFO, jSONObjectYoT.toString());
            intent.putExtra("multi_process_listener_key", str);
        }
    }

    public static void YFl(Intent intent, YFl yFl) {
        if (intent == null) {
            return;
        }
        yFl.VOe.m58490tN(intent.getBooleanExtra("video_is_cached", false));
        yFl.fIu = intent.getStringExtra("multi_process_listener_key");
        yFl.f65833tQ = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void YFl(Bundle bundle, YFl yFl) {
        if (bundle == null) {
            return;
        }
        yFl.fIu = bundle.getString("multi_process_listener_key");
        yFl.VOe.m58490tN(bundle.getBoolean("video_is_cached", false));
        yFl.f65820iY = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            yFl.VOe.YFl(bundle.getLong("video_current", 0L));
        }
        yFl.YFl(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void YFl(YFl yFl, Intent intent, Bundle bundle) {
        YFl(intent, yFl);
        YFl(bundle, yFl);
    }

    public static void YFl(YFl yFl, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.Wwa wwa = yFl.f65809Sg;
            YFl.append(wwa.hashCode(), new WeakReference<>(wwa));
            bundle.putInt("meta_tmp", wwa.hashCode());
            bundle.putString("multi_process_listener_key", yFl.fIu);
            bundle.putBoolean("video_is_cached", yFl.VOe.m58481bZ());
            bundle.putLong("video_current", yFl.VOe.DSW());
            bundle.putBoolean("is_mute", yFl.f65820iY);
            bundle.putBoolean("has_show_skip_btn", yFl.f65821ib);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }
}
