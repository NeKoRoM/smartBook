package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class wXo implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene YFl;

    public wXo(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.YFl = cryptDataScene;
    }

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i3) {
        C6626Ne.YFl(1, this.YFl, i3);
        return com.bytedance.sdk.component.utils.YFl.YFl(jSONObject);
    }
}
