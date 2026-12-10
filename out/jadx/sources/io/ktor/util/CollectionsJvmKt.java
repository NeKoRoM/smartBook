package io.ktor.util;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "a", "(Ljava/util/Set;)Ljava/util/Set;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CollectionsJvmKt {
    /* JADX INFO: renamed from: a */
    public static final Set m148078a(Set set) {
        Intrinsics.m151744j(set, "<this>");
        Set setUnmodifiableSet = Collections.unmodifiableSet(set);
        Intrinsics.m151743i(setUnmodifiableSet, "unmodifiableSet(this)");
        return setUnmodifiableSet;
    }
}
