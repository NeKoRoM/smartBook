package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bb */
/* JADX INFO: loaded from: classes.dex */
public final class C23366Bb {
    /* JADX INFO: renamed from: a */
    public static List m143981a(Configuration configuration) {
        return AndroidUtils.isApiAchieved(24) ? AbstractC23391Cb.m144018a(configuration) : CollectionsKt.m151033e(AbstractC23922Yd.m144787a(configuration.locale));
    }
}
