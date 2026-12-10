package com.mbridge.msdk.foundation.p252db.p253a;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16333k;
import com.mbridge.msdk.foundation.same.p254a.C16394a;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.a.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C16323b {

    /* JADX INFO: renamed from: a */
    private C16394a f122829a;

    /* JADX INFO: renamed from: b */
    private C16333k f122830b;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.db.a.b$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static class a {

        /* JADX INFO: renamed from: a */
        private static C16323b f122834a = new C16323b();
    }

    private C16323b() {
        this.f122829a = new C16394a(1000);
        try {
            C16333k c16333kM112207a = C16333k.m112207a(C16329g.m112189a(C16315c.m112030m().m111984c()));
            this.f122830b = c16333kM112207a;
            m112116a(c16333kM112207a.m112209a(), false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16323b m112112a() {
        return a.f122834a;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m112115a(String str) {
        C16333k c16333k;
        JSONObject jSONObjectM112473a = this.f122829a.m112473a(str);
        if (jSONObjectM112473a != null || (c16333k = this.f122830b) == null) {
            return jSONObjectM112473a;
        }
        JSONObject jSONObjectM112210a = c16333k.m112210a(str);
        if (jSONObjectM112210a != null) {
            this.f122829a.m112474a(str, jSONObjectM112210a);
        }
        return jSONObjectM112210a;
    }

    /* JADX INFO: renamed from: a */
    public final void m112116a(JSONObject jSONObject, final boolean z2) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            final C16394a c16394a = new C16394a(100);
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                this.f122829a.m112474a(next, jSONObjectOptJSONObject);
                c16394a.m112474a(next, jSONObjectOptJSONObject);
            }
            C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.db.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (!z2 || C16323b.this.f122830b == null) {
                        return;
                    }
                    for (String str : c16394a.m112472a()) {
                        C16323b.this.f122830b.m112211a(str, C16323b.this.f122829a.m112473a(str));
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONArray m112117b() {
        return new JSONArray((Collection) this.f122829a.m112472a());
    }
}
