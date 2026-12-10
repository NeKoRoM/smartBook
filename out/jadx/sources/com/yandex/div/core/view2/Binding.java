package com.yandex.div.core.view2;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div2.DivData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/core/view2/Binding;", "", "Lcom/yandex/div/DivDataTag;", "tag", "Lcom/yandex/div2/DivData;", "data", "<init>", "(Lcom/yandex/div/DivDataTag;Lcom/yandex/div2/DivData;)V", "a", "Lcom/yandex/div/DivDataTag;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/DivDataTag;", "Lcom/yandex/div2/DivData;", "()Lcom/yandex/div2/DivData;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class Binding {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivDataTag tag;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivData data;

    public Binding(DivDataTag tag, DivData divData) {
        Intrinsics.m151744j(tag, "tag");
        this.tag = tag;
        this.data = divData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DivData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DivDataTag getTag() {
        return this.tag;
    }
}
