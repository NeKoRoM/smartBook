package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.AlY;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6800tN;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.YoT;
import com.bytedance.sdk.openadsdk.core.act.YFl;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.p178lG.C6854Sg;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.Cfr;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    private static void YFl(Context context) {
        C6800tN.YFl(context).YFl(CommonUrlParts.UUID, C6958Ne.YFl());
    }

    public static void initAPM() {
        if (AlY.YFl()) {
            return;
        }
        try {
            String strAlY = NjR.m58904Sg().AlY();
            if (TextUtils.isEmpty(strAlY)) {
                return;
            }
            ApmHelper.initApm(C6707lG.YFl(), new PAGConfig.Builder().appId(strAlY).build());
        } catch (Exception unused) {
        }
    }

    public static void initAnimationScale(Context context) {
        try {
            float f3 = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            animationScale = f3;
            if (f3 <= 0.0f) {
                animationScale = 1.0f;
            }
        } catch (Throwable unused) {
            animationScale = 1.0f;
        }
    }

    public static void initMemoryData() {
        C6707lG.AlY();
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("ttopenadsdk", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_file", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_privacy", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_app_id", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("sp_global_icon_id", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(C6854Sg.YFl, "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tpl_fetch_model", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sp", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_event_net_ad", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_event_net_state", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_event_net_trail", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_event_db_ad", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_event_db_state", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("tt_sdk_event_db_trail", "a", 0);
    }

    public static void maybeAsyncInitTask(final Context context) {
        YFl.YFl(context);
        Cfr.YFl();
        C6957GS.YFl(context);
        YFl(context);
        C6707lG.m59193wN();
        String strYFl = YoT.YFl(context);
        C6637tN.m58944Sg(strYFl);
        com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(strYFl, true);
        C5991Sg.YFl();
        com.bytedance.sdk.openadsdk.core.p161GA.p163tN.YFl.YFl().m58892Sg();
        initAnimationScale(context);
        pDU.m59522Sg().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGInitHelper.1
            @Override // java.lang.Runnable
            public void run() {
                C6897tN.YFl();
                C6897tN.YFl("android_act", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGInitHelper.1.1
                    @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                    public InterfaceC6895tN getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("act", YFl.m59079Sg(context));
                            jSONObject.put("api_available", YFl.m59078Sg());
                            jSONObject.put("act_signals_callback_available", YFl.m59081tN());
                            jSONObject.put("act_event", YFl.YFl());
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.YoT.YFl("AsyncInitTask", "run: ", th);
                        }
                        return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("android_act").m59842Sg(jSONObject.toString());
                    }
                });
            }
        }, 10000L);
    }
}
