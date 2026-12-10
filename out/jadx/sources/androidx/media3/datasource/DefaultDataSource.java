package androidx.media3.datasource;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class DefaultDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final Context f40095a;

    /* JADX INFO: renamed from: b */
    private final List f40096b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final DataSource f40097c;

    /* JADX INFO: renamed from: d */
    private DataSource f40098d;

    /* JADX INFO: renamed from: e */
    private DataSource f40099e;

    /* JADX INFO: renamed from: f */
    private DataSource f40100f;

    /* JADX INFO: renamed from: g */
    private DataSource f40101g;

    /* JADX INFO: renamed from: h */
    private DataSource f40102h;

    /* JADX INFO: renamed from: i */
    private DataSource f40103i;

    /* JADX INFO: renamed from: j */
    private DataSource f40104j;

    /* JADX INFO: renamed from: k */
    private DataSource f40105k;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private final Context f40106a;

        /* JADX INFO: renamed from: b */
        private final DataSource.Factory f40107b;

        /* JADX INFO: renamed from: c */
        private TransferListener f40108c;

        public Factory(Context context) {
            this(context, new DefaultHttpDataSource.Factory());
        }

        public Factory(Context context, DataSource.Factory factory) {
            this.f40106a = context.getApplicationContext();
            this.f40107b = factory;
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultDataSource createDataSource() {
            DefaultDataSource defaultDataSource = new DefaultDataSource(this.f40106a, this.f40107b.createDataSource());
            TransferListener transferListener = this.f40108c;
            if (transferListener != null) {
                defaultDataSource.mo33107c(transferListener);
            }
            return defaultDataSource;
        }
    }

    public DefaultDataSource(Context context, DataSource dataSource) {
        this.f40095a = context.getApplicationContext();
        this.f40097c = (DataSource) Assertions.m32644e(dataSource);
    }

    /* JADX INFO: renamed from: d */
    private void m33141d(DataSource dataSource) {
        for (int i3 = 0; i3 < this.f40096b.size(); i3++) {
            dataSource.mo33107c((TransferListener) this.f40096b.get(i3));
        }
    }

    /* JADX INFO: renamed from: e */
    private DataSource m33142e() {
        if (this.f40099e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f40095a);
            this.f40099e = assetDataSource;
            m33141d(assetDataSource);
        }
        return this.f40099e;
    }

    /* JADX INFO: renamed from: f */
    private DataSource m33143f() {
        if (this.f40100f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f40095a);
            this.f40100f = contentDataSource;
            m33141d(contentDataSource);
        }
        return this.f40100f;
    }

    /* JADX INFO: renamed from: g */
    private DataSource m33144g() {
        if (this.f40103i == null) {
            DataSchemeDataSource dataSchemeDataSource = new DataSchemeDataSource();
            this.f40103i = dataSchemeDataSource;
            m33141d(dataSchemeDataSource);
        }
        return this.f40103i;
    }

    /* JADX INFO: renamed from: h */
    private DataSource m33145h() {
        if (this.f40098d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f40098d = fileDataSource;
            m33141d(fileDataSource);
        }
        return this.f40098d;
    }

    /* JADX INFO: renamed from: i */
    private DataSource m33146i() {
        if (this.f40104j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f40095a);
            this.f40104j = rawResourceDataSource;
            m33141d(rawResourceDataSource);
        }
        return this.f40104j;
    }

    /* JADX INFO: renamed from: j */
    private DataSource m33147j() {
        if (this.f40101g == null) {
            try {
                DataSource dataSource = (DataSource) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f40101g = dataSource;
                m33141d(dataSource);
            } catch (ClassNotFoundException unused) {
                Log.m32767i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating RTMP extension", e3);
            }
            if (this.f40101g == null) {
                this.f40101g = this.f40097c;
            }
        }
        return this.f40101g;
    }

    /* JADX INFO: renamed from: k */
    private DataSource m33148k() {
        if (this.f40102h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f40102h = udpDataSource;
            m33141d(udpDataSource);
        }
        return this.f40102h;
    }

    /* JADX INFO: renamed from: l */
    private void m33149l(DataSource dataSource, TransferListener transferListener) {
        if (dataSource != null) {
            dataSource.mo33107c(transferListener);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: b */
    public long mo33106b(DataSpec dataSpec) {
        Assertions.m32646g(this.f40105k == null);
        String scheme = dataSpec.f40074a.getScheme();
        if (Util.m33041z0(dataSpec.f40074a)) {
            String path = dataSpec.f40074a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f40105k = m33145h();
            } else {
                this.f40105k = m33142e();
            }
        } else if ("asset".equals(scheme)) {
            this.f40105k = m33142e();
        } else if ("content".equals(scheme)) {
            this.f40105k = m33143f();
        } else if ("rtmp".equals(scheme)) {
            this.f40105k = m33147j();
        } else if ("udp".equals(scheme)) {
            this.f40105k = m33148k();
        } else if ("data".equals(scheme)) {
            this.f40105k = m33144g();
        } else if (com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
            this.f40105k = m33146i();
        } else {
            this.f40105k = this.f40097c;
        }
        return this.f40105k.mo33106b(dataSpec);
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: c */
    public void mo33107c(TransferListener transferListener) {
        Assertions.m32644e(transferListener);
        this.f40097c.mo33107c(transferListener);
        this.f40096b.add(transferListener);
        m33149l(this.f40098d, transferListener);
        m33149l(this.f40099e, transferListener);
        m33149l(this.f40100f, transferListener);
        m33149l(this.f40101g, transferListener);
        m33149l(this.f40102h, transferListener);
        m33149l(this.f40103i, transferListener);
        m33149l(this.f40104j, transferListener);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        DataSource dataSource = this.f40105k;
        if (dataSource != null) {
            try {
                dataSource.close();
            } finally {
                this.f40105k = null;
            }
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public Map getResponseHeaders() {
        DataSource dataSource = this.f40105k;
        return dataSource == null ? Collections.emptyMap() : dataSource.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    public Uri getUri() {
        DataSource dataSource = this.f40105k;
        if (dataSource == null) {
            return null;
        }
        return dataSource.getUri();
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        return ((DataSource) Assertions.m32644e(this.f40105k)).read(bArr, i3, i4);
    }
}
