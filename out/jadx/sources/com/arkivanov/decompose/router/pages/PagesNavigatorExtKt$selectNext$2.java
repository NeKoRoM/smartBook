package com.arkivanov.decompose.router.pages;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "C", "Lcom/arkivanov/decompose/router/pages/Pages;", "pages", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/pages/Pages;)Lcom/arkivanov/decompose/router/pages/Pages;"}, m150672k = 3, m150673mv = {1, 9, 0})
@SourceDebugExtension
final class PagesNavigatorExtKt$selectNext$2 extends Lambda implements Function1<Pages<Object>, Pages<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ boolean f61618g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Pages invoke(Pages pages) {
        Intrinsics.m151744j(pages, "pages");
        boolean z2 = this.f61618g;
        if (pages.getItems().isEmpty()) {
            return pages;
        }
        int selectedIndex = pages.getSelectedIndex() + 1;
        if (z2) {
            if (selectedIndex < 0) {
                selectedIndex += pages.getItems().size();
            } else if (selectedIndex > CollectionsKt.m151044p(pages.getItems())) {
                selectedIndex -= pages.getItems().size();
            }
        }
        return Pages.m54961b(pages, null, RangesKt.m151913n(selectedIndex, CollectionsKt.m151043o(pages.getItems())), 1, null);
    }
}
