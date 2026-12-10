package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.io */
/* JADX INFO: loaded from: classes10.dex */
public class C20736io<D> implements InterfaceC20682go<D> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Comparator<D> f147619a;

    /* JADX INFO: renamed from: b */
    private final int f147620b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20216Om f147621c;

    /* JADX INFO: renamed from: d */
    @VisibleForTesting
    final long f147622d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private D f147623e;

    /* JADX INFO: renamed from: f */
    private int f147624f;

    /* JADX INFO: renamed from: g */
    private long f147625g;

    public C20736io(@NonNull Comparator<D> comparator, @NonNull InterfaceC20216Om interfaceC20216Om, int i3, long j3) {
        this.f147619a = comparator;
        this.f147620b = i3;
        this.f147621c = interfaceC20216Om;
        this.f147622d = TimeUnit.SECONDS.toMillis(j3);
    }

    /* JADX INFO: renamed from: a */
    private void m132285a() {
        this.f147624f = 0;
        this.f147625g = this.f147621c.mo130851c();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20682go
    @NonNull
    public C20763jo<D> get(@Nullable D d3) {
        D d4 = this.f147623e;
        if (d4 != d3) {
            if (this.f147619a.compare(d4, d3) != 0) {
                this.f147623e = d3;
                m132285a();
                return new C20763jo<>(C20763jo.a.NEW, this.f147623e);
            }
            this.f147623e = d3;
        }
        int i3 = this.f147624f + 1;
        this.f147624f = i3;
        this.f147624f = i3 % this.f147620b;
        if (this.f147621c.mo130851c() - this.f147625g >= this.f147622d) {
            m132285a();
            return new C20763jo<>(C20763jo.a.REFRESH, this.f147623e);
        }
        if (this.f147624f != 0) {
            return new C20763jo<>(C20763jo.a.NOT_CHANGED, this.f147623e);
        }
        m132285a();
        return new C20763jo<>(C20763jo.a.REFRESH, this.f147623e);
    }
}
