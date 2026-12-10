package com.yandex.div.core.tooltip;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.util.SafePopupWindow;
import com.yandex.div2.Div;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\f\u0010\u001a\"\u0004\b\u0018\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/core/tooltip/TooltipData;", "", "Lcom/yandex/div/core/util/SafePopupWindow;", "popupWindow", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/DivPreloader$Ticket;", "ticket", "", "dismissed", "<init>", "(Lcom/yandex/div/core/util/SafePopupWindow;Lcom/yandex/div2/Div;Lcom/yandex/div/core/DivPreloader$Ticket;Z)V", "a", "Lcom/yandex/div/core/util/SafePopupWindow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/core/util/SafePopupWindow;", "Lcom/yandex/div2/Div;", "getDiv", "()Lcom/yandex/div2/Div;", "c", "Lcom/yandex/div/core/DivPreloader$Ticket;", "()Lcom/yandex/div/core/DivPreloader$Ticket;", "e", "(Lcom/yandex/div/core/DivPreloader$Ticket;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Z", "(Z)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
final class TooltipData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SafePopupWindow popupWindow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Div div;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private DivPreloader.Ticket ticket;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean dismissed;

    public TooltipData(SafePopupWindow popupWindow, Div div, DivPreloader.Ticket ticket, boolean z2) {
        Intrinsics.m151744j(popupWindow, "popupWindow");
        Intrinsics.m151744j(div, "div");
        this.popupWindow = popupWindow;
        this.div = div;
        this.ticket = ticket;
        this.dismissed = z2;
    }

    public /* synthetic */ TooltipData(SafePopupWindow safePopupWindow, Div div, DivPreloader.Ticket ticket, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(safePopupWindow, div, (i3 & 4) != 0 ? null : ticket, (i3 & 8) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDismissed() {
        return this.dismissed;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SafePopupWindow getPopupWindow() {
        return this.popupWindow;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DivPreloader.Ticket getTicket() {
        return this.ticket;
    }

    /* JADX INFO: renamed from: d */
    public final void m120708d(boolean z2) {
        this.dismissed = z2;
    }

    /* JADX INFO: renamed from: e */
    public final void m120709e(DivPreloader.Ticket ticket) {
        this.ticket = ticket;
    }
}
