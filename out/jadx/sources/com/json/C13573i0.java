package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.i0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R3\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\nj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\u0007\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/i0;", "", "", C13467f5.f100128o, "", "timingValue", "", "a", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "instanceToTimingValuesMapping", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13573i0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13573i0 f100608a = new C13573i0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final HashMap<String, Long> instanceToTimingValuesMapping = new HashMap<>();

    private C13573i0() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final HashMap<String, Long> m95273a() {
        return instanceToTimingValuesMapping;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m95274a(@NotNull String instance) {
        Intrinsics.m151744j(instance, "instance");
        HashMap<String, Long> map = instanceToTimingValuesMapping;
        if (map.get(instance) == null) {
            return false;
        }
        map.remove(instance);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m95275a(@NotNull String instance, long timingValue) {
        Intrinsics.m151744j(instance, "instance");
        if (instance.length() == 0) {
            return false;
        }
        HashMap<String, Long> map = instanceToTimingValuesMapping;
        if (map.containsKey(instance)) {
            return false;
        }
        map.put(instance, Long.valueOf(timingValue));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final long m95276b(@NotNull String instance) {
        Intrinsics.m151744j(instance, "instance");
        Long l2 = instanceToTimingValuesMapping.get(instance);
        if (l2 != null) {
            return System.currentTimeMillis() - l2.longValue();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public final long m95277c(@NotNull String instance) {
        Intrinsics.m151744j(instance, "instance");
        Long l2 = instanceToTimingValuesMapping.get(instance);
        if (l2 != null) {
            return l2.longValue();
        }
        return -1L;
    }
}
