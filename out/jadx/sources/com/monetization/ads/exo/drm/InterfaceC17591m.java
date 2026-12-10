package com.monetization.ads.exo.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.InterfaceC22338qs;
import com.yandex.mobile.ads.impl.lc1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.m */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC17591m {

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.m$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final byte[] f127461a;

        /* JADX INFO: renamed from: b */
        private final String f127462b;

        public a(String str, byte[] bArr) {
            this.f127461a = bArr;
            this.f127462b = str;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m116222a() {
            return this.f127461a;
        }

        /* JADX INFO: renamed from: b */
        public final String m116223b() {
            return this.f127462b;
        }
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.m$b */
    /* JADX INFO: loaded from: classes9.dex */
    public interface b {
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.m$c */
    /* JADX INFO: loaded from: classes7.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC17591m mo116221a(UUID uuid);
    }

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.m$d */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final byte[] f127463a;

        /* JADX INFO: renamed from: b */
        private final String f127464b;

        public d(String str, byte[] bArr) {
            this.f127463a = bArr;
            this.f127464b = str;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m116224a() {
            return this.f127463a;
        }

        /* JADX INFO: renamed from: b */
        public final String m116225b() {
            return this.f127464b;
        }
    }

    /* JADX INFO: renamed from: a */
    a mo116207a(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i3, @Nullable HashMap<String, String> map) throws NotProvisionedException;

    /* JADX INFO: renamed from: a */
    d mo116208a();

    /* JADX INFO: renamed from: a */
    Map<String, String> mo116209a(byte[] bArr);

    /* JADX INFO: renamed from: a */
    void mo116210a(@Nullable b bVar);

    /* JADX INFO: renamed from: a */
    void mo116211a(byte[] bArr, lc1 lc1Var);

    /* JADX INFO: renamed from: a */
    void mo116212a(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: a */
    boolean mo116213a(String str, byte[] bArr);

    /* JADX INFO: renamed from: b */
    int mo116214b();

    /* JADX INFO: renamed from: b */
    void mo116215b(byte[] bArr);

    @Nullable
    /* JADX INFO: renamed from: b */
    byte[] mo116216b(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    /* JADX INFO: renamed from: c */
    void mo116217c(byte[] bArr) throws DeniedByServerException;

    /* JADX INFO: renamed from: c */
    byte[] mo116218c() throws MediaDrmException;

    /* JADX INFO: renamed from: d */
    InterfaceC22338qs mo116219d(byte[] bArr) throws MediaCryptoException;

    void release();
}
