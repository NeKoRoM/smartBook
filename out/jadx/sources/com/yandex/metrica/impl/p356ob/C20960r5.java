package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r5 */
/* JADX INFO: loaded from: classes12.dex */
public class C20960r5 extends AbstractC20987s5 {
    public C20960r5(C20635f4 c20635f4) {
        super(c20635f4);
    }

    /* JADX INFO: renamed from: a */
    private boolean m132846a(@Nullable String str) {
        Object obj;
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("referrer");
                if (!TextUtils.isEmpty(queryParameter)) {
                    C20892oi c20892oiM131050b = m132911a().m132104v().m131050b();
                    for (String str2 : queryParameter.split(C14170v8.i.f104244c)) {
                        int iIndexOf = str2.indexOf(C14170v8.i.f104242b);
                        if (iIndexOf >= 0) {
                            String strDecode = Uri.decode(str2.substring(0, iIndexOf));
                            String strDecode2 = Uri.decode(str2.substring(iIndexOf + 1));
                            if ("reattribution".equals(strDecode) && "1".equals(strDecode2)) {
                                return true;
                            }
                            if (c20892oiM131050b != null) {
                                for (Pair<String, C20892oi.a> pair : c20892oiM131050b.f148351a) {
                                    if (C20345U2.m131419a(pair.first, strDecode) && ((obj = pair.second) == null || ((C20892oi.a) obj).f148352a.equals(strDecode2))) {
                                        return true;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        String strM132433p = c20766k0.m132433p();
        if (TextUtils.isEmpty(strM132433p)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM132433p);
            if (!"open".equals(jSONObject.optString("type"))) {
                return false;
            }
            m132911a().m132105w().m130475l();
            if (!m132846a(jSONObject.optString("link"))) {
                return false;
            }
            c20766k0.m132412a(Boolean.TRUE);
            m132911a().m132105w().m130474k();
            m132911a().m132078C();
            m132911a().m132093j().m132164a();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
