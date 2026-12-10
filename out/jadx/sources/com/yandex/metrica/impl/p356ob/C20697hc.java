package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.appsetid.EnumC19779c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hc */
/* JADX INFO: loaded from: classes6.dex */
public final class C20697hc {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f147531a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final EnumC19779c f147532b;

    public C20697hc(@Nullable String str, @NotNull EnumC19779c enumC19779c) {
        this.f147531a = str;
        this.f147532b = enumC19779c;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m132226a() {
        return this.f147531a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final EnumC19779c m132227b() {
        return this.f147532b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20697hc)) {
            return false;
        }
        C20697hc c20697hc = (C20697hc) obj;
        return Intrinsics.m151739e(this.f147531a, c20697hc.f147531a) && Intrinsics.m151739e(this.f147532b, c20697hc.f147532b);
    }

    public int hashCode() {
        String str = this.f147531a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        EnumC19779c enumC19779c = this.f147532b;
        return iHashCode + (enumC19779c != null ? enumC19779c.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppSetId(id=" + this.f147531a + ", scope=" + this.f147532b + ")";
    }
}
