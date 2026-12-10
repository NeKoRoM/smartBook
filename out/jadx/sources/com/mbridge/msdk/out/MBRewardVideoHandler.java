package com.mbridge.msdk.out;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.C16396b;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.p292b.C16679d;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.reward.p309b.C17049a;
import com.mbridge.msdk.video.p315bt.module.p318b.C17239a;
import com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17245g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class MBRewardVideoHandler implements BaseExtraInterfaceForHandler {
    private static final String REFACTOR_SWITCH_REWARD_VIDEO = "new_bridge_reward_video";
    private static final String TAG = "MBRewardVideoHandler";
    private String cancelText;
    private String confirmContent;
    private String confirmText;
    private String confirmTitle;
    private C17049a controller;
    private boolean isRewardPlusOpen;
    private InterfaceC17245g listener;
    private C16679d newController;
    private String placementId;
    private String unitId;
    private boolean refactorAvailable = false;
    private boolean isSetListenerNewController = false;
    private boolean isSetListenerController = false;
    private int isSilent = 2;
    private boolean isConfigAlertDialogTextController = false;
    private boolean isConfigAlertDialogTextNewController = false;

    public MBRewardVideoHandler(Context context, String str, String str2) {
        if (C16315c.m112030m().m111984c() == null && context != null) {
            C16315c.m112030m().m111982b(context);
        }
        if (context instanceof Activity) {
            C16315c.m112030m().m111973a(context);
        }
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        this.placementId = str;
        this.unitId = str2;
    }

    public MBRewardVideoHandler(String str, String str2) {
        String strM113065e = C16494ak.m113065e(str2);
        if (!TextUtils.isEmpty(strM113065e)) {
            C16494ak.m113050b(str2, strM113065e);
        }
        this.placementId = str;
        this.unitId = str2;
    }

    private void checkAndCreateController() {
        if (this.controller == null) {
            initMBRewardVideoHandler(this.placementId, this.unitId);
        }
        configController();
    }

    private void checkAndCreateNewController() {
        if (this.newController == null) {
            initMBNewRewardVideoHandler(this.placementId, this.unitId);
        }
        configNewController();
    }

    private void configController() {
        if (this.controller == null) {
            return;
        }
        if (this.isSetListenerController) {
            if (C16299b.m111872a()) {
                this.controller.m114443a(new C17239a(this.listener, this.unitId, false));
            } else {
                this.controller.m114443a(new C17239a(this.listener));
            }
            this.isSetListenerController = false;
        }
        if (this.isConfigAlertDialogTextController) {
            this.controller.m114445a(this.confirmTitle, this.confirmContent, this.confirmText, this.cancelText);
            this.isConfigAlertDialogTextController = false;
        }
        this.controller.m114441a(this.isSilent);
        this.controller.m114454c(this.isRewardPlusOpen);
    }

    private void configNewController() {
        C16679d c16679d = this.newController;
        if (c16679d == null) {
            return;
        }
        if (this.isSetListenerNewController) {
            c16679d.mo113782a(new RewardVideoListenerWrapper(this.listener));
            this.isSetListenerNewController = false;
        }
        if (this.isConfigAlertDialogTextNewController) {
            MBridgeGlobalCommon.setAlertDialogText(this.unitId, this.confirmTitle, this.confirmContent, this.confirmText, this.cancelText);
            this.isConfigAlertDialogTextNewController = false;
        }
        this.newController.m113786a(this.isSilent);
        this.newController.m113789b(this.isRewardPlusOpen);
    }

    private void initMBNewRewardVideoHandler(String str, String str2) {
        if (this.newController == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            this.newController = new C16679d(94, str, str2, false);
        }
    }

    private void initMBRewardVideoHandler(String str, String str2) {
        try {
            if (this.controller == null) {
                C17049a c17049a = new C17049a();
                this.controller = c17049a;
                c17049a.m114447a(false);
                this.controller.m114451b(str, str2);
            }
        } catch (Throwable th) {
            C16489af.m112968b(TAG, th.getMessage(), th);
        }
    }

    public void clearBitmapCache() {
        try {
            C16404b.m112516a(C16315c.m112030m().m111984c());
        } catch (Throwable th) {
            C16489af.m112967b(TAG, th.getMessage());
        }
    }

    public void clearVideoCache() {
        if (this.refactorAvailable) {
            return;
        }
        try {
            if (this.controller != null) {
                C16487ad.m112953b();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.refactorAvailable) {
            C16679d c16679d = this.newController;
            return c16679d != null ? c16679d.m113790c() : "";
        }
        C17049a c17049a = this.controller;
        return c17049a != null ? c17049a.m114455d() : "";
    }

    public String getRequestId() {
        if (this.refactorAvailable) {
            C16679d c16679d = this.newController;
            return c16679d != null ? c16679d.m113788b() : "";
        }
        C17049a c17049a = this.controller;
        return c17049a != null ? c17049a.m114440a() : "";
    }

    public boolean isReady() {
        if (this.refactorAvailable) {
            C16679d c16679d = this.newController;
            if (c16679d != null) {
                return c16679d.mo113785a(true);
            }
            return false;
        }
        C17049a c17049a = this.controller;
        if (c17049a != null) {
            return c17049a.m114456d(true);
        }
        return false;
    }

    public void load() {
        boolean zM112488a = C16396b.m112487a().m112488a(REFACTOR_SWITCH_REWARD_VIDEO);
        this.refactorAvailable = zM112488a;
        if (zM112488a) {
            checkAndCreateNewController();
            if (this.newController != null) {
                configNewController();
                this.newController.mo113784a(true, "");
                return;
            }
            return;
        }
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.m114448a(true, C16457d.m112733a().m112737a(0, 94, this.unitId, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        boolean zM112488a = C16396b.m112487a().m112488a(REFACTOR_SWITCH_REWARD_VIDEO);
        this.refactorAvailable = zM112488a;
        if (zM112488a) {
            checkAndCreateNewController();
            C16679d c16679d = this.newController;
            if (c16679d != null) {
                c16679d.mo113784a(false, "");
                return;
            }
            return;
        }
        checkAndCreateController();
        if (this.controller != null) {
            configController();
            this.controller.m114448a(false, C16457d.m112733a().m112737a(0, 94, this.unitId, true, 1));
        }
    }

    public void playVideoMute(int i3) {
        this.isSilent = i3;
        if (this.refactorAvailable) {
            C16679d c16679d = this.newController;
            if (c16679d != null) {
                c16679d.m113786a(i3);
                return;
            }
            return;
        }
        C17049a c17049a = this.controller;
        if (c17049a != null) {
            c17049a.m114441a(i3);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        this.confirmTitle = str;
        this.confirmContent = str2;
        this.confirmText = str3;
        this.cancelText = str4;
        this.isConfigAlertDialogTextController = true;
        this.isConfigAlertDialogTextNewController = true;
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C16315c.m112030m().m111977a(this.unitId, jSONObject);
    }

    public void setRewardPlus(boolean z2) {
        this.isRewardPlusOpen = z2;
    }

    public void setRewardVideoListener(InterfaceC17245g interfaceC17245g) {
        this.listener = interfaceC17245g;
        this.isSetListenerNewController = true;
        this.isSetListenerController = true;
    }

    public void show() {
        if (this.refactorAvailable) {
            checkAndCreateNewController();
            C16679d c16679d = this.newController;
            if (c16679d != null) {
                c16679d.mo113783a("", "", "");
                return;
            }
            return;
        }
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.m114444a((String) null, (String) null, (String) null, C16457d.m112733a().m112737a(0, 94, this.unitId, false, -1));
        }
    }

    public void show(String str) {
        if (this.refactorAvailable) {
            checkAndCreateNewController();
            C16679d c16679d = this.newController;
            if (c16679d != null) {
                c16679d.mo113783a("", str, "");
                return;
            }
            return;
        }
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.m114444a((String) null, str, (String) null, C16457d.m112733a().m112737a(0, 94, this.unitId, false, -1));
        }
    }

    public void show(String str, String str2) {
        if (this.refactorAvailable) {
            checkAndCreateNewController();
            C16679d c16679d = this.newController;
            if (c16679d != null) {
                c16679d.mo113783a("", str, str2);
                return;
            }
            return;
        }
        checkAndCreateController();
        if (this.controller != null) {
            this.controller.m114444a((String) null, str, str2, C16457d.m112733a().m112737a(0, 94, this.unitId, false, -1));
        }
    }
}
