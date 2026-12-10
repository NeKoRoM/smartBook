package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C2433C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.StatsDataSource;
import com.google.common.collect.ImmutableMap;
import com.json.C13832nb;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class HttpMediaDrmCallback implements MediaDrmCallback {

    /* JADX INFO: renamed from: a */
    private final DataSource.Factory f41631a;

    /* JADX INFO: renamed from: b */
    private final String f41632b;

    /* JADX INFO: renamed from: c */
    private final boolean f41633c;

    /* JADX INFO: renamed from: d */
    private final Map f41634d;

    public HttpMediaDrmCallback(String str, boolean z2, DataSource.Factory factory) {
        Assertions.m32640a((z2 && TextUtils.isEmpty(str)) ? false : true);
        this.f41631a = factory;
        this.f41632b = str;
        this.f41633c = z2;
        this.f41634d = new HashMap();
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m35025c(DataSource.Factory factory, String str, byte[] bArr, Map map) throws MediaDrmCallbackException {
        StatsDataSource statsDataSource = new StatsDataSource(factory.createDataSource());
        DataSpec dataSpecM33130a = new DataSpec.Builder().m33139j(str).m33134e(map).m33133d(2).m33132c(bArr).m33131b(1).m33130a();
        int i3 = 0;
        DataSpec dataSpecM33130a2 = dataSpecM33130a;
        while (true) {
            try {
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(statsDataSource, dataSpecM33130a2);
                try {
                    byte[] bArrM32995g1 = Util.m32995g1(dataSourceInputStream);
                    Util.m33011m(dataSourceInputStream);
                    return bArrM32995g1;
                } catch (HttpDataSource.InvalidResponseCodeException e3) {
                    try {
                        String strM35026d = m35026d(e3, i3);
                        if (strM35026d == null) {
                            throw e3;
                        }
                        i3++;
                        dataSpecM33130a2 = dataSpecM33130a2.m33124a().m33139j(strM35026d).m33130a();
                        Util.m33011m(dataSourceInputStream);
                    } catch (Throwable th) {
                        Util.m33011m(dataSourceInputStream);
                        throw th;
                    }
                }
            } catch (Exception e4) {
                throw new MediaDrmCallbackException(dataSpecM33130a, (Uri) Assertions.m32644e(statsDataSource.m33188e()), statsDataSource.getResponseHeaders(), statsDataSource.m33187d(), e4);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m35026d(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException, int i3) {
        Map map;
        List list;
        int i4 = invalidResponseCodeException.f40145f;
        if ((i4 != 307 && i4 != 308) || i3 >= 5 || (map = invalidResponseCodeException.f40147h) == null || (list = (List) map.get(HttpHeaders.LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    /* JADX INFO: renamed from: a */
    public byte[] mo35027a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) throws MediaDrmCallbackException {
        String str;
        String strM35004b = keyRequest.m35004b();
        if (this.f41633c || TextUtils.isEmpty(strM35004b)) {
            strM35004b = this.f41632b;
        }
        if (TextUtils.isEmpty(strM35004b)) {
            DataSpec.Builder builder = new DataSpec.Builder();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(builder.m33138i(uri).m33130a(), uri, ImmutableMap.m80234p(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C2433C.f38841e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = C2433C.f38839c.equals(uuid) ? C13832nb.f102270L : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f41634d) {
            map.putAll(this.f41634d);
        }
        return m35025c(this.f41631a, strM35004b, keyRequest.m35003a(), map);
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    /* JADX INFO: renamed from: b */
    public byte[] mo35028b(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        return m35025c(this.f41631a, provisionRequest.m35006b() + "&signedRequest=" + Util.m32929D(provisionRequest.m35005a()), null, Collections.emptyMap());
    }

    /* JADX INFO: renamed from: e */
    public void m35029e(String str, String str2) {
        Assertions.m32644e(str);
        Assertions.m32644e(str2);
        synchronized (this.f41634d) {
            this.f41634d.put(str, str2);
        }
    }
}
