package com.mbridge.msdk.newreward.function.command.receiver.tagreceiver;

import android.text.TextUtils;
import com.mbridge.apt_anotation.ReceiverAction;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b;
import com.mbridge.msdk.newreward.function.common.MBridgeSharedPreferenceModel;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
@ReceiverAction(m111215id = "SharePreReceiver", type = InterfaceC16737b.class)
public class SharePreReceiver implements InterfaceC16737b {
    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16737b
    /* JADX INFO: renamed from: a */
    public final void mo114062a(Object obj) throws Throwable {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (2 != (map.get("resource_type") instanceof Integer ? ((Integer) map.get("resource_type")).intValue() : -1)) {
                return;
            }
            String str = map.get("metrics_config_path") instanceof String ? (String) map.get("metrics_config_path") : "";
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str)) {
                return;
            }
            try {
                String strM114218a = C16787c.m114218a(new File(str));
                if (TextUtils.isEmpty(strM114218a)) {
                    return;
                }
                MBridgeSharedPreferenceModel.getInstance().putString(MBridgeConstans.SP_DYNAMIC_METRICS_REPORT, strM114218a);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
    }
}
