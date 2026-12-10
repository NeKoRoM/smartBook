package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import com.json.C13832nb;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class HttpMediaDrmCallback implements MediaDrmCallback {

    /* JADX INFO: renamed from: a */
    private final DataSource.Factory f75183a;

    /* JADX INFO: renamed from: b */
    private final String f75184b;

    /* JADX INFO: renamed from: c */
    private final boolean f75185c;

    /* JADX INFO: renamed from: d */
    private final Map f75186d;

    public HttpMediaDrmCallback(String str, boolean z2, DataSource.Factory factory) {
        Assertions.m73582a((z2 && TextUtils.isEmpty(str)) ? false : true);
        this.f75183a = factory;
        this.f75184b = str;
        this.f75185c = z2;
        this.f75186d = new HashMap();
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m69246c(DataSource.Factory factory, String str, byte[] bArr, Map map) throws MediaDrmCallbackException {
        StatsDataSource statsDataSource = new StatsDataSource(factory.createDataSource());
        DataSpec dataSpecM73294a = new DataSpec.Builder().m73303j(str).m73298e(map).m73297d(2).m73296c(bArr).m73295b(1).m73294a();
        int i3 = 0;
        DataSpec dataSpecM73294a2 = dataSpecM73294a;
        while (true) {
            try {
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(statsDataSource, dataSpecM73294a2);
                try {
                    try {
                        byte[] bArrM74011a1 = Util.m74011a1(dataSourceInputStream);
                        Util.m74044n(dataSourceInputStream);
                        return bArrM74011a1;
                    } catch (HttpDataSource.InvalidResponseCodeException e3) {
                        String strM69247d = m69247d(e3, i3);
                        if (strM69247d == null) {
                            throw e3;
                        }
                        i3++;
                        dataSpecM73294a2 = dataSpecM73294a2.m73289a().m73303j(strM69247d).m73294a();
                        Util.m74044n(dataSourceInputStream);
                    }
                } catch (Throwable th) {
                    Util.m74044n(dataSourceInputStream);
                    throw th;
                }
            } catch (Exception e4) {
                throw new MediaDrmCallbackException(dataSpecM73294a, (Uri) Assertions.m73586e(statsDataSource.m73400i()), statsDataSource.getResponseHeaders(), statsDataSource.m73399g(), e4);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m69247d(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException, int i3) {
        Map map;
        List list;
        int i4 = invalidResponseCodeException.f80130f;
        if ((i4 != 307 && i4 != 308) || i3 >= 5 || (map = invalidResponseCodeException.f80132h) == null || (list = (List) map.get(HttpHeaders.LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* JADX INFO: renamed from: a */
    public byte[] mo69248a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) throws MediaDrmCallbackException {
        String str;
        String strM69225b = keyRequest.m69225b();
        if (this.f75185c || TextUtils.isEmpty(strM69225b)) {
            strM69225b = this.f75184b;
        }
        if (TextUtils.isEmpty(strM69225b)) {
            DataSpec.Builder builder = new DataSpec.Builder();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(builder.m73302i(uri).m73294a(), uri, ImmutableMap.m80234p(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C9702C.f73346e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C9702C.f73344c.equals(uuid) ? C13832nb.f102270L : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f75186d) {
            map.putAll(this.f75186d);
        }
        return m69246c(this.f75183a, strM69225b, keyRequest.m69224a(), map);
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* JADX INFO: renamed from: b */
    public byte[] mo69249b(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        return m69246c(this.f75183a, provisionRequest.m69227b() + "&signedRequest=" + Util.m73965E(provisionRequest.m69226a()), null, Collections.emptyMap());
    }

    /* JADX INFO: renamed from: e */
    public void m69250e(String str, String str2) {
        Assertions.m73586e(str);
        Assertions.m73586e(str2);
        synchronized (this.f75186d) {
            this.f75186d.put(str, str2);
        }
    }
}
