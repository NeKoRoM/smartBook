package androidx.compose.foundation.lazy.layout;

import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "", C14170v8.h.f104159W, "", "lastKnownIndex", "a", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;Ljava/lang/Object;I)I", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LazyLayoutItemProviderKt {
    /* JADX INFO: renamed from: a */
    public static final int m6261a(LazyLayoutItemProvider lazyLayoutItemProvider, Object obj, int i3) {
        int iMo5762b;
        return (obj == null || lazyLayoutItemProvider.getItemCount() == 0 || (i3 < lazyLayoutItemProvider.getItemCount() && Intrinsics.m151739e(obj, lazyLayoutItemProvider.getKey(i3))) || (iMo5762b = lazyLayoutItemProvider.mo5762b(obj)) == -1) ? i3 : iMo5762b;
    }
}
