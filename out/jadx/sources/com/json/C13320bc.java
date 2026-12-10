package com.json;

import android.os.Bundle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.bc */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/bc;", "", "Landroid/os/Bundle;", "bundle", "", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "KEY_PREFIX", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13320bc {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13320bc f99382a = new C13320bc();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String KEY_PREFIX = "ext_";

    private C13320bc() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, String> m93666a(@Nullable Bundle bundle) {
        Set<String> setKeySet = bundle != null ? bundle.keySet() : null;
        if (setKeySet == null) {
            return MapsKt.m151206k();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(setKeySet, 10)), 16));
        for (String str : setKeySet) {
            String str2 = KEY_PREFIX + str;
            Object obj = bundle.get(str);
            Pair pairM150704a = TuplesKt.m150704a(str2, obj instanceof Iterable ? CollectionsKt.m151091E0((Iterable) obj, ", ", null, null, 0, null, null, 62, null) : obj == null ? null : obj.toString());
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return linkedHashMap;
    }
}
