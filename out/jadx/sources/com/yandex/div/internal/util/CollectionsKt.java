package com.yandex.div.internal.util;

import androidx.collection.ArrayMap;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\f\u001a\u00020\u000b2\u001e\u0010\n\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\t\"\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"K", "V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Map;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "c", "(Ljava/util/List;)Ljava/util/List;", "", "items", "", "a", "([Ljava/util/List;)Z", "utils_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class CollectionsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m123526a(List... items) {
        Intrinsics.m151744j(items, "items");
        for (List list : items) {
            if (list != null && !list.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final Map m123527b() {
        return new ArrayMap();
    }

    /* JADX INFO: renamed from: c */
    public static final List m123528c(List list) {
        Intrinsics.m151744j(list, "<this>");
        if (!TypeIntrinsics.m151810n(list)) {
            return list;
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        Intrinsics.m151743i(listUnmodifiableList, "{\n        Collections.un…st(ArrayList(this))\n    }");
        return listUnmodifiableList;
    }
}
