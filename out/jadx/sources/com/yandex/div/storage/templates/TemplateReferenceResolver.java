package com.yandex.div.storage.templates;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\u000b\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0007\u0012\b\u0012\u00060\u0002j\u0002`\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/storage/templates/TemplateReferenceResolver;", "", "", "id", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/yandex/div/storage/templates/TemplateId;", "Lcom/yandex/div/storage/templates/TemplateHash;", "a", "Ljava/util/Map;", "templateHashRefs", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
final class TemplateReferenceResolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map templateHashRefs;

    /* JADX INFO: renamed from: b */
    public final String m124432b(String id) {
        Intrinsics.m151744j(id, "id");
        return (String) this.templateHashRefs.get(id);
    }
}
