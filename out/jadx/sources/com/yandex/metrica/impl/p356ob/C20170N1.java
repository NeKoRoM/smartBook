package com.yandex.metrica.impl.p356ob;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.N1 */
/* JADX INFO: loaded from: classes11.dex */
class C20170N1 implements C20145M1.d {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C20145M1 f145719a;

    C20170N1(C20145M1 c20145m1) {
        this.f145719a = c20145m1;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20145M1.d
    /* JADX INFO: renamed from: a */
    public boolean mo130766a(@NonNull Intent intent, @NonNull C20145M1 c20145m1) {
        C20145M1 c20145m2 = this.f145719a;
        String action = intent.getAction();
        c20145m2.getClass();
        return "com.yandex.metrica.ACTION_C_BG_L".equals(action);
    }
}
