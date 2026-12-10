package com.arkivanov.decompose.router.stack;

import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.GettingList;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001B7\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R)\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R)\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001c"}, m150671d2 = {"Lcom/arkivanov/decompose/router/stack/ChildStack;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/Child$Created;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "backStack", "<init>", "(Lcom/arkivanov/decompose/Child$Created;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/arkivanov/decompose/Child$Created;", "()Lcom/arkivanov/decompose/Child$Created;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "c", "items", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final /* data */ class ChildStack<C, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Child.Created active;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final List backStack;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List items;

    public ChildStack(Child.Created active, List backStack) {
        Intrinsics.m151744j(active, "active");
        Intrinsics.m151744j(backStack, "backStack");
        this.active = active;
        this.backStack = backStack;
        this.items = new GettingList(backStack.size() + 1, new Function1<Integer, Child.Created<? extends C, ? extends T>>() { // from class: com.arkivanov.decompose.router.stack.ChildStack$items$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Child.Created m55017b(int i3) {
                Child.Created created = (Child.Created) CollectionsKt.m151154x0(this.f61660g.getBackStack(), i3);
                return created == null ? this.f61660g.getActive() : created;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m55017b(((Number) obj).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Child.Created getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getBackStack() {
        return this.backStack;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildStack)) {
            return false;
        }
        ChildStack childStack = (ChildStack) other;
        return Intrinsics.m151739e(this.active, childStack.active) && Intrinsics.m151739e(this.backStack, childStack.backStack);
    }

    public int hashCode() {
        return (this.active.hashCode() * 31) + this.backStack.hashCode();
    }

    public String toString() {
        return "ChildStack(active=" + this.active + ", backStack=" + this.backStack + ')';
    }
}
