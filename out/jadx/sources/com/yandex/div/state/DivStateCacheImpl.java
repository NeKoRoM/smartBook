package com.yandex.div.state;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.util.CompletedFuture;
import com.yandex.div.internal.util.SingleThreadExecutor;
import com.yandex.div.state.p351db.DivStateEntity;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\"J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0007\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u009d\u0001\u0010 \u001a\u008a\u0001\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u00020\u0002\u00120\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b \u001c*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b\u0018\u00010\u001d0\u001d \u001c*D\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u00020\u0002\u00120\u0012.\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b \u001c*\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b\u0018\u00010\u001d0\u001d\u0018\u00010\u001e0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fRt\u0010!\u001ab\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u001c*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u001d0\u001d \u001c*0\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u001c*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u001d0\u001d\u0018\u00010\u001e0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/state/DivStateCacheImpl;", "Lcom/yandex/div/state/DivStateCache;", "", "cardId", "", C13832nb.f102296q, "(Ljava/lang/String;)V", "l", "path", "stateId", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/lang/String;", "clear", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/state/DivStateDatabase;", "Lcom/yandex/div/state/DivStateDatabase;", "divStateDatabase", "Lcom/yandex/div/state/DivStateCacheImpl$WorkerThreadExecutor;", "Lcom/yandex/div/state/DivStateCacheImpl$WorkerThreadExecutor;", "singleThreadExecutor", "", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/Future;", "", "Ljava/util/Map;", "cache", "rootState", "WorkerThreadExecutor", "div-states_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivStateCacheImpl implements DivStateCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivStateDatabase divStateDatabase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final WorkerThreadExecutor singleThreadExecutor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map cache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map rootState;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/yandex/div/state/DivStateCacheImpl$WorkerThreadExecutor;", "Lcom/yandex/div/internal/util/SingleThreadExecutor;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "e", "", "h", "(Ljava/lang/RuntimeException;)V", "div-states_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class WorkerThreadExecutor extends SingleThreadExecutor {
        @Override // com.yandex.div.internal.util.SingleThreadExecutor
        /* JADX INFO: renamed from: h */
        protected void mo119929h(RuntimeException e3) {
            Intrinsics.m151744j(e3, "e");
            Assert.m123223l("", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m124223j(DivStateCacheImpl this$0, String cardId, String stateId) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cardId, "$cardId");
        Intrinsics.m151744j(stateId, "$stateId");
        this$0.divStateDatabase.m124230b().mo124234b(cardId);
        this$0.divStateDatabase.m124230b().mo124233a(new DivStateEntity(0, cardId, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, stateId, System.currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m124224k(DivStateCacheImpl this$0, String cardId, String path, String stateId) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cardId, "$cardId");
        Intrinsics.m151744j(path, "$path");
        Intrinsics.m151744j(stateId, "$stateId");
        this$0.divStateDatabase.m124230b().mo124233a(new DivStateEntity(0, cardId, path, stateId, System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: l */
    private final void m124225l(final String cardId) {
        Map rootState = this.rootState;
        Intrinsics.m151743i(rootState, "rootState");
        synchronized (rootState) {
            this.rootState.remove(cardId);
            this.singleThreadExecutor.m123558i(new Runnable() { // from class: com.yandex.div.state.a
                @Override // java.lang.Runnable
                public final void run() {
                    DivStateCacheImpl.m124226m(this.f136379b, cardId);
                }
            });
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m124226m(DivStateCacheImpl this$0, String cardId) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cardId, "$cardId");
        this$0.divStateDatabase.m124230b().mo124234b(cardId);
    }

    /* JADX INFO: renamed from: n */
    private final void m124227n(final String cardId) {
        Map cache = this.cache;
        Intrinsics.m151743i(cache, "cache");
        synchronized (cache) {
            this.cache.remove(cardId);
            this.singleThreadExecutor.m123558i(new Runnable() { // from class: com.yandex.div.state.c
                @Override // java.lang.Runnable
                public final void run() {
                    DivStateCacheImpl.m124228o(this.f136384b, cardId);
                }
            });
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m124228o(DivStateCacheImpl this$0, String cardId) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cardId, "$cardId");
        this$0.divStateDatabase.m124230b().mo124235c(cardId);
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: a */
    public String mo124214a(String cardId, String path) {
        Map map;
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(path, "path");
        try {
            Future future = (Future) this.cache.get(cardId);
            if (future == null || !future.isDone() || (map = (Map) future.get()) == null) {
                return null;
            }
            return (String) map.get(path);
        } catch (ExecutionException e3) {
            Assert.m123223l("", e3);
        }
        return null;
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: b */
    public void mo124215b(String cardId) {
        Intrinsics.m151744j(cardId, "cardId");
        m124227n(cardId);
        m124225l(cardId);
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: c */
    public void mo124216c(final String cardId, final String path, final String stateId) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(stateId, "stateId");
        Map cache = this.cache;
        Intrinsics.m151743i(cache, "cache");
        synchronized (cache) {
            try {
                Map cache2 = this.cache;
                Intrinsics.m151743i(cache2, "cache");
                Object completedFuture = cache2.get(cardId);
                if (completedFuture == null) {
                    completedFuture = new CompletedFuture(new LinkedHashMap());
                    cache2.put(cardId, completedFuture);
                }
                Object obj = ((Future) completedFuture).get();
                Intrinsics.m151743i(obj, "cache.getOrPut(cardId) {…Of())\n            }.get()");
                ((Map) obj).put(path, stateId);
                this.singleThreadExecutor.m123558i(new Runnable() { // from class: com.yandex.div.state.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        DivStateCacheImpl.m124224k(this.f136386b, cardId, path, stateId);
                    }
                });
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.yandex.div.state.DivStateCache
    public void clear() {
        this.cache.clear();
        this.rootState.clear();
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: d */
    public String mo124217d(String cardId) {
        Intrinsics.m151744j(cardId, "cardId");
        try {
            Map rootState = this.rootState;
            Intrinsics.m151743i(rootState, "rootState");
            synchronized (rootState) {
                Future future = (Future) this.rootState.get(cardId);
                if (future == null || !future.isDone()) {
                    Unit unit = Unit.f175455a;
                    return null;
                }
                String str = (String) future.get();
                if (str == null) {
                    Map rootState2 = this.rootState;
                    Intrinsics.m151743i(rootState2, "rootState");
                    rootState2.put(cardId, null);
                }
                return str;
            }
        } catch (ExecutionException e3) {
            Assert.m123223l("", e3);
        }
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: e */
    public void mo124218e(final String cardId, final String stateId) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(stateId, "stateId");
        Map rootState = this.rootState;
        Intrinsics.m151743i(rootState, "rootState");
        synchronized (rootState) {
            Map rootState2 = this.rootState;
            Intrinsics.m151743i(rootState2, "rootState");
            rootState2.put(cardId, new CompletedFuture(stateId));
            this.singleThreadExecutor.m123558i(new Runnable() { // from class: com.yandex.div.state.b
                @Override // java.lang.Runnable
                public final void run() {
                    DivStateCacheImpl.m124223j(this.f136381b, cardId, stateId);
                }
            });
            Unit unit = Unit.f175455a;
        }
    }
}
