package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.json.C13832nb;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: com.applovin.impl.qa */
/* JADX INFO: loaded from: classes3.dex */
public final class C4869qa implements InterfaceC4829pd {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4826pa.b f57531a;

    /* JADX INFO: renamed from: b */
    private final String f57532b;

    /* JADX INFO: renamed from: c */
    private final boolean f57533c;

    /* JADX INFO: renamed from: d */
    private final Map f57534d;

    public C4869qa(String str, boolean z2, InterfaceC4826pa.b bVar) {
        AbstractC4198b1.m46366a((z2 && TextUtils.isEmpty(str)) ? false : true);
        this.f57531a = bVar;
        this.f57532b = str;
        this.f57533c = z2;
        this.f57534d = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private static String m50830a(InterfaceC4826pa.e eVar, int i3) {
        Map map;
        List list;
        int i4 = eVar.f57361d;
        if ((i4 != 307 && i4 != 308) || i3 >= 5 || (map = eVar.f57363g) == null || (list = (List) map.get(HttpHeaders.LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m50831a(InterfaceC4826pa.b bVar, String str, byte[] bArr, Map map) throws C4872qd {
        C4367fl c4367fl = new C4367fl(bVar.mo46791a());
        C4535k5 c4535k5M49231a = new C4535k5.b().m49233b(str).m49229a(map).m49232b(2).m49230a(bArr).m49225a(1).m49231a();
        int i3 = 0;
        C4535k5 c4535k5M49231a2 = c4535k5M49231a;
        while (true) {
            try {
                C4498j5 c4498j5 = new C4498j5(c4367fl, c4535k5M49231a2);
                try {
                    try {
                        byte[] bArrM53950a = AbstractC5288xp.m53950a((InputStream) c4498j5);
                        AbstractC5288xp.m53943a((Closeable) c4498j5);
                        return bArrM53950a;
                    } catch (InterfaceC4826pa.e e3) {
                        String strM50830a = m50830a(e3, i3);
                        if (strM50830a == null) {
                            throw e3;
                        }
                        i3++;
                        c4535k5M49231a2 = c4535k5M49231a2.m49222a().m49233b(strM50830a).m49231a();
                        AbstractC5288xp.m53943a((Closeable) c4498j5);
                    }
                } catch (Throwable th) {
                    AbstractC5288xp.m53943a((Closeable) c4498j5);
                    throw th;
                }
            } catch (Exception e4) {
                throw new C4872qd(c4535k5M49231a, (Uri) AbstractC4198b1.m46363a(c4367fl.m48046h()), c4367fl.mo45737e(), c4367fl.m48045g(), e4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50832a(String str, String str2) {
        AbstractC4198b1.m46363a((Object) str);
        AbstractC4198b1.m46363a((Object) str2);
        synchronized (this.f57534d) {
            this.f57534d.put(str, str2);
        }
    }

    @Override // com.applovin.impl.InterfaceC4829pd
    /* JADX INFO: renamed from: a */
    public byte[] mo50671a(UUID uuid, InterfaceC5307y7.a aVar) throws C4872qd {
        String str;
        String strM54121b = aVar.m54121b();
        if (this.f57533c || TextUtils.isEmpty(strM54121b)) {
            strM54121b = this.f57532b;
        }
        if (TextUtils.isEmpty(strM54121b)) {
            C4535k5.b bVar = new C4535k5.b();
            Uri uri = Uri.EMPTY;
            throw new C4872qd(bVar.m49227a(uri).m49231a(), uri, AbstractC4357fb.m47805h(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = AbstractC5117t2.f59163e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = AbstractC5117t2.f59161c.equals(uuid) ? C13832nb.f102270L : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f57534d) {
            map.putAll(this.f57534d);
        }
        return m50831a(this.f57531a, strM54121b, aVar.m54120a(), map);
    }

    @Override // com.applovin.impl.InterfaceC4829pd
    /* JADX INFO: renamed from: a */
    public byte[] mo50672a(UUID uuid, InterfaceC5307y7.d dVar) {
        return m50831a(this.f57531a, dVar.m54123b() + "&signedRequest=" + AbstractC5288xp.m53937a(dVar.m54122a()), null, Collections.emptyMap());
    }
}
