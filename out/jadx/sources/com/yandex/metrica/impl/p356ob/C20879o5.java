package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p355ac.CrashpadServiceHelper;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o5 */
/* JADX INFO: loaded from: classes10.dex */
public class C20879o5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20365Um<String> f148325b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o5$a */
    class a implements InterfaceC20365Um<String> {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(@NonNull String str) {
            String str2 = str;
            if (C20345U2.m131417a(21)) {
                CrashpadServiceHelper.m130008a(str2);
            }
        }
    }

    public C20879o5(@NonNull C20635f4 c20635f4) {
        this(c20635f4, new a());
    }

    public C20879o5(@NonNull C20635f4 c20635f4, @NonNull InterfaceC20365Um<String> interfaceC20365Um) {
        super(c20635f4);
        this.f148325b = interfaceC20365Um;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        Bundle bundleM132428k = c20766k0.m132428k();
        if (bundleM132428k == null) {
            return true;
        }
        String string = bundleM132428k.getString("payload_crash_id");
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        this.f148325b.mo130081b(string);
        return true;
    }
}
