package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.json.C14170v8;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fg */
/* JADX INFO: loaded from: classes8.dex */
public final class C24107fg extends AbstractC24188ig {
    public C24107fg(C24123g5 c24123g5) {
        super(c24123g5);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m145142a(String str, String str2, C24279m2 c24279m2) {
        Object obj;
        if ("reattribution".equals(str) && "1".equals(str2)) {
            return true;
        }
        if (c24279m2 == null) {
            return false;
        }
        for (Pair pair : c24279m2.f165292a) {
            if (AbstractC24168hn.m145265a(pair.first, str) && ((obj = pair.second) == null || ((C24253l2) obj).f165245a.equals(str2))) {
                return true;
            }
        }
        return false;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NonNull C23794T5 c23794t5) {
        String value = c23794t5.getValue();
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (!"open".equals(jSONObject.optString("type"))) {
                return false;
            }
            C24482tn c24482tn = this.f165063a.f164858v;
            synchronized (c24482tn) {
                c24482tn.m145857c(c24482tn.m145854b() + 1);
            }
            if (!m145143a(jSONObject.optString("link"))) {
                return false;
            }
            c23794t5.f163871n = Boolean.TRUE;
            m145144b();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m145143a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("referrer");
                if (!TextUtils.isEmpty(queryParameter)) {
                    C24279m2 c24279m2 = this.f165063a.m145182t().f164922z;
                    for (String str2 : queryParameter.split(C14170v8.i.f104244c)) {
                        int iIndexOf = str2.indexOf(C14170v8.i.f104242b);
                        if (iIndexOf >= 0 && m145142a(Uri.decode(str2.substring(0, iIndexOf)), Uri.decode(str2.substring(iIndexOf + 1)), c24279m2)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m145144b() {
        C24482tn c24482tn = this.f165063a.f164858v;
        synchronized (c24482tn) {
            c24482tn.m145851a(c24482tn.m145850a() + 1);
        }
        this.f165063a.m145188z();
        C23534I8 c23534i8 = this.f165063a.f164849m;
        if (c23534i8.f163375c == null) {
            c23534i8.m144246a();
        }
        C23582K8 c23582k8 = c23534i8.f163375c;
        c23582k8.getClass();
        c23582k8.f163489b = new HashSet();
        c23582k8.f163491d = 0;
        C23582K8 c23582k9 = c23534i8.f163375c;
        c23582k9.f163488a = true;
        C23654N8 c23654n8 = c23534i8.f163374b;
        IBinaryDataHelper iBinaryDataHelper = c23654n8.f163603c;
        C23630M8 c23630m8 = c23654n8.f163602b;
        c23654n8.f163601a.getClass();
        C24390q9 c24390q9M144345a = C23606L8.m144345a(c23582k9);
        c23630m8.getClass();
        iBinaryDataHelper.insert("event_hashes", MessageNano.toByteArray(c24390q9M144345a));
    }
}
