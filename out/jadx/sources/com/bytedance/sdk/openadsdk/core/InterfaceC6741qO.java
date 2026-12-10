package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.AlY.C6249wN;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.C6712Sg;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qO */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC6741qO<T> {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qO$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    public interface Sg {
        void YFl(int i3, String str);

        void YFl(aIu.C6673Sg c6673Sg);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qO$YFl */
    /* JADX INFO: loaded from: classes3.dex */
    public interface YFl {
        void YFl(int i3, String str);

        void YFl(com.bytedance.sdk.openadsdk.core.model.YFl yFl, C6712Sg c6712Sg);
    }

    com.bytedance.sdk.component.adexpress.YFl.p118tN.YFl YFl();

    C6249wN YFl(JSONObject jSONObject);

    C6249wN YFl(JSONObject jSONObject, String str, boolean z2);

    void YFl(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.aIu aiu, int i3, YFl yFl);

    void YFl(String str);

    void YFl(String str, List<FilterWord> list, String str2, String str3, String str4);

    void YFl(JSONObject jSONObject, Sg sg);

    void YFl(JSONObject jSONObject, String str);
}
