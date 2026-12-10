package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.ExperimentalDecomposeApi;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001B)\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0019"}, m150671d2 = {"Lcom/arkivanov/decompose/router/pages/ChildPages;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/arkivanov/decompose/Child;", "items", "", "selectedIndex", "<init>", "(Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
public final /* data */ class ChildPages<C, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final List items;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int selectedIndex;

    public ChildPages(List items, int i3) {
        Intrinsics.m151744j(items, "items");
        this.items = items;
        this.selectedIndex = i3;
        if (items.isEmpty()) {
            return;
        }
        int size = items.size();
        if (i3 < 0 || i3 >= size) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildPages)) {
            return false;
        }
        ChildPages childPages = (ChildPages) other;
        return Intrinsics.m151739e(this.items, childPages.items) && this.selectedIndex == childPages.selectedIndex;
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + this.selectedIndex;
    }

    public String toString() {
        return "ChildPages(items=" + this.items + ", selectedIndex=" + this.selectedIndex + ')';
    }
}
