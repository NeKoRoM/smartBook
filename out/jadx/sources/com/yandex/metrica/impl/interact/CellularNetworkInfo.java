package com.yandex.metrica.impl.interact;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.yandex.metrica.impl.p356ob.C19864Ak;
import com.yandex.metrica.impl.p356ob.C20387Vj;
import com.yandex.metrica.impl.p356ob.C20442Y;
import com.yandex.metrica.impl.p356ob.C21164yk;
import com.yandex.metrica.impl.p356ob.InterfaceC19889Bk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class CellularNetworkInfo {

    /* JADX INFO: renamed from: a */
    private String f144777a = "";

    /* JADX INFO: renamed from: com.yandex.metrica.impl.interact.CellularNetworkInfo$a */
    /* JADX INFO: loaded from: classes7.dex */
    class C19842a implements InterfaceC19889Bk {
        C19842a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC19889Bk
        /* JADX INFO: renamed from: a */
        public void mo130011a(C19864Ak c19864Ak) {
            C20387Vj c20387VjM130046b = c19864Ak.m130046b();
            if (c20387VjM130046b != null) {
                String strM131514m = c20387VjM130046b.m131514m();
                String strM131515n = c20387VjM130046b.m131515n();
                Integer numM131513l = c20387VjM130046b.m131513l();
                Integer numM131512k = c20387VjM130046b.m131512k();
                Integer numM131503b = c20387VjM130046b.m131503b();
                Integer numM131506e = c20387VjM130046b.m131506e();
                Integer numM131517p = c20387VjM130046b.m131517p();
                HashMap map = new HashMap();
                map.put("network_type", strM131514m);
                map.put("operator_name", strM131515n);
                map.put("country_code", numM131512k != null ? String.valueOf(numM131512k) : null);
                map.put("operator_id", numM131513l != null ? String.valueOf(numM131513l) : null);
                map.put("cell_id", numM131503b != null ? String.valueOf(numM131503b) : null);
                map.put("lac", numM131506e != null ? String.valueOf(numM131506e) : null);
                map.put("signal_strength", numM131517p != null ? String.valueOf(numM131517p) : null);
                StringBuilder sb = new StringBuilder();
                String str = "";
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str2)) {
                        sb.append(str);
                        sb.append((String) entry.getKey());
                        sb.append(C14170v8.i.f104242b);
                        sb.append(str2);
                        str = C14170v8.i.f104244c;
                    }
                }
                CellularNetworkInfo.this.f144777a = sb.toString();
            }
        }
    }

    public CellularNetworkInfo(Context context) {
        new C21164yk(context, C20442Y.m131616g().m131620d().m132831b()).mo131256a(new C19842a());
    }

    public String getCelluralInfo() {
        return this.f144777a;
    }
}
