package com.google.android.exoplayer2.drm;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public final class DefaultDrmSessionManagerProvider implements DrmSessionManagerProvider {

    /* JADX INFO: renamed from: a */
    private final Object f75145a = new Object();

    /* JADX INFO: renamed from: b */
    private MediaItem.DrmConfiguration f75146b;

    /* JADX INFO: renamed from: c */
    private DrmSessionManager f75147c;

    /* JADX INFO: renamed from: d */
    private DataSource.Factory f75148d;

    /* JADX INFO: renamed from: e */
    private String f75149e;

    /* JADX INFO: renamed from: b */
    private DrmSessionManager m69173b(MediaItem.DrmConfiguration drmConfiguration) {
        DataSource.Factory factoryM73335b = this.f75148d;
        if (factoryM73335b == null) {
            factoryM73335b = new DefaultHttpDataSource.Factory().m73335b(this.f75149e);
        }
        Uri uri = drmConfiguration.f73716d;
        HttpMediaDrmCallback httpMediaDrmCallback = new HttpMediaDrmCallback(uri == null ? null : uri.toString(), drmConfiguration.f73721j, factoryM73335b);
        UnmodifiableIterator it = drmConfiguration.f73718g.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            httpMediaDrmCallback.m69250e((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager defaultDrmSessionManagerM69159a = new DefaultDrmSessionManager.Builder().m69163e(drmConfiguration.f73714b, FrameworkMediaDrm.f75179d).m69160b(drmConfiguration.f73719h).m69161c(drmConfiguration.f73720i).m69162d(Ints.m81720n(drmConfiguration.f73723l)).m69159a(httpMediaDrmCallback);
        defaultDrmSessionManagerM69159a.m69154E(0, drmConfiguration.m67685e());
        return defaultDrmSessionManagerM69159a;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionManagerProvider
    /* JADX INFO: renamed from: a */
    public DrmSessionManager mo69174a(MediaItem mediaItem) {
        DrmSessionManager drmSessionManager;
        Assertions.m73586e(mediaItem.f73661c);
        MediaItem.DrmConfiguration drmConfiguration = mediaItem.f73661c.f73760d;
        if (drmConfiguration == null || Util.f80617a < 18) {
            return DrmSessionManager.f75165a;
        }
        synchronized (this.f75145a) {
            try {
                if (!Util.m74015c(drmConfiguration, this.f75146b)) {
                    this.f75146b = drmConfiguration;
                    this.f75147c = m69173b(drmConfiguration);
                }
                drmSessionManager = (DrmSessionManager) Assertions.m73586e(this.f75147c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return drmSessionManager;
    }
}
