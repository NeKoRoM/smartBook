package com.yandex.div.core.state;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import com.yandex.div.core.dagger.DivScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0003R,\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/state/TemporaryDivStateCache;", "", "<init>", "()V", "", "cardId", "path", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "e", "(Ljava/lang/String;)Ljava/util/Map;", "stateId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/util/Map;", "temporaryCache", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class TemporaryDivStateCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map temporaryCache = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m120601a() {
        this.temporaryCache.clear();
    }

    /* JADX INFO: renamed from: b */
    public final String m120602b(String cardId, String path) {
        String str;
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(path, "path");
        synchronized (this.temporaryCache) {
            Map map = (Map) this.temporaryCache.get(cardId);
            str = map != null ? (String) map.get(path) : null;
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public final void m120603c(String cardId, String stateId) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(stateId, "stateId");
        m120604d(cardId, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, stateId);
    }

    /* JADX INFO: renamed from: d */
    public final void m120604d(String cardId, String path, String stateId) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(stateId, "stateId");
        synchronized (this.temporaryCache) {
            try {
                Map map = this.temporaryCache;
                Object linkedHashMap = map.get(cardId);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    map.put(cardId, linkedHashMap);
                }
                ((Map) linkedHashMap).put(path, stateId);
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final Map m120605e(String cardId) {
        Map map;
        Intrinsics.m151744j(cardId, "cardId");
        synchronized (this.temporaryCache) {
            map = (Map) this.temporaryCache.remove(cardId);
        }
        return map;
    }
}
