package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.H4 */
/* JADX INFO: loaded from: classes13.dex */
public class C20023H4 implements InterfaceC20317T, InterfaceC19948E4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private C20471Z3 f145296a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ResultReceiver f145297b;

    public C20023H4(@NonNull Context context, @NonNull C20471Z3 c20471z3, @NonNull C20421X3 c20421x3) {
        this.f145296a = c20471z3;
        this.f145297b = c20421x3.f146708c;
        c20471z3.m131703a(this);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19948E4
    /* JADX INFO: renamed from: a */
    public void mo130016a() {
        this.f145296a.m131709b(this);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20317T
    /* JADX INFO: renamed from: a */
    public void mo130393a(@NonNull C20342U c20342u) {
        ResultReceiver resultReceiver = this.f145297b;
        int i3 = ResultReceiverC20847n0.f148230b;
        if (resultReceiver != null) {
            Bundle bundle = new Bundle();
            c20342u.m131386c(bundle);
            resultReceiver.send(1, bundle);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19948E4
    /* JADX INFO: renamed from: a */
    public void mo130017a(@NonNull C20766k0 c20766k0, @NonNull C20421X3 c20421x3) {
        this.f145296a.m131704a(c20421x3.f146707b);
        this.f145296a.m131707a(c20766k0, this);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20471Z3 m130394b() {
        return this.f145296a;
    }
}
