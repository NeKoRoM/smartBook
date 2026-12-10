package com.yandex.div.core.view2.reuse;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div2.Div;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\f\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/Token;", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "item", "", "childIndex", "<init>", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;I)V", "a", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/yandex/div/internal/core/DivItemBuilderResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "divHash", "Lcom/yandex/div2/Div;", "Lcom/yandex/div2/Div;", "()Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class Token {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivItemBuilderResult item;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int childIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int divHash;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Div div;

    public Token(DivItemBuilderResult item, int i3) {
        Intrinsics.m151744j(item, "item");
        this.item = item;
        this.childIndex = i3;
        this.divHash = item.m123281c().m124530b();
        this.div = item.m123281c();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getChildIndex() {
        return this.childIndex;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Div getDiv() {
        return this.div;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getDivHash() {
        return this.divHash;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DivItemBuilderResult getItem() {
        return this.item;
    }
}
