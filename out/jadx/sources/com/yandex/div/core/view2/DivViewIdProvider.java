package com.yandex.div.core.view2;

import androidx.core.view.ViewCompat;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.internal.util.CollectionsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivViewIdProvider;", "", "<init>", "()V", "", "id", "", "a", "(Ljava/lang/String;)I", "", "Ljava/util/Map;", "cache", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivViewIdProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map cache = CollectionsKt.m123527b();

    /* JADX INFO: renamed from: a */
    public final int m121143a(String id) {
        if (id == null) {
            return -1;
        }
        Map map = this.cache;
        Object objValueOf = map.get(id);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(ViewCompat.m27943p());
            map.put(id, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }
}
