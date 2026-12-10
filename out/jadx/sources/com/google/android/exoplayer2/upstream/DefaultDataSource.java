package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class DefaultDataSource implements DataSource {

    /* JADX INFO: renamed from: a */
    private final Context f80079a;

    /* JADX INFO: renamed from: b */
    private final List f80080b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final DataSource f80081c;

    /* JADX INFO: renamed from: d */
    private DataSource f80082d;

    /* JADX INFO: renamed from: e */
    private DataSource f80083e;

    /* JADX INFO: renamed from: f */
    private DataSource f80084f;

    /* JADX INFO: renamed from: g */
    private DataSource f80085g;

    /* JADX INFO: renamed from: h */
    private DataSource f80086h;

    /* JADX INFO: renamed from: i */
    private DataSource f80087i;

    /* JADX INFO: renamed from: j */
    private DataSource f80088j;

    /* JADX INFO: renamed from: k */
    private DataSource f80089k;

    public static final class Factory implements DataSource.Factory {

        /* JADX INFO: renamed from: a */
        private final Context f80090a;

        /* JADX INFO: renamed from: b */
        private final DataSource.Factory f80091b;

        /* JADX INFO: renamed from: c */
        private TransferListener f80092c;

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultDataSource createDataSource() {
            DefaultDataSource defaultDataSource = new DefaultDataSource(this.f80090a, this.f80091b.createDataSource());
            TransferListener transferListener = this.f80092c;
            if (transferListener != null) {
                defaultDataSource.mo70780d(transferListener);
            }
            return defaultDataSource;
        }
    }

    public DefaultDataSource(Context context, DataSource dataSource) {
        this.f80079a = context.getApplicationContext();
        this.f80081c = (DataSource) Assertions.m73586e(dataSource);
    }

    /* JADX INFO: renamed from: g */
    private void m73314g(DataSource dataSource) {
        for (int i3 = 0; i3 < this.f80080b.size(); i3++) {
            dataSource.mo70780d((TransferListener) this.f80080b.get(i3));
        }
    }

    /* JADX INFO: renamed from: i */
    private DataSource m73315i() {
        if (this.f80083e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f80079a);
            this.f80083e = assetDataSource;
            m73314g(assetDataSource);
        }
        return this.f80083e;
    }

    /* JADX INFO: renamed from: j */
    private DataSource m73316j() {
        if (this.f80084f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f80079a);
            this.f80084f = contentDataSource;
            m73314g(contentDataSource);
        }
        return this.f80084f;
    }

    /* JADX INFO: renamed from: k */
    private DataSource m73317k() {
        if (this.f80087i == null) {
            DataSchemeDataSource dataSchemeDataSource = new DataSchemeDataSource();
            this.f80087i = dataSchemeDataSource;
            m73314g(dataSchemeDataSource);
        }
        return this.f80087i;
    }

    /* JADX INFO: renamed from: l */
    private DataSource m73318l() {
        if (this.f80082d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f80082d = fileDataSource;
            m73314g(fileDataSource);
        }
        return this.f80082d;
    }

    /* JADX INFO: renamed from: m */
    private DataSource m73319m() {
        if (this.f80088j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f80079a);
            this.f80088j = rawResourceDataSource;
            m73314g(rawResourceDataSource);
        }
        return this.f80088j;
    }

    /* JADX INFO: renamed from: n */
    private DataSource m73320n() {
        if (this.f80085g == null) {
            try {
                DataSource dataSource = (DataSource) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f80085g = dataSource;
                m73314g(dataSource);
            } catch (ClassNotFoundException unused) {
                Log.m73742i("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating RTMP extension", e3);
            }
            if (this.f80085g == null) {
                this.f80085g = this.f80081c;
            }
        }
        return this.f80085g;
    }

    /* JADX INFO: renamed from: o */
    private DataSource m73321o() {
        if (this.f80086h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f80086h = udpDataSource;
            m73314g(udpDataSource);
        }
        return this.f80086h;
    }

    /* JADX INFO: renamed from: p */
    private void m73322p(DataSource dataSource, TransferListener transferListener) {
        if (dataSource != null) {
            dataSource.mo70780d(transferListener);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: b */
    public long mo70779b(DataSpec dataSpec) {
        Assertions.m73588g(this.f80089k == null);
        String scheme = dataSpec.f80035a.getScheme();
        if (Util.m74061v0(dataSpec.f80035a)) {
            String path = dataSpec.f80035a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f80089k = m73318l();
            } else {
                this.f80089k = m73315i();
            }
        } else if ("asset".equals(scheme)) {
            this.f80089k = m73315i();
        } else if ("content".equals(scheme)) {
            this.f80089k = m73316j();
        } else if ("rtmp".equals(scheme)) {
            this.f80089k = m73320n();
        } else if ("udp".equals(scheme)) {
            this.f80089k = m73321o();
        } else if ("data".equals(scheme)) {
            this.f80089k = m73317k();
        } else if (com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
            this.f80089k = m73319m();
        } else {
            this.f80089k = this.f80081c;
        }
        return this.f80089k.mo70779b(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        DataSource dataSource = this.f80089k;
        if (dataSource != null) {
            try {
                dataSource.close();
            } finally {
                this.f80089k = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* JADX INFO: renamed from: d */
    public void mo70780d(TransferListener transferListener) {
        Assertions.m73586e(transferListener);
        this.f80081c.mo70780d(transferListener);
        this.f80080b.add(transferListener);
        m73322p(this.f80082d, transferListener);
        m73322p(this.f80083e, transferListener);
        m73322p(this.f80084f, transferListener);
        m73322p(this.f80085g, transferListener);
        m73322p(this.f80086h, transferListener);
        m73322p(this.f80087i, transferListener);
        m73322p(this.f80088j, transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Map getResponseHeaders() {
        DataSource dataSource = this.f80089k;
        return dataSource == null ? Collections.emptyMap() : dataSource.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        DataSource dataSource = this.f80089k;
        if (dataSource == null) {
            return null;
        }
        return dataSource.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) {
        return ((DataSource) Assertions.m73586e(this.f80089k)).read(bArr, i3, i4);
    }
}
