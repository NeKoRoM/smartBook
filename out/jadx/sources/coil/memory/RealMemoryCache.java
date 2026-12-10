package coil.memory;

import coil.p513util.Collections;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcoil/memory/RealMemoryCache;", "Lcoil/memory/MemoryCache;", "Lcoil/memory/StrongMemoryCache;", "strongMemoryCache", "Lcoil/memory/WeakMemoryCache;", "weakMemoryCache", "<init>", "(Lcoil/memory/StrongMemoryCache;Lcoil/memory/WeakMemoryCache;)V", "Lcoil/memory/MemoryCache$Key;", C14170v8.h.f104159W, "Lcoil/memory/MemoryCache$Value;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/memory/MemoryCache$Key;)Lcoil/memory/MemoryCache$Value;", "value", "", "c", "(Lcoil/memory/MemoryCache$Key;Lcoil/memory/MemoryCache$Value;)V", "", AppLovinEventTypes.USER_COMPLETED_LEVEL, "a", "(I)V", "Lcoil/memory/StrongMemoryCache;", "Lcoil/memory/WeakMemoryCache;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class RealMemoryCache implements MemoryCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final StrongMemoryCache strongMemoryCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WeakMemoryCache weakMemoryCache;

    public RealMemoryCache(StrongMemoryCache strongMemoryCache, WeakMemoryCache weakMemoryCache) {
        this.strongMemoryCache = strongMemoryCache;
        this.weakMemoryCache = weakMemoryCache;
    }

    @Override // coil.memory.MemoryCache
    /* JADX INFO: renamed from: a */
    public void mo43065a(int level) {
        this.strongMemoryCache.mo43059a(level);
        this.weakMemoryCache.mo43062a(level);
    }

    @Override // coil.memory.MemoryCache
    /* JADX INFO: renamed from: b */
    public MemoryCache.Value mo43066b(MemoryCache.Key key) {
        MemoryCache.Value valueMo43060b = this.strongMemoryCache.mo43060b(key);
        return valueMo43060b == null ? this.weakMemoryCache.mo43063b(key) : valueMo43060b;
    }

    @Override // coil.memory.MemoryCache
    /* JADX INFO: renamed from: c */
    public void mo43067c(MemoryCache.Key key, MemoryCache.Value value) {
        this.strongMemoryCache.mo43061c(MemoryCache.Key.m43069b(key, null, Collections.m43320b(key.getExtras()), 1, null), value.getBitmap(), Collections.m43320b(value.getExtras()));
    }
}
