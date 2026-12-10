package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.pe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4830pe extends AbstractC4313e4 {

    /* JADX INFO: renamed from: e */
    private static final String[] f57368e = {AbstractC16378b.JSON_KEY_ADS, "settings", "auto_init_adapters", "test_mode_idfas", "test_mode_auto_init_adapters", "ad_unit_signal_providers"};

    /* JADX INFO: renamed from: f */
    private static final String[] f57369f = {AbstractC16378b.JSON_KEY_ADS, "settings", "signal_providers", "ad_unit_signal_providers"};

    /* JADX INFO: renamed from: a */
    public static String m50673a(C5018j c5018j) {
        return AbstractC4313e4.m47458a((String) c5018j.m52027a(AbstractC5166ue.f59575G6), "1.0/mediate", c5018j);
    }

    /* JADX INFO: renamed from: b */
    public static String m50674b(C5018j c5018j) {
        return AbstractC4313e4.m47458a((String) c5018j.m52027a(AbstractC5166ue.f59573F6), "1.0/mediate", c5018j);
    }

    /* JADX INFO: renamed from: d */
    public static void m50675d(JSONObject jSONObject, C5018j c5018j) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers")) {
            C4368fm.m48052a(jSONObject, c5018j);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m50676e(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject.length() == 0) {
            return;
        }
        if (!JsonUtils.valueExists(jSONObject, "auto_init_adapters") && !JsonUtils.valueExists(jSONObject, "test_mode_auto_init_adapters")) {
            c5018j.m52051c(C5171uj.f59638G);
            return;
        }
        JSONObject jSONObjectShallowCopy = JsonUtils.shallowCopy(jSONObject);
        JsonUtils.removeObjectsForKeys(jSONObjectShallowCopy, f57369f);
        c5018j.m52047b(C5171uj.f59638G, jSONObjectShallowCopy.toString());
    }

    /* JADX INFO: renamed from: f */
    public static void m50677f(JSONObject jSONObject, C5018j c5018j) {
        if (JsonUtils.valueExists(jSONObject, "signal_providers")) {
            JSONObject jSONObjectShallowCopy = JsonUtils.shallowCopy(jSONObject);
            JsonUtils.removeObjectsForKeys(jSONObjectShallowCopy, f57368e);
            c5018j.m52047b(C5171uj.f59637F, jSONObjectShallowCopy.toString());
            C4368fm.m48051a(jSONObjectShallowCopy);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m50678g(JSONObject jSONObject, C5018j c5018j) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers") && JsonUtils.valueExists(jSONObject, "signal_providers")) {
            try {
                HashSet hashSet = new HashSet();
                JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    hashSet.add(JsonUtils.getString(jSONArray.getJSONObject(i3), "name", null));
                }
                HashSet hashSet2 = new HashSet();
                JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
                Iterator it = JsonUtils.toList(jSONObject2.names()).iterator();
                while (it.hasNext()) {
                    hashSet2.addAll(JsonUtils.getList(jSONObject2, (String) it.next(), null));
                }
                if (hashSet.equals(hashSet2)) {
                    return;
                }
                Set differenceSet = CollectionUtils.getDifferenceSet(hashSet, hashSet2);
                C5030n.m52223h("MediationConnectionUtils", "\"signal_providers\" contains extra network(s): " + differenceSet);
                Set differenceSet2 = CollectionUtils.getDifferenceSet(hashSet2, hashSet);
                C5030n.m52223h("MediationConnectionUtils", "\"ad_unit_signal_providers\" contains extra network(s): " + differenceSet2);
                c5018j.m51997D().m49510a(C4540ka.f55762c0, "signalProvidersMismatch", (Map) CollectionUtils.hashMap("details", "extraSignalProviderNetworks=" + differenceSet + ",extraAdUnitSignalProviderNetworks=" + differenceSet2));
                AbstractC4822p6.m50636a("Networks within \"signal_providers\" and \"ad_unit_signal_providers\" do not match.", new Object[0]);
            } catch (JSONException e3) {
                C5030n.m52220c("MediationConnectionUtils", "Failed to parse JSON", e3);
                c5018j.m51997D().m49517a("MediationConnectionUtils", "verifyBidderNetworksMatchFromJson", e3);
                AbstractC4822p6.m50638a((Throwable) e3, "Failed to parse JSON in verifyBidderNetworksMatchFromJson", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m50679h(C5018j c5018j) {
        return AbstractC4313e4.m47458a((String) c5018j.m52027a(AbstractC5166ue.f59575G6), "1.0/mediate_debug", c5018j);
    }

    /* JADX INFO: renamed from: i */
    public static String m50680i(C5018j c5018j) {
        return AbstractC4313e4.m47458a((String) c5018j.m52027a(AbstractC5166ue.f59573F6), "1.0/mediate_debug", c5018j);
    }
}
