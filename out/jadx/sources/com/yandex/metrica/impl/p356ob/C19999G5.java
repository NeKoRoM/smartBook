package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.C21198k;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G5 */
/* JADX INFO: loaded from: classes2.dex */
public class C19999G5 extends AbstractC20987s5 {
    public C19999G5(C20635f4 c20635f4) {
        super(c20635f4);
    }

    /* JADX INFO: renamed from: a */
    private void m130333a(C20766k0 c20766k0, EnumC20266Qm enumC20266Qm) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("action", enumC20266Qm.toString());
            string = jSONObject.toString();
        } catch (Throwable unused) {
            string = null;
        }
        c20766k0.mo131277f(string);
        m132911a().m132101r().m133088b(c20766k0);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        String strM132432o = c20766k0.m132432o();
        C21198k c21198kM132247a = C20711i.m132247a(strM132432o);
        String strM132091h = m132911a().m132091h();
        C21198k c21198kM132247a2 = C20711i.m132247a(strM132091h);
        if (c21198kM132247a.equals(c21198kM132247a2)) {
            return true;
        }
        if (TextUtils.isEmpty(c21198kM132247a.m133585f()) && !TextUtils.isEmpty(c21198kM132247a2.m133585f())) {
            c20766k0.mo131276e(strM132091h);
            m130333a(c20766k0, EnumC20266Qm.LOGOUT);
        } else if (!TextUtils.isEmpty(c21198kM132247a.m133585f()) && TextUtils.isEmpty(c21198kM132247a2.m133585f())) {
            m130333a(c20766k0, EnumC20266Qm.LOGIN);
        } else if (TextUtils.isEmpty(c21198kM132247a.m133585f()) || c21198kM132247a.m133585f().equals(c21198kM132247a2.m133585f())) {
            m130333a(c20766k0, EnumC20266Qm.UPDATE);
        } else {
            m130333a(c20766k0, EnumC20266Qm.SWITCH);
        }
        m132911a().m132082a(strM132432o);
        return true;
    }
}
