package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k2 */
/* JADX INFO: loaded from: classes13.dex */
public class C20768k2 extends C20321T3 {

    /* JADX INFO: renamed from: c */
    protected C20019H0 f147858c;

    /* JADX INFO: renamed from: d */
    protected C20233Pe f147859d;

    /* JADX INFO: renamed from: e */
    private boolean f147860e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final String f147861f;

    protected C20768k2(@NonNull C20346U3 c20346u3, @NonNull CounterConfiguration counterConfiguration) {
        this(c20346u3, counterConfiguration, null);
    }

    protected C20768k2(@NonNull C20346U3 c20346u3, @NonNull CounterConfiguration counterConfiguration, @Nullable String str) {
        super(c20346u3, counterConfiguration);
        this.f147860e = true;
        this.f147861f = str;
    }

    /* JADX INFO: renamed from: a */
    void m132438a(InterfaceC20112Ki interfaceC20112Ki) {
        if (interfaceC20112Ki != null) {
            m131342b().m129843H(((C20062Ii) interfaceC20112Ki).m130539e());
        }
    }

    /* JADX INFO: renamed from: a */
    void m132439a(C20142Ln c20142Ln) {
        this.f147858c = new C20019H0(c20142Ln);
    }

    /* JADX INFO: renamed from: a */
    void m132440a(C20233Pe c20233Pe) {
        this.f147859d = c20233Pe;
    }

    /* JADX INFO: renamed from: c */
    Bundle m132441c() {
        Bundle bundle = new Bundle();
        CounterConfiguration counterConfigurationM131342b = m131342b();
        synchronized (counterConfigurationM131342b) {
            bundle.putParcelable("COUNTER_CFG_OBJ", counterConfigurationM131342b);
        }
        C20346U3 c20346u3M131341a = m131341a();
        synchronized (c20346u3M131341a) {
            bundle.putParcelable("PROCESS_CFG_OBJ", c20346u3M131341a);
        }
        return bundle;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public String m132442d() {
        return this.f147858c.m130389a();
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public String m132443e() {
        return this.f147861f;
    }

    /* JADX INFO: renamed from: f */
    boolean mo131836f() {
        return this.f147860e;
    }

    /* JADX INFO: renamed from: g */
    void m132444g() {
        this.f147860e = true;
    }

    /* JADX INFO: renamed from: h */
    void m132445h() {
        this.f147860e = false;
    }
}
