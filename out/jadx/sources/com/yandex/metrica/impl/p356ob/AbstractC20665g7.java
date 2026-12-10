package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.InterfaceC19812f;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g7 */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC20665g7 implements InterfaceC20719i7 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final a f147444a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final InterfaceC19812f f147445b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20094K0 f147446c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g7$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo132140a(Throwable th);
    }

    AbstractC20665g7(@NonNull a aVar, @Nullable InterfaceC19812f interfaceC19812f, @NonNull C20094K0 c20094k0) {
        this.f147444a = aVar;
        this.f147445b = interfaceC19812f;
        this.f147446c = c20094k0;
    }

    /* JADX INFO: renamed from: a */
    abstract void mo132165a(@NonNull C20908p7 c20908p7);

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20719i7
    /* JADX INFO: renamed from: a */
    public void mo132166a(@Nullable Throwable th, @NonNull C20611e7 c20611e7) {
        if (this.f147444a.mo132140a(th)) {
            InterfaceC19812f interfaceC19812f = this.f147445b;
            if (interfaceC19812f == null || th == null || (th = interfaceC19812f.m129980a(th)) != null) {
                mo132165a(C20935q7.m132795a(th, c20611e7, null, this.f147446c.m130630a(), this.f147446c.m130631b()));
            }
        }
    }
}
