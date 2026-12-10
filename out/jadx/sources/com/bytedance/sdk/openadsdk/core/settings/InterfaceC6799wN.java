package com.bytedance.sdk.openadsdk.core.settings;

import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.wN */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6799wN {
    public static final Sg<JSONObject> YFl = new Sg<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.wN.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public JSONObject mo59700Sg(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("ISettingsDataRepository", "", e3);
                return null;
            }
        }
    };

    /* JADX INFO: renamed from: Sg */
    public static final Sg<Set<String>> f67019Sg = new Sg<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.wN.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN.Sg
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public Set<String> mo59700Sg(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    hashSet.add(jSONArray.getString(i3));
                }
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("ISettingsDataRepository", "", e3);
            }
            return hashSet;
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.wN$Sg */
    /* JADX INFO: loaded from: classes5.dex */
    public interface Sg<T> {
        /* JADX INFO: renamed from: Sg */
        T mo59700Sg(String str);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.wN$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    public interface YFl {
        YFl YFl(String str);

        YFl YFl(String str, float f3);

        YFl YFl(String str, int i3);

        YFl YFl(String str, long j3);

        YFl YFl(String str, String str2);

        YFl YFl(String str, boolean z2);

        void YFl();
    }

    void YFl(JSONObject jSONObject);
}
