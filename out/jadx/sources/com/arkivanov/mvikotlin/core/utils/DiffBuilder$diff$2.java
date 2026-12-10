package com.arkivanov.mvikotlin.core.utils;

import com.arkivanov.mvikotlin.core.view.ViewRenderer;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\b\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"com/arkivanov/mvikotlin/core/utils/DiffBuilder$diff$2", "Lcom/arkivanov/mvikotlin/core/view/ViewRenderer;", "model", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "oldValue", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 176)
@SourceDebugExtension
public final class DiffBuilder$diff$2 implements ViewRenderer<Object> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object oldValue;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f61884b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function2 f61885c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function1 f61886d;

    @Override // com.arkivanov.mvikotlin.core.view.ViewRenderer
    /* JADX INFO: renamed from: b */
    public void mo55256b(Object model) {
        Intrinsics.m151744j(model, "model");
        Object objInvoke = this.f61884b.invoke(model);
        Object obj = this.oldValue;
        this.oldValue = objInvoke;
        if (obj == null || !((Boolean) this.f61885c.invoke(objInvoke, obj)).booleanValue()) {
            this.f61886d.invoke(objInvoke);
        }
    }
}
