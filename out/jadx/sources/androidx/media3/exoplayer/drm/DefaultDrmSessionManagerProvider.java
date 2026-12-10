package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Ints;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class DefaultDrmSessionManagerProvider implements DrmSessionManagerProvider {

    /* JADX INFO: renamed from: a */
    private final Object f41602a = new Object();

    /* JADX INFO: renamed from: b */
    private MediaItem.DrmConfiguration f41603b;

    /* JADX INFO: renamed from: c */
    private DrmSessionManager f41604c;

    /* JADX INFO: renamed from: d */
    private DataSource.Factory f41605d;

    /* JADX INFO: renamed from: e */
    private String f41606e;

    /* JADX INFO: renamed from: b */
    private DrmSessionManager m34965b(MediaItem.DrmConfiguration drmConfiguration) {
        DataSource.Factory factoryM33162b = this.f41605d;
        if (factoryM33162b == null) {
            factoryM33162b = new DefaultHttpDataSource.Factory().m33162b(this.f41606e);
        }
        Uri uri = drmConfiguration.f39083d;
        HttpMediaDrmCallback httpMediaDrmCallback = new HttpMediaDrmCallback(uri == null ? null : uri.toString(), drmConfiguration.f39088j, factoryM33162b);
        UnmodifiableIterator it = drmConfiguration.f39085g.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            httpMediaDrmCallback.m35029e((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager defaultDrmSessionManagerM34951a = new DefaultDrmSessionManager.Builder().m34955e(drmConfiguration.f39081b, FrameworkMediaDrm.f41627d).m34952b(drmConfiguration.f39086h).m34953c(drmConfiguration.f39087i).m34954d(Ints.m81720n(drmConfiguration.f39090l)).m34951a(httpMediaDrmCallback);
        defaultDrmSessionManagerM34951a.m34946E(0, drmConfiguration.m31965e());
        return defaultDrmSessionManagerM34951a;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManagerProvider
    /* JADX INFO: renamed from: a */
    public DrmSessionManager mo34966a(MediaItem mediaItem) {
        DrmSessionManager drmSessionManager;
        Assertions.m32644e(mediaItem.f39027c);
        MediaItem.DrmConfiguration drmConfiguration = mediaItem.f39027c.f39128d;
        if (drmConfiguration == null || Util.f39943a < 18) {
            return DrmSessionManager.f41613a;
        }
        synchronized (this.f41602a) {
            try {
                if (!Util.m32981c(drmConfiguration, this.f41603b)) {
                    this.f41603b = drmConfiguration;
                    this.f41604c = m34965b(drmConfiguration);
                }
                drmSessionManager = (DrmSessionManager) Assertions.m32644e(this.f41604c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return drmSessionManager;
    }
}
