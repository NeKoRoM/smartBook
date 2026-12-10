package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.InterfaceC19812f;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k7 */
/* JADX INFO: loaded from: classes8.dex */
public class C20773k7 extends AbstractC20665g7 {

    /* JADX INFO: renamed from: d */
    @NonNull
    private C20295S2 f147869d;

    public C20773k7(@NonNull Context context, @NonNull C20295S2 c20295s2, @NonNull AbstractC20665g7.a aVar, @Nullable InterfaceC19812f interfaceC19812f) {
        this(c20295s2, aVar, interfaceC19812f, new C20094K0(context));
    }

    @VisibleForTesting
    C20773k7(@NonNull C20295S2 c20295s2, @NonNull AbstractC20665g7.a aVar, @Nullable InterfaceC19812f interfaceC19812f, @NonNull C20094K0 c20094k0) {
        super(aVar, interfaceC19812f, c20094k0);
        this.f147869d = c20295s2;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20665g7
    /* JADX INFO: renamed from: a */
    void mo132165a(@NonNull C20908p7 c20908p7) {
        this.f147869d.mo131280a().mo130552a(c20908p7);
    }
}
