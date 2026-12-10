package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ne */
/* JADX INFO: loaded from: classes14.dex */
public final class C24317ne extends AbstractC23997bd implements InterfaceC24586xn {

    /* JADX INFO: renamed from: d */
    public static final long f165407d = 0;

    /* JADX INFO: renamed from: e */
    public static final int f165408e = -1;

    /* JADX INFO: renamed from: f */
    public static final String f165409f = "";

    /* JADX INFO: renamed from: g */
    public static final String f165410g = "";

    /* JADX INFO: renamed from: h */
    public static final C24369pe f165411h = new C24369pe("PERMISSIONS_CHECK_TIME", null);

    /* JADX INFO: renamed from: i */
    public static final C24369pe f165412i = new C24369pe("PROFILE_ID", null);

    /* JADX INFO: renamed from: j */
    public static final C24369pe f165413j = new C24369pe("APP_ENVIRONMENT", null);

    /* JADX INFO: renamed from: k */
    public static final C24369pe f165414k = new C24369pe("APP_ENVIRONMENT_REVISION", null);

    /* JADX INFO: renamed from: l */
    public static final C24369pe f165415l = new C24369pe("LAST_APP_VERSION_WITH_FEATURES", null);

    /* JADX INFO: renamed from: m */
    public static final C24369pe f165416m = new C24369pe("APPLICATION_FEATURES", null);

    /* JADX INFO: renamed from: n */
    public static final C24369pe f165417n = new C24369pe("CERTIFICATES_SHA1_FINGERPRINTS", null);

    /* JADX INFO: renamed from: o */
    public static final C24369pe f165418o = new C24369pe("VITAL_DATA", null);

    /* JADX INFO: renamed from: p */
    public static final C24369pe f165419p = new C24369pe("SENT_EXTERNAL_ATTRIBUTIONS", null);

    /* JADX INFO: renamed from: q */
    public static final String f165420q = "SESSION_";

    public C24317ne(InterfaceC23440Ea interfaceC23440Ea) {
        super(interfaceC23440Ea);
    }

    /* JADX INFO: renamed from: a */
    public final C24317ne m145572a(int i3) {
        return (C24317ne) m145625b(f165415l.f165528b, i3);
    }

    /* JADX INFO: renamed from: a */
    public final C24317ne m145573a(long j3) {
        return (C24317ne) m145626b(f165411h.f165528b, j3);
    }

    /* JADX INFO: renamed from: a */
    public final C24317ne m145574a(C23957a0 c23957a0) {
        synchronized (this) {
            m145627b(f165413j.f165528b, c23957a0.f164330a);
            m145626b(f165414k.f165528b, c23957a0.f164331b);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C24317ne m145575a(List<String> list) {
        return (C24317ne) m145621a(f165417n.f165528b, list);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo144782a() {
        return this.f165477a.getString(f165418o.f165528b, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24586xn
    /* JADX INFO: renamed from: a */
    public final void mo144783a(@NonNull String str) {
        m145627b(f165418o.f165528b, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m145576a(@NonNull Map<Integer, String> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey().toString(), entry.getValue());
            } catch (Throwable unused) {
            }
        }
        m145627b(f165419p.f165528b, jSONObject.toString());
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24343oe
    @NonNull
    /* JADX INFO: renamed from: c */
    public final Set<String> mo145577c() {
        return this.f165477a.mo144097a();
    }

    /* JADX INFO: renamed from: d */
    public final C23957a0 m145578d() {
        C23957a0 c23957a0;
        synchronized (this) {
            c23957a0 = new C23957a0(this.f165477a.getString(f165413j.f165528b, JsonUtils.EMPTY_JSON), this.f165477a.getLong(f165414k.f165528b, 0L));
        }
        return c23957a0;
    }

    /* JADX INFO: renamed from: e */
    public final C24317ne m145579e(String str, String str2) {
        return (C24317ne) m145627b(new C24369pe(f165420q, str).f165528b, str2);
    }

    /* JADX INFO: renamed from: e */
    public final String m145580e() {
        return this.f165477a.getString(f165416m.f165528b, "");
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23997bd
    @NonNull
    /* JADX INFO: renamed from: f */
    public final String mo144940f(@NonNull String str) {
        return new C24369pe(str, null).f165528b;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final List<String> m145581f() {
        String str = f165417n.f165528b;
        List listEmptyList = Collections.emptyList();
        String[] strArr = listEmptyList == null ? null : (String[]) listEmptyList.toArray(new String[listEmptyList.size()]);
        String string = this.f165477a.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                strArr = new String[jSONArray.length()];
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    strArr[i3] = jSONArray.optString(i3);
                }
            } catch (Throwable unused) {
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    /* JADX INFO: renamed from: g */
    public final int m145582g() {
        return this.f165477a.getInt(f165415l.f165528b, -1);
    }

    /* JADX INFO: renamed from: h */
    public final long m145583h() {
        return this.f165477a.getLong(f165411h.f165528b, 0L);
    }

    /* JADX INFO: renamed from: h */
    public final String m145584h(String str) {
        return this.f165477a.getString(new C24369pe(f165420q, str).f165528b, "");
    }

    /* JADX INFO: renamed from: i */
    public final C24317ne m145585i(String str) {
        return (C24317ne) m145627b(f165416m.f165528b, str);
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final String m145586i() {
        return this.f165477a.getString(f165412i.f165528b, null);
    }

    /* JADX INFO: renamed from: j */
    public final C24317ne m145587j(@Nullable String str) {
        return (C24317ne) m145627b(f165412i.f165528b, str);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final Map<Integer, String> m145588j() {
        HashMap map = new HashMap();
        try {
            String string = this.f165477a.getString(f165419p.f165528b, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(Integer.valueOf(Integer.parseInt(next)), jSONObject.getString(next));
                }
            }
        } catch (Throwable unused) {
        }
        return map;
    }
}
