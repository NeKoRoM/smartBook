package com.yandex.mobile.ads.impl;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.drm.InterfaceC17577f;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface ds0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ds0$a */
    /* JADX INFO: loaded from: classes7.dex */
    public interface InterfaceC21497a {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ds0$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C21498b extends zr0 {
        public C21498b(int i3, long j3, Object obj) {
            super(i3, j3, obj);
        }

        public C21498b(zr0 zr0Var) {
            super(zr0Var);
        }

        public C21498b(Object obj) {
            super(obj);
        }

        public C21498b(Object obj, int i3, int i4, long j3) {
            super(obj, i3, i4, j3);
        }

        public C21498b(Object obj, long j3) {
            super(obj, j3);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ds0$c */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC21499c {
        /* JADX INFO: renamed from: a */
        void mo135554a(ds0 ds0Var, cy1 cy1Var);
    }

    /* JADX INFO: renamed from: a */
    xr0 mo135544a(C21498b c21498b, InterfaceC22307qb interfaceC22307qb, long j3);

    /* JADX INFO: renamed from: a */
    void mo135545a(Handler handler, InterfaceC17577f interfaceC17577f);

    /* JADX INFO: renamed from: a */
    void mo135546a(Handler handler, es0 es0Var);

    /* JADX INFO: renamed from: a */
    void mo135547a(InterfaceC17577f interfaceC17577f);

    /* JADX INFO: renamed from: a */
    void mo135548a(InterfaceC21499c interfaceC21499c);

    /* JADX INFO: renamed from: a */
    void mo135549a(InterfaceC21499c interfaceC21499c, @Nullable uz1 uz1Var, lc1 lc1Var);

    /* JADX INFO: renamed from: a */
    void mo135550a(es0 es0Var);

    /* JADX INFO: renamed from: a */
    void mo135551a(xr0 xr0Var);

    /* JADX INFO: renamed from: b */
    void mo135552b(InterfaceC21499c interfaceC21499c);

    /* JADX INFO: renamed from: c */
    void mo135553c(InterfaceC21499c interfaceC21499c);

    rr0 getMediaItem();

    void maybeThrowSourceInfoRefreshError() throws IOException;
}
