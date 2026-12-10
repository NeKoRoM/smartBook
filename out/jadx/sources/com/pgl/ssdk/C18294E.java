package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import com.pgl.ssdk.ces.C18316a;
import com.pgl.ssdk.ces.C18318c;
import java.util.Locale;

/* JADX INFO: renamed from: com.pgl.ssdk.E */
/* JADX INFO: loaded from: classes14.dex */
public class C18294E extends AbstractC18296G {

    /* JADX INFO: renamed from: n */
    private Context f130437n;

    public C18294E(Context context, String str) {
        super(context, null);
        this.f130437n = context;
        this.f130440b = C18295F.m119209a() + m119208b();
    }

    @Override // com.pgl.ssdk.AbstractC18296G
    /* JADX INFO: renamed from: a */
    public boolean mo119207a(int i3, byte[] bArr) {
        if (i3 != 200 || bArr == null) {
            return true;
        }
        try {
            if (bArr.length <= 0) {
                return true;
            }
            ((Integer) C18316a.meta(223, null, bArr)).intValue();
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m119208b() {
        String str = "?os=0&ver=6.3.0.0.overseas-rc.4&mode=1&app_ver=" + String.valueOf(C18342x.m119345c(this.f130437n));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("&region=");
        sb.append((Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault()).getLanguage());
        return (sb.toString() + "&did=" + C18318c.m119258e()) + "&aid=" + C18318c.m119257d();
    }
}
