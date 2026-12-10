package com.yandex.div.core.downloader;

import androidx.collection.ArrayMap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.dagger.DivScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div/core/downloader/DivPatchCache;", "", "<init>", "()V", "Lcom/yandex/div/DivDataTag;", "tag", "", "id", "", "Lcom/yandex/div2/Div;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/DivDataTag;Ljava/lang/String;)Ljava/util/List;", "Lcom/yandex/div/core/downloader/DivPatchMap;", "a", "(Lcom/yandex/div/DivDataTag;)Lcom/yandex/div/core/downloader/DivPatchMap;", "Landroidx/collection/ArrayMap;", "Landroidx/collection/ArrayMap;", "patches", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public class DivPatchCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayMap patches = new ArrayMap();

    /* JADX INFO: renamed from: a */
    public DivPatchMap m120344a(DivDataTag tag) {
        Intrinsics.m151744j(tag, "tag");
        return (DivPatchMap) this.patches.get(tag);
    }

    /* JADX INFO: renamed from: b */
    public List m120345b(DivDataTag tag, String id) {
        Intrinsics.m151744j(tag, "tag");
        Intrinsics.m151744j(id, "id");
        DivPatchMap divPatchMap = (DivPatchMap) this.patches.get(tag);
        if (divPatchMap == null) {
            return null;
        }
        return (List) divPatchMap.getPatches().get(id);
    }
}
