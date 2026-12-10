package com.monetization.ads.exo.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.json.C13832nb;
import com.yandex.mobile.ads.impl.C21572ex;
import com.yandex.mobile.ads.impl.C21691gt;
import com.yandex.mobile.ads.impl.C21884jt;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.C22074mk;
import com.yandex.mobile.ads.impl.InterfaceC21568et;
import com.yandex.mobile.ads.impl.kr0;
import com.yandex.mobile.ads.impl.pd0;
import com.yandex.mobile.ads.impl.qv1;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.zf0;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.o */
/* JADX INFO: loaded from: classes10.dex */
public final class C17594o implements InterfaceC17595p {

    /* JADX INFO: renamed from: a */
    private final InterfaceC21568et.a f127472a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f127473b;

    /* JADX INFO: renamed from: c */
    private final boolean f127474c;

    /* JADX INFO: renamed from: d */
    private final HashMap f127475d;

    public C17594o(@Nullable String str, boolean z2, C21572ex.a aVar) {
        C21988le.m138531a((z2 && TextUtils.isEmpty(str)) ? false : true);
        this.f127472a = aVar;
        this.f127473b = str;
        this.f127474c = z2;
        this.f127475d = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m116236a(InterfaceC21568et.a aVar, String str, @Nullable byte[] bArr, Map<String, String> map) throws kr0 {
        Map<String, List<String>> map2;
        List<String> list;
        qv1 qv1Var = new qv1(aVar.mo135984a());
        C21884jt c21884jtM137841a = new C21884jt.a().m137844b(str).m137839a(map).m137842b().m137840a(bArr).m137835a(1).m137841a();
        int i3 = 0;
        C21884jt c21884jtM137841a2 = c21884jtM137841a;
        int i4 = 0;
        while (true) {
            try {
                C21691gt c21691gt = new C21691gt(qv1Var, c21884jtM137841a2);
                try {
                    int i5 = u12.f159069a;
                    byte[] bArr2 = new byte[4096];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i6 = c21691gt.read(bArr2);
                        if (i6 == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            u12.m141297a((Closeable) c21691gt);
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr2, i3, i6);
                        u12.m141297a((Closeable) c21691gt);
                        throw th;
                    }
                } catch (pd0 e3) {
                    try {
                        int i7 = e3.f156681e;
                        String str2 = ((i7 != 307 && i7 != 308) || i4 >= 5 || (map2 = e3.f156682f) == null || (list = map2.get(HttpHeaders.LOCATION)) == null || list.isEmpty()) ? null : list.get(i3);
                        if (str2 == null) {
                            throw e3;
                        }
                        i4++;
                        c21884jtM137841a2 = c21884jtM137841a2.m137833a().m137844b(str2).m137841a();
                        u12.m141297a((Closeable) c21691gt);
                    } catch (Throwable th) {
                        u12.m141297a((Closeable) c21691gt);
                        throw th;
                    }
                }
            } catch (Exception e4) {
                Uri uriM140171f = qv1Var.m140171f();
                uriM140171f.getClass();
                throw new kr0(c21884jtM137841a, uriM140171f, qv1Var.getResponseHeaders(), qv1Var.m140170e(), e4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116237a(String str, String str2) {
        str.getClass();
        str2.getClass();
        synchronized (this.f127475d) {
            this.f127475d.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m116238a(InterfaceC17591m.d dVar) throws kr0 {
        return m116236a(this.f127472a, dVar.m116225b() + "&signedRequest=" + u12.m141293a(dVar.m116224a()), null, Collections.emptyMap());
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m116239a(UUID uuid, InterfaceC17591m.a aVar) throws kr0 {
        String str;
        String strM116223b = aVar.m116223b();
        if (this.f127474c || TextUtils.isEmpty(strM116223b)) {
            strM116223b = this.f127473b;
        }
        if (TextUtils.isEmpty(strM116223b)) {
            C21884jt.a aVar2 = new C21884jt.a();
            Uri uri = Uri.EMPTY;
            throw new kr0(aVar2.m137837a(uri).m137841a(), uri, zf0.m143544g(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C22074mk.f155561e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C22074mk.f155559c.equals(uuid) ? C13832nb.f102270L : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f127475d) {
            map.putAll(this.f127475d);
        }
        return m116236a(this.f127472a, strM116223b, aVar.m116222a(), map);
    }
}
