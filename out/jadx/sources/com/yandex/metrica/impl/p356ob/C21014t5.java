package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.IReporter;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t5 */
/* JADX INFO: loaded from: classes10.dex */
public class C21014t5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final IReporter f148752b;

    public C21014t5(@NonNull C20635f4 c20635f4, @NonNull IReporter iReporter) {
        super(c20635f4);
        this.f148752b = iReporter;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        C20474Z6 c20474z6M131711a = C20474Z6.m131711a(c20766k0.m132431n());
        HashMap map = new HashMap();
        map.put("type", c20474z6M131711a.f146894a);
        map.put("delivery_method", c20474z6M131711a.f146895b);
        this.f148752b.reportEvent("crash_saved", map);
        return false;
    }
}
