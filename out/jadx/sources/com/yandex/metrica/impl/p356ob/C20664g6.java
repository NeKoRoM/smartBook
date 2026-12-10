package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g6 */
/* JADX INFO: loaded from: classes14.dex */
public class C20664g6 {

    /* JADX INFO: renamed from: a */
    private final int f147441a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20772k6 f147442b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C20691h6 f147443c;

    public C20664g6(@NonNull Context context, @NonNull C20553c4 c20553c4, int i3) {
        this(new C20772k6(context, c20553c4), i3);
    }

    @VisibleForTesting
    C20664g6(@NonNull C20772k6 c20772k6, int i3) {
        this.f147441a = i3;
        this.f147442b = c20772k6;
    }

    /* JADX INFO: renamed from: b */
    private void m132162b() {
        this.f147442b.m132450a(this.f147443c);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public EnumC20169N0 m132163a(@NonNull String str) {
        if (this.f147443c == null) {
            C20691h6 c20691h6M132449a = this.f147442b.m132449a();
            this.f147443c = c20691h6M132449a;
            int iM132220d = c20691h6M132449a.m132220d();
            int i3 = this.f147441a;
            if (iM132220d != i3) {
                this.f147443c.m132218b(i3);
                m132162b();
            }
        }
        int iHashCode = str.hashCode();
        if (this.f147443c.m132217b().contains(Integer.valueOf(iHashCode))) {
            return EnumC20169N0.NON_FIRST_OCCURENCE;
        }
        EnumC20169N0 enumC20169N0 = this.f147443c.m132221e() ? EnumC20169N0.FIRST_OCCURRENCE : EnumC20169N0.UNKNOWN;
        if (this.f147443c.m132219c() < 1000) {
            this.f147443c.m132215a(iHashCode);
        } else {
            this.f147443c.m132216a(false);
        }
        m132162b();
        return enumC20169N0;
    }

    /* JADX INFO: renamed from: a */
    public void m132164a() {
        if (this.f147443c == null) {
            C20691h6 c20691h6M132449a = this.f147442b.m132449a();
            this.f147443c = c20691h6M132449a;
            int iM132220d = c20691h6M132449a.m132220d();
            int i3 = this.f147441a;
            if (iM132220d != i3) {
                this.f147443c.m132218b(i3);
                m132162b();
            }
        }
        this.f147443c.m132214a();
        this.f147443c.m132216a(true);
        m132162b();
    }
}
