package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.ces.C18316a;

/* JADX INFO: renamed from: com.pgl.ssdk.T */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC18308T implements Runnable {

    /* JADX INFO: renamed from: a */
    private final InterfaceC18309U f130476a;

    /* JADX INFO: renamed from: b */
    private final Context f130477b;

    public RunnableC18308T(Context context, InterfaceC18309U interfaceC18309U) {
        this.f130476a = interfaceC18309U;
        this.f130477b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int i3 = C18295F.f130438a;
        if (i3 != 0) {
            str = i3 != 1 ? "" : "https://ssdk-va.pangle.io/ssdk/sd/token";
        } else {
            str = "https://ssdk-sg.pangle.io/ssdk/sd/token";
        }
        try {
            byte[] bArr = (byte[]) C18316a.meta(301, this.f130477b, null);
            if (bArr == null || bArr.length <= 0) {
                C18307S.f130472a = 501;
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new C18310V(this.f130477b, null).m119217a(1, 2, bArr);
            InterfaceC18309U interfaceC18309U = this.f130476a;
            if (interfaceC18309U != null) {
                interfaceC18309U.m119246a(C18307S.m119242a());
            }
        } catch (Throwable unused) {
            C18307S.f130472a = 501;
        }
    }
}
