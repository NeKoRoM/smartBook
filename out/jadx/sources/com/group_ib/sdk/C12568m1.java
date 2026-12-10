package com.group_ib.sdk;

import android.util.Base64;
import com.json.C13327bj;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.m1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C12568m1 extends HashMap<String, Object> {

    /* JADX INFO: renamed from: com.group_ib.sdk.m1$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final String f94318a;

        public a(String str) {
            this.f94318a = str;
        }

        public final boolean equals(Object obj) {
            return false;
        }

        public final String toString() {
            return this.f94318a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C12568m1 m89068a() {
        C12568m1 c12568m1 = null;
        for (Map.Entry<String, Object> entry : entrySet()) {
            if (entry.getValue() instanceof a) {
                if (c12568m1 == null) {
                    c12568m1 = new C12568m1();
                }
                c12568m1.put(entry.getKey(), entry.getValue());
            }
        }
        return c12568m1;
    }

    /* JADX INFO: renamed from: b */
    public final C12568m1 m89069b(C12568m1 c12568m1) {
        C12568m1 c12568m2 = null;
        for (Map.Entry<String, Object> entry : entrySet()) {
            if (entry.getValue() instanceof a) {
                if (c12568m2 == null) {
                    c12568m2 = new C12568m1();
                }
                c12568m2.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, Object> entry2 : c12568m1.entrySet()) {
            Object value = entry2.getValue();
            Object obj = get(entry2.getKey());
            if (((value == null) ^ (obj == null)) || (value != null && !value.equals(obj))) {
                if (c12568m2 == null) {
                    c12568m2 = new C12568m1();
                }
                c12568m2.put(entry2.getKey(), value);
            }
        }
        return c12568m2;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m89070c(int i3) {
        Object value;
        byte[] bArrDoFinal;
        try {
            if (isEmpty()) {
                return null;
            }
            if (i3 == 4) {
                String str = C12610x.f94479a;
                return null;
            }
            JSONObject jSONObject = null;
            for (Map.Entry<String, Object> entry : entrySet()) {
                if ((C12610x.m89173a(entry.getKey()) & i3) != 0 && (value = entry.getValue()) != null && i3 != -1) {
                    if (i3 == 2) {
                        value = Base64.encodeToString(C12548i0.m89051h(value.toString().getBytes()), 2);
                    } else if (i3 == 4) {
                        byte[] bytes = value.toString().getBytes();
                        char[] cArr = C12548i0.f94288a;
                        try {
                            Cipher cipher = Cipher.getInstance(C13327bj.f99408b);
                            cipher.init(1, (Key) null);
                            bArrDoFinal = cipher.doFinal(bytes);
                        } catch (Exception e3) {
                            C12572n1.m89095i("rsaEncrypt", "failed to encrypt with given RSA public key", e3);
                            bArrDoFinal = null;
                        }
                        value = Base64.encodeToString(bArrDoFinal, 2);
                    }
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put(entry.getKey(), value);
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m89071d(String str, String str2) {
        if (C12572n1.m89096j(5)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append('\n');
            for (Map.Entry<String, Object> entry : entrySet()) {
                if (entry.getValue() != null) {
                    sb.append('\t');
                    sb.append(entry.getKey());
                    sb.append(": ");
                    sb.append(entry.getValue().toString());
                    sb.append('\n');
                }
            }
            C12572n1.m89100n(str, sb.toString());
        }
    }
}
