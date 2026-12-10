package com.arkivanov.decompose.router.pages;

import com.arkivanov.decompose.router.children.ChildNavState;
import com.arkivanov.decompose.router.children.NavState;
import com.arkivanov.decompose.router.children.SimpleChildNavState;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BD\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012-\u0010\f\u001a)\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJW\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042/\b\u0002\u0010\f\u001a)\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u000b0\u0006HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR;\u0010\f\u001a)\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u000b0\u00068\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR&\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 0\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001a\u0010#¨\u0006%"}, m150671d2 = {"Lcom/arkivanov/decompose/router/pages/PagesNavState;", "", "C", "Lcom/arkivanov/decompose/router/children/NavState;", "Lcom/arkivanov/decompose/router/pages/Pages;", "pages", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "index", "Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "pageStatus", "<init>", "(Lcom/arkivanov/decompose/router/pages/Pages;Lkotlin/jvm/functions/Function2;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/pages/Pages;Lkotlin/jvm/functions/Function2;)Lcom/arkivanov/decompose/router/pages/PagesNavState;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/arkivanov/decompose/router/pages/Pages;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/arkivanov/decompose/router/pages/Pages;", "Lkotlin/jvm/functions/Function2;", "", "Lcom/arkivanov/decompose/router/children/ChildNavState;", "c", "Ljava/util/List;", "()Ljava/util/List;", "children", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* data */ class PagesNavState<C> implements NavState<C> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Pages pages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Function2 pageStatus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List children;

    public PagesNavState(Pages pages, Function2 pageStatus) {
        Intrinsics.m151744j(pages, "pages");
        Intrinsics.m151744j(pageStatus, "pageStatus");
        this.pages = pages;
        this.pageStatus = pageStatus;
        int size = pages.getItems().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new SimpleChildNavState(this.pages.getItems().get(i3), (ChildNavState.Status) this.pageStatus.invoke(Integer.valueOf(i3), this.pages)));
        }
        this.children = arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ PagesNavState m54965c(PagesNavState pagesNavState, Pages pages, Function2 function2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            pages = pagesNavState.pages;
        }
        if ((i3 & 2) != 0) {
            function2 = pagesNavState.pageStatus;
        }
        return pagesNavState.m54966b(pages, function2);
    }

    @Override // com.arkivanov.decompose.router.children.NavState
    /* JADX INFO: renamed from: a, reason: from getter */
    public List getChildren() {
        return this.children;
    }

    /* JADX INFO: renamed from: b */
    public final PagesNavState m54966b(Pages pages, Function2 pageStatus) {
        Intrinsics.m151744j(pages, "pages");
        Intrinsics.m151744j(pageStatus, "pageStatus");
        return new PagesNavState(pages, pageStatus);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Pages getPages() {
        return this.pages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PagesNavState)) {
            return false;
        }
        PagesNavState pagesNavState = (PagesNavState) other;
        return Intrinsics.m151739e(this.pages, pagesNavState.pages) && Intrinsics.m151739e(this.pageStatus, pagesNavState.pageStatus);
    }

    public int hashCode() {
        return (this.pages.hashCode() * 31) + this.pageStatus.hashCode();
    }

    public String toString() {
        return "PagesNavState(pages=" + this.pages + ", pageStatus=" + this.pageStatus + ')';
    }
}
