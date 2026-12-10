package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.ExperimentalDecomposeApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tJ0\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, m150671d2 = {"Lcom/arkivanov/decompose/router/pages/Pages;", "", "C", "", "items", "", "selectedIndex", "<init>", "(Ljava/util/List;I)V", "()V", "a", "(Ljava/util/List;I)Lcom/arkivanov/decompose/router/pages/Pages;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
public final /* data */ class Pages<C> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List items;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int selectedIndex;

    public Pages() {
        this(CollectionsKt.m151042n(), -1);
    }

    public Pages(List items, int i3) {
        Intrinsics.m151744j(items, "items");
        this.items = items;
        this.selectedIndex = i3;
        if (items.isEmpty()) {
            return;
        }
        int size = items.size();
        if (i3 < 0 || i3 >= size) {
            throw new IllegalArgumentException(("The selectedIndex argument must be with the range: " + CollectionsKt.m151043o(items) + ". Actual: " + i3 + '.').toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Pages m54961b(Pages pages, List list, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = pages.items;
        }
        if ((i4 & 2) != 0) {
            i3 = pages.selectedIndex;
        }
        return pages.m54962a(list, i3);
    }

    /* JADX INFO: renamed from: a */
    public final Pages m54962a(List items, int selectedIndex) {
        Intrinsics.m151744j(items, "items");
        return new Pages(items, selectedIndex);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pages)) {
            return false;
        }
        Pages pages = (Pages) other;
        return Intrinsics.m151739e(this.items, pages.items) && this.selectedIndex == pages.selectedIndex;
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + this.selectedIndex;
    }

    public String toString() {
        return "Pages(items=" + this.items + ", selectedIndex=" + this.selectedIndex + ')';
    }
}
