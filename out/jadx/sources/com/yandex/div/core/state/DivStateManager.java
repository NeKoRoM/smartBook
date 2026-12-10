package com.yandex.div.core.state;

import androidx.annotation.AnyThread;
import androidx.collection.ArrayMap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.state.DivStateCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/core/state/DivStateManager;", "", "Lcom/yandex/div/state/DivStateCache;", "cache", "Lcom/yandex/div/core/state/TemporaryDivStateCache;", "temporaryCache", "<init>", "(Lcom/yandex/div/state/DivStateCache;Lcom/yandex/div/core/state/TemporaryDivStateCache;)V", "Lcom/yandex/div/DivDataTag;", "tag", "Lcom/yandex/div/core/state/DivViewState;", "a", "(Lcom/yandex/div/DivDataTag;)Lcom/yandex/div/core/state/DivViewState;", "", "stateId", "", "temporary", "", "c", "(Lcom/yandex/div/DivDataTag;JZ)V", "", "cardId", "Lcom/yandex/div/core/state/DivStatePath;", "divStatePath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lcom/yandex/div/core/state/DivStatePath;Z)V", "", "tags", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V", "Lcom/yandex/div/state/DivStateCache;", "Lcom/yandex/div/core/state/TemporaryDivStateCache;", "Landroidx/collection/ArrayMap;", "Landroidx/collection/ArrayMap;", "states", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@AnyThread
@SourceDebugExtension
public final class DivStateManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivStateCache cache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TemporaryDivStateCache temporaryCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayMap states;

    public DivStateManager(DivStateCache cache, TemporaryDivStateCache temporaryCache) {
        Intrinsics.m151744j(cache, "cache");
        Intrinsics.m151744j(temporaryCache, "temporaryCache");
        this.cache = cache;
        this.temporaryCache = temporaryCache;
        this.states = new ArrayMap();
    }

    /* JADX INFO: renamed from: a */
    public final DivViewState m120564a(DivDataTag tag) {
        DivViewState divViewState;
        Intrinsics.m151744j(tag, "tag");
        synchronized (this.states) {
            try {
                divViewState = (DivViewState) this.states.get(tag);
                if (divViewState == null) {
                    String strMo124217d = this.cache.mo124217d(tag.m119933a());
                    if (strMo124217d != null) {
                        Intrinsics.m151743i(strMo124217d, "getRootState(tag.id)");
                        divViewState = new DivViewState(Long.parseLong(strMo124217d));
                    } else {
                        divViewState = null;
                    }
                    this.states.put(tag, divViewState);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return divViewState;
    }

    /* JADX INFO: renamed from: b */
    public final void m120565b(List tags) {
        Intrinsics.m151744j(tags, "tags");
        if (tags.isEmpty()) {
            this.states.clear();
            this.cache.clear();
            this.temporaryCache.m120601a();
            return;
        }
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            DivDataTag divDataTag = (DivDataTag) it.next();
            this.states.remove(divDataTag);
            this.cache.mo124215b(divDataTag.m119933a());
            TemporaryDivStateCache temporaryDivStateCache = this.temporaryCache;
            String strM119933a = divDataTag.m119933a();
            Intrinsics.m151743i(strM119933a, "tag.id");
            temporaryDivStateCache.m120605e(strM119933a);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m120566c(DivDataTag tag, long stateId, boolean temporary) {
        Intrinsics.m151744j(tag, "tag");
        if (Intrinsics.m151739e(DivDataTag.f131593b, tag)) {
            return;
        }
        synchronized (this.states) {
            try {
                DivViewState divViewStateM120564a = m120564a(tag);
                this.states.put(tag, divViewStateM120564a == null ? new DivViewState(stateId) : new DivViewState(stateId, divViewStateM120564a.m120595b()));
                TemporaryDivStateCache temporaryDivStateCache = this.temporaryCache;
                String strM119933a = tag.m119933a();
                Intrinsics.m151743i(strM119933a, "tag.id");
                temporaryDivStateCache.m120603c(strM119933a, String.valueOf(stateId));
                if (!temporary) {
                    this.cache.mo124218e(tag.m119933a(), String.valueOf(stateId));
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m120567d(String cardId, DivStatePath divStatePath, boolean temporary) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(divStatePath, "divStatePath");
        String strM120575g = divStatePath.m120575g();
        String strM120573e = divStatePath.m120573e();
        if (strM120575g == null || strM120573e == null) {
            return;
        }
        synchronized (this.states) {
            try {
                this.temporaryCache.m120604d(cardId, strM120575g, strM120573e);
                if (!temporary) {
                    this.cache.mo124216c(cardId, strM120575g, strM120573e);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
