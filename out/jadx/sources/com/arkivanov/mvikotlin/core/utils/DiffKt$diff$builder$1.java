package com.arkivanov.mvikotlin.core.utils;

import com.arkivanov.mvikotlin.core.view.ViewRenderer;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"com/arkivanov/mvikotlin/core/utils/DiffKt$diff$builder$1", "Lcom/arkivanov/mvikotlin/core/utils/DiffBuilder;", "Lcom/arkivanov/mvikotlin/core/view/ViewRenderer;", "model", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 176)
@SourceDebugExtension
public final class DiffKt$diff$builder$1 extends DiffBuilder<Object> implements ViewRenderer<Object> {
    @Override // com.arkivanov.mvikotlin.core.view.ViewRenderer
    /* JADX INFO: renamed from: b */
    public void mo55256b(Object model) {
        Intrinsics.m151744j(model, "model");
        Iterator it = getBinders().iterator();
        while (it.hasNext()) {
            ((ViewRenderer) it.next()).mo55256b(model);
        }
    }
}
