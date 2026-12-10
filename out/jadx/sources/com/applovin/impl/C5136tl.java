package com.applovin.impl;

import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.tl */
/* JADX INFO: loaded from: classes4.dex */
public class C5136tl {

    /* JADX INFO: renamed from: a */
    private final JSONObject f59266a;

    /* JADX INFO: renamed from: b */
    private final Object f59267b = new Object();

    public C5136tl(JSONObject jSONObject) {
        this.f59266a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public double m52665a(String str, double d3) {
        double d4;
        synchronized (this.f59267b) {
            d4 = JsonUtils.getDouble(this.f59266a, str, d3);
        }
        return d4;
    }

    /* JADX INFO: renamed from: a */
    public float m52666a(String str, float f3) {
        float f4;
        synchronized (this.f59267b) {
            f4 = JsonUtils.getFloat(this.f59266a, str, f3);
        }
        return f4;
    }

    /* JADX INFO: renamed from: a */
    public int m52667a(String str, int i3) {
        int i4;
        synchronized (this.f59267b) {
            i4 = JsonUtils.getInt(this.f59266a, str, i3);
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public long m52668a(String str, long j3) {
        long j4;
        synchronized (this.f59267b) {
            j4 = JsonUtils.getLong(this.f59266a, str, j3);
        }
        return j4;
    }

    /* JADX INFO: renamed from: a */
    public Boolean m52669a(String str, Boolean bool) {
        Boolean bool2;
        synchronized (this.f59267b) {
            bool2 = JsonUtils.getBoolean(this.f59266a, str, bool);
        }
        return bool2;
    }

    /* JADX INFO: renamed from: a */
    public Object m52670a(Function function) {
        Object objApply;
        synchronized (this.f59267b) {
            objApply = function.apply(this);
        }
        return objApply;
    }

    /* JADX INFO: renamed from: a */
    public String m52671a(String str, String str2) {
        String string;
        synchronized (this.f59267b) {
            string = JsonUtils.getString(this.f59266a, str, str2);
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    public List m52672a(String str, List list) {
        List<Integer> integerList;
        synchronized (this.f59267b) {
            integerList = JsonUtils.getIntegerList(this.f59266a, str, list);
        }
        return integerList;
    }

    /* JADX INFO: renamed from: a */
    public JSONArray m52673a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        synchronized (this.f59267b) {
            jSONArray2 = JsonUtils.getJSONArray(this.f59266a, str, jSONArray);
        }
        return jSONArray2;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m52674a() {
        JSONObject jSONObjectDeepCopy;
        synchronized (this.f59267b) {
            jSONObjectDeepCopy = JsonUtils.deepCopy(this.f59266a);
        }
        return jSONObjectDeepCopy;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m52675a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (this.f59267b) {
            jSONObject2 = JsonUtils.getJSONObject(this.f59266a, str, jSONObject);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public void m52676a(Consumer consumer) {
        synchronized (this.f59267b) {
            consumer.accept(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52677a(String str, Object obj) {
        synchronized (this.f59267b) {
            JsonUtils.putObject(this.f59266a, str, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52678a(String str, boolean z2) {
        synchronized (this.f59267b) {
            JsonUtils.putBoolean(this.f59266a, str, z2);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m52679a(String str) {
        boolean zHas;
        synchronized (this.f59267b) {
            zHas = this.f59266a.has(str);
        }
        return zHas;
    }

    /* JADX INFO: renamed from: b */
    public Object m52680b(String str) {
        Object objOpt;
        synchronized (this.f59267b) {
            objOpt = this.f59266a.opt(str);
        }
        return objOpt;
    }

    /* JADX INFO: renamed from: b */
    public List m52681b(String str, List list) {
        List<String> stringList;
        synchronized (this.f59267b) {
            stringList = JsonUtils.getStringList(this.f59266a, str, list);
        }
        return stringList;
    }

    /* JADX INFO: renamed from: b */
    public void m52682b(String str, int i3) {
        synchronized (this.f59267b) {
            JsonUtils.putInt(this.f59266a, str, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m52683b(String str, long j3) {
        synchronized (this.f59267b) {
            JsonUtils.putLong(this.f59266a, str, j3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m52684b(String str, String str2) {
        synchronized (this.f59267b) {
            JsonUtils.putString(this.f59266a, str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m52685c(String str) {
        synchronized (this.f59267b) {
            this.f59266a.remove(str);
        }
    }

    public String toString() {
        String string;
        synchronized (this.f59267b) {
            string = this.f59266a.toString();
        }
        return string;
    }
}
