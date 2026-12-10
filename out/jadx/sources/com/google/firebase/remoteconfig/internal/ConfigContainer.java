package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class ConfigContainer {

    /* JADX INFO: renamed from: h */
    private static final Date f91913h = new Date(0);

    /* JADX INFO: renamed from: a */
    private JSONObject f91914a;

    /* JADX INFO: renamed from: b */
    private JSONObject f91915b;

    /* JADX INFO: renamed from: c */
    private Date f91916c;

    /* JADX INFO: renamed from: d */
    private JSONArray f91917d;

    /* JADX INFO: renamed from: e */
    private JSONObject f91918e;

    /* JADX INFO: renamed from: f */
    private long f91919f;

    /* JADX INFO: renamed from: g */
    private JSONArray f91920g;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private JSONObject f91921a;

        /* JADX INFO: renamed from: b */
        private Date f91922b;

        /* JADX INFO: renamed from: c */
        private JSONArray f91923c;

        /* JADX INFO: renamed from: d */
        private JSONObject f91924d;

        /* JADX INFO: renamed from: e */
        private long f91925e;

        /* JADX INFO: renamed from: f */
        private JSONArray f91926f;

        private Builder() {
            this.f91921a = new JSONObject();
            this.f91922b = ConfigContainer.f91913h;
            this.f91923c = new JSONArray();
            this.f91924d = new JSONObject();
            this.f91925e = 0L;
            this.f91926f = new JSONArray();
        }

        /* JADX INFO: renamed from: a */
        public ConfigContainer m86491a() {
            return new ConfigContainer(this.f91921a, this.f91922b, this.f91923c, this.f91924d, this.f91925e, this.f91926f);
        }

        /* JADX INFO: renamed from: b */
        public Builder m86492b(Map map) {
            this.f91921a = new JSONObject(map);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m86493c(JSONObject jSONObject) {
            try {
                this.f91921a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m86494d(JSONArray jSONArray) {
            try {
                this.f91923c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m86495e(Date date) {
            this.f91922b = date;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m86496f(JSONObject jSONObject) {
            try {
                this.f91924d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m86497g(JSONArray jSONArray) {
            try {
                this.f91926f = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m86498h(long j3) {
            this.f91925e = j3;
            return this;
        }
    }

    private ConfigContainer(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j3, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j3);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f91915b = jSONObject;
        this.f91916c = date;
        this.f91917d = jSONArray;
        this.f91918e = jSONObject2;
        this.f91919f = j3;
        this.f91920g = jSONArray2;
        this.f91914a = jSONObject3;
    }

    /* JADX INFO: renamed from: b */
    static ConfigContainer m86480b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new ConfigContainer(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    /* JADX INFO: renamed from: c */
    private Map m86481c() throws JSONException {
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < m86489j().length(); i3++) {
            JSONObject jSONObject = m86489j().getJSONObject(i3);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                String string3 = jSONArray.getString(i4);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    private static ConfigContainer m86482d(JSONObject jSONObject) {
        return m86480b(new JSONObject(jSONObject.toString()));
    }

    /* JADX INFO: renamed from: l */
    public static Builder m86483l() {
        return new Builder();
    }

    /* JADX INFO: renamed from: e */
    public JSONArray m86484e() {
        return this.f91917d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfigContainer) {
            return this.f91914a.toString().equals(((ConfigContainer) obj).toString());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Set m86485f(ConfigContainer configContainer) throws JSONException {
        JSONObject jSONObjectM86486g = m86482d(configContainer.f91914a).m86486g();
        Map mapM86481c = m86481c();
        Map mapM86481c2 = configContainer.m86481c();
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = m86486g().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!configContainer.m86486g().has(next)) {
                hashSet.add(next);
            } else if (!m86486g().get(next).equals(configContainer.m86486g().get(next))) {
                hashSet.add(next);
            } else if ((m86488i().has(next) && !configContainer.m86488i().has(next)) || (!m86488i().has(next) && configContainer.m86488i().has(next))) {
                hashSet.add(next);
            } else if (m86488i().has(next) && configContainer.m86488i().has(next) && !m86488i().getJSONObject(next).toString().equals(configContainer.m86488i().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else if (mapM86481c.containsKey(next) != mapM86481c2.containsKey(next)) {
                hashSet.add(next);
            } else if (mapM86481c.containsKey(next) && mapM86481c2.containsKey(next) && !((Map) mapM86481c.get(next)).equals(mapM86481c2.get(next))) {
                hashSet.add(next);
            } else {
                jSONObjectM86486g.remove(next);
            }
        }
        Iterator<String> itKeys2 = jSONObjectM86486g.keys();
        while (itKeys2.hasNext()) {
            hashSet.add(itKeys2.next());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m86486g() {
        return this.f91915b;
    }

    /* JADX INFO: renamed from: h */
    public Date m86487h() {
        return this.f91916c;
    }

    public int hashCode() {
        return this.f91914a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m86488i() {
        return this.f91918e;
    }

    /* JADX INFO: renamed from: j */
    public JSONArray m86489j() {
        return this.f91920g;
    }

    /* JADX INFO: renamed from: k */
    public long m86490k() {
        return this.f91919f;
    }

    public String toString() {
        return this.f91914a.toString();
    }
}
