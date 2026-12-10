package com.monetization.ads.exo.drm;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.c12;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.lc1;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.g */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC17579g {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC17579g f127456a = new a();

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.g$a */
    /* JADX INFO: loaded from: classes5.dex */
    final class a implements InterfaceC17579g {
        a() {
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17579g
        /* JADX INFO: renamed from: a */
        public final int mo116144a(k80 k80Var) {
            return k80Var.f154458p != null ? 1 : 0;
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17579g
        @Nullable
        /* JADX INFO: renamed from: a */
        public final InterfaceC17575e mo116145a(@Nullable InterfaceC17577f.a aVar, k80 k80Var) {
            if (k80Var.f154458p == null) {
                return null;
            }
            return new C17589l(new InterfaceC17575e.a(new c12(), 6001));
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17579g
        /* JADX INFO: renamed from: a */
        public final void mo116146a(Looper looper, lc1 lc1Var) {
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17579g
        /* JADX INFO: renamed from: b */
        public /* synthetic */ b mo116148b(InterfaceC17577f.a aVar, k80 k80Var) {
            return AbstractC17582h0.m116200a(this, aVar, k80Var);
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17579g
        public /* synthetic */ void prepare() {
            AbstractC17582h0.m116201b(this);
        }

        @Override // com.monetization.ads.exo.drm.InterfaceC17579g
        public /* synthetic */ void release() {
            AbstractC17582h0.m116202c(this);
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.g$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f127457a = new b() { // from class: com.monetization.ads.exo.drm.i0
            @Override // com.monetization.ads.exo.drm.InterfaceC17579g.b
            public final void release() {
                AbstractC17586j0.m116206a();
            }
        };

        void release();
    }

    /* JADX INFO: renamed from: a */
    int mo116144a(k80 k80Var);

    @Nullable
    /* JADX INFO: renamed from: a */
    InterfaceC17575e mo116145a(@Nullable InterfaceC17577f.a aVar, k80 k80Var);

    /* JADX INFO: renamed from: a */
    void mo116146a(Looper looper, lc1 lc1Var);

    /* JADX INFO: renamed from: b */
    b mo116148b(@Nullable InterfaceC17577f.a aVar, k80 k80Var);

    void prepare();

    void release();
}
