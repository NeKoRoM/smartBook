package com.pgl.ssdk;

import android.content.Context;
import com.pgl.ssdk.ces.C18318c;

/* JADX INFO: renamed from: com.pgl.ssdk.V */
/* JADX INFO: loaded from: classes3.dex */
public class C18310V extends AbstractC18296G {

    /* JADX INFO: renamed from: n */
    private Context f130478n;

    public C18310V(Context context, String str) {
        super(context, null);
        this.f130478n = context;
        this.f130440b = C18295F.m119210b() + m119247b();
    }

    @Override // com.pgl.ssdk.AbstractC18296G
    /* JADX INFO: renamed from: a */
    public boolean mo119207a(int i3, byte[] bArr) {
        try {
            Object objM119241a = C18307S.m119241a(bArr);
            if ((objM119241a instanceof Integer) && ((Integer) objM119241a).intValue() == 0) {
                C18307S.f130472a = 200;
                return true;
            }
            if (objM119241a instanceof String) {
                C18307S.f130474c = (String) objM119241a;
                C18307S.f130472a = 200;
                return true;
            }
            return false;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public String m119247b() {
        return "?os=android&app_id=" + C18307S.f130473b + "&did=" + C18318c.m119258e() + "&app_ver=" + C18342x.m119345c(this.f130478n) + "&platform=android&ver=6.3.0.0.overseas-rc.4&mode=1";
    }
}
