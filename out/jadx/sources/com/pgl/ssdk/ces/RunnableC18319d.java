package com.pgl.ssdk.ces;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.C18294E;
import com.pgl.ssdk.C18295F;

/* JADX INFO: renamed from: com.pgl.ssdk.ces.d */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC18319d implements Runnable {

    /* JADX INFO: renamed from: a */
    private Context f130495a;

    /* JADX INFO: renamed from: b */
    private String f130496b;

    public RunnableC18319d(Context context, String str) {
        this.f130495a = context;
        this.f130496b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            byte[] bArr = (byte[]) C18316a.meta(222, this.f130495a, this.f130496b);
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            int i3 = C18295F.f130438a;
            if (i3 != 0) {
                str = i3 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/v2/r";
            } else {
                str = "https://ssdk-sg.pangle.io/ssdk/v2/r";
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new C18294E(this.f130495a, null).m119217a(1, 2, bArr);
        } catch (Throwable unused) {
        }
    }
}
