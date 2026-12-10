package io.ktor.util;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "concurrent", "Lio/ktor/util/Attributes;", "a", "(Z)Lio/ktor/util/Attributes;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AttributesJvmKt {
    /* JADX INFO: renamed from: a */
    public static final Attributes m148047a(boolean z2) {
        return z2 ? new ConcurrentSafeAttributes() : new HashMapAttributes();
    }
}
