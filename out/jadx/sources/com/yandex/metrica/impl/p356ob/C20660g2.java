package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.rtm.wrapper.InterfaceC21210f;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g2 */
/* JADX INFO: loaded from: classes.dex */
class C20660g2 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21145y1 f147423a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC21210f f147424b;

    C20660g2(@NonNull InterfaceC21145y1 interfaceC21145y1, @NonNull Context context) {
        this(interfaceC21145y1, new C21134xh().m133386b(context));
    }

    @VisibleForTesting
    C20660g2(@NonNull InterfaceC21145y1 interfaceC21145y1, @NonNull InterfaceC21210f interfaceC21210f) {
        this.f147423a = interfaceC21145y1;
        this.f147424b = interfaceC21210f;
    }

    /* JADX INFO: renamed from: a */
    void m132139a(int i3, Bundle bundle) {
        if (i3 == 1) {
            this.f147423a.reportData(bundle);
        } else {
            if (i3 != 2) {
                return;
            }
            this.f147424b.reportData(bundle);
        }
    }
}
