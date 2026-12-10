package com.yandex.div.state;

import androidx.annotation.AnyThread;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@AnyThread
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0084\u0001\u0010\u0019\u001ar\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0016*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00150\u0015\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004 \u0016*8\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004 \u0016*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00150\u0015\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00170\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018RT\u0010\u001a\u001aB\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004 \u0016* \u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00170\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div/state/InMemoryDivStateCache;", "Lcom/yandex/div/state/DivStateCache;", "<init>", "()V", "", "cardId", "path", "state", "", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/lang/String;", "clear", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "", "Lkotlin/Pair;", "kotlin.jvm.PlatformType", "", "Ljava/util/Map;", "states", "rootStates", "div-states_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class InMemoryDivStateCache implements DivStateCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map states = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map rootStates = Collections.synchronizedMap(new LinkedHashMap());

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: a */
    public String mo124214a(String cardId, String path) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(path, "path");
        return (String) this.states.get(TuplesKt.m150704a(cardId, path));
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: b */
    public void mo124215b(final String cardId) {
        Intrinsics.m151744j(cardId, "cardId");
        this.rootStates.remove(cardId);
        CollectionsKt.m151066K(this.states.keySet(), new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: com.yandex.div.state.InMemoryDivStateCache$resetCard$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Pair pair) {
                return Boolean.valueOf(Intrinsics.m151739e(pair.m150681e(), cardId));
            }
        });
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: c */
    public void mo124216c(String cardId, String path, String state) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(state, "state");
        Map states = this.states;
        Intrinsics.m151743i(states, "states");
        states.put(TuplesKt.m150704a(cardId, path), state);
    }

    @Override // com.yandex.div.state.DivStateCache
    public void clear() {
        this.states.clear();
        this.rootStates.clear();
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: d */
    public String mo124217d(String cardId) {
        Intrinsics.m151744j(cardId, "cardId");
        return (String) this.rootStates.get(cardId);
    }

    @Override // com.yandex.div.state.DivStateCache
    /* JADX INFO: renamed from: e */
    public void mo124218e(String cardId, String state) {
        Intrinsics.m151744j(cardId, "cardId");
        Intrinsics.m151744j(state, "state");
        Map rootStates = this.rootStates;
        Intrinsics.m151743i(rootStates, "rootStates");
        rootStates.put(cardId, state);
    }
}
