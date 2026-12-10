package com.mbridge.msdk.video.signal.p338a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16511i;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.o */
/* JADX INFO: loaded from: classes14.dex */
public final class C17401o extends C17402p {

    /* JADX INFO: renamed from: a */
    private Activity f126729a;

    /* JADX INFO: renamed from: b */
    private MBridgeContainerView f126730b;

    public C17401o(Activity activity, MBridgeContainerView mBridgeContainerView) {
        this.f126729a = activity;
        this.f126730b = mBridgeContainerView;
    }

    /* JADX INFO: renamed from: a */
    private String m115597a(List<CampaignEx> list, String str, String str2, JSONObject jSONObject) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            Object camplistToJson = CampaignEx.parseCamplistToJson(list);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("campaignList", camplistToJson);
            try {
                jSONObject2.put(C14170v8.h.f104137G, new C16511i(C16315c.m112030m().m111984c()).mo113126a());
                jSONObject2.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                jSONObject2.put("sdk_info", str2);
                jSONObject2.put("unitSetting", jSONObject);
                if (C16181h.m111482a() != null) {
                    String strM111500g = C16181h.m111482a().m111500g(C16315c.m112030m().m111997k());
                    if (!TextUtils.isEmpty(strM111500g)) {
                        JSONObject jSONObject3 = new JSONObject(strM111500g);
                        try {
                            Context contextM111984c = C16315c.m112030m().m111984c();
                            String string = C16497an.m113093a(contextM111984c, "MBridge_ConfirmTitle" + str, "").toString();
                            String string2 = C16497an.m113093a(contextM111984c, "MBridge_ConfirmContent" + str, "").toString();
                            String string3 = C16497an.m113093a(contextM111984c, "MBridge_CancelText" + str, "").toString();
                            String string4 = C16497an.m113093a(contextM111984c, "MBridge_ConfirmText" + str, "").toString();
                            if (!TextUtils.isEmpty(string)) {
                                jSONObject3.put("confirm_title", string);
                            }
                            if (!TextUtils.isEmpty(string2)) {
                                jSONObject3.put("confirm_description", string2);
                            }
                            if (!TextUtils.isEmpty(string3)) {
                                jSONObject3.put("confirm_t", string3);
                            }
                            if (!TextUtils.isEmpty(string4)) {
                                jSONObject3.put("confirm_c_play", string4);
                            }
                            if (!TextUtils.isEmpty(string4)) {
                                jSONObject3.put("confirm_c_rv", string4);
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        String strM111493c = C16181h.m111482a().m111493c(str);
                        if (!TextUtils.isEmpty(strM111493c)) {
                            jSONObject3.put("ivreward", new JSONObject(strM111493c));
                        }
                        jSONObject2.put("appSetting", jSONObject3);
                    }
                }
                return jSONObject2.toString();
            } catch (JSONException e4) {
                throw new RuntimeException(e4);
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17393g, com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: a */
    public final String mo115564a() {
        if (this.f126730b == null) {
            super.mo115564a();
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f126730b.getCampaign());
                String unitID = this.f126730b.getUnitID();
                C17519c c17519cM115785a = C17518b.m115780a() == null ? null : C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), unitID);
                JSONObject jSONObject = new JSONObject();
                if (c17519cM115785a != null) {
                    jSONObject = c17519cM115785a.m115815E();
                }
                C16489af.m112964a("JSRewardVideoV1", "getEndScreenInfo success campaign = " + this.f126730b.getCampaign());
                return m115597a(arrayList, unitID, "MAL_16.8.61,3.0.1", jSONObject);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return super.mo115564a();
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17393g, com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: a */
    public final void mo115565a(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.mo115565a(str);
        try {
            if (this.f126729a == null || TextUtils.isEmpty(str) || !str.equals("click") || (mBridgeContainerView = this.f126730b) == null) {
                return;
            }
            mBridgeContainerView.triggerCloseBtn(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17393g, com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: b */
    public final void mo115566b(String str) {
        super.mo115566b(str);
        try {
            if (this.f126729a != null && !TextUtils.isEmpty(str)) {
                if (str.equals(C14170v8.h.f104129C)) {
                    this.f126729a.setRequestedOrientation(0);
                } else if (str.equals(C14170v8.h.f104131D)) {
                    this.f126729a.setRequestedOrientation(1);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17393g, com.mbridge.msdk.video.signal.InterfaceC17506i
    /* JADX INFO: renamed from: c */
    public final void mo115567c(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.mo115567c(str);
        try {
            if (this.f126729a == null || TextUtils.isEmpty(str) || (mBridgeContainerView = this.f126730b) == null) {
                return;
            }
            mBridgeContainerView.handlerPlayableException(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17393g, com.mbridge.msdk.video.signal.InterfaceC17505h
    public final void notifyCloseBtn(int i3) {
        super.notifyCloseBtn(i3);
        MBridgeContainerView mBridgeContainerView = this.f126730b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.notifyCloseBtn(i3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.C17393g, com.mbridge.msdk.video.signal.InterfaceC17505h
    public final void toggleCloseBtn(int i3) {
        super.toggleCloseBtn(i3);
        MBridgeContainerView mBridgeContainerView = this.f126730b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.toggleCloseBtn(i3);
        }
    }
}
