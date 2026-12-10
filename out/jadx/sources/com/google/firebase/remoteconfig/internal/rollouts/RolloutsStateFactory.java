package com.google.firebase.remoteconfig.internal.rollouts;

import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutAssignment;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class RolloutsStateFactory {

    /* JADX INFO: renamed from: a */
    ConfigCacheClient f92048a;

    /* JADX INFO: renamed from: b */
    ConfigCacheClient f92049b;

    RolloutsStateFactory(ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2) {
        this.f92048a = configCacheClient;
        this.f92049b = configCacheClient2;
    }

    /* JADX INFO: renamed from: a */
    public static RolloutsStateFactory m86632a(ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2) {
        return new RolloutsStateFactory(configCacheClient, configCacheClient2);
    }

    /* JADX INFO: renamed from: c */
    private String m86633c(String str) {
        String strM86634d = m86634d(this.f92048a, str);
        if (strM86634d != null) {
            return strM86634d;
        }
        String strM86634d2 = m86634d(this.f92049b, str);
        return strM86634d2 != null ? strM86634d2 : "";
    }

    /* JADX INFO: renamed from: d */
    private static String m86634d(ConfigCacheClient configCacheClient, String str) {
        ConfigContainer configContainerM86474f = configCacheClient.m86474f();
        if (configContainerM86474f == null) {
            return null;
        }
        try {
            return configContainerM86474f.m86486g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    RolloutsState m86635b(ConfigContainer configContainer) throws FirebaseRemoteConfigClientException {
        JSONArray jSONArrayM86489j = configContainer.m86489j();
        long jM86490k = configContainer.m86490k();
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < jSONArrayM86489j.length(); i3++) {
            try {
                JSONObject jSONObject = jSONArrayM86489j.getJSONObject(i3);
                String string = jSONObject.getString("rolloutId");
                JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string, jSONArray));
                }
                String strOptString = jSONArray.optString(0, "");
                hashSet.add(RolloutAssignment.m86657a().mo86653d(string).mo86655f(jSONObject.getString("variantId")).mo86651b(strOptString).mo86652c(m86633c(strOptString)).mo86654e(jM86490k).mo86650a());
            } catch (JSONException e3) {
                throw new FirebaseRemoteConfigClientException("Exception parsing rollouts metadata to create RolloutsState.", e3);
            }
        }
        return RolloutsState.m86658a(hashSet);
    }
}
