package com.arkivanov.decompose.router.slot;

import com.arkivanov.decompose.Child;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\n\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u0007H\n¢\u0006\u0004\b\u000b\u0010\f"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/slot/SlotNavState;", "<anonymous parameter 0>", "", "Lcom/arkivanov/decompose/Child;", "children", "Lcom/arkivanov/decompose/router/slot/ChildSlot;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/slot/SlotNavState;Ljava/util/List;)Lcom/arkivanov/decompose/router/slot/ChildSlot;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildSlotFactoryKt$childSlot$9 extends Lambda implements Function2<SlotNavState<Object>, List<? extends Child<Object, Object>>, ChildSlot<Object, Object>> {

    /* JADX INFO: renamed from: g */
    public static final ChildSlotFactoryKt$childSlot$9 f61643g = new ChildSlotFactoryKt$childSlot$9();

    ChildSlotFactoryKt$childSlot$9() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ChildSlot invoke(SlotNavState slotNavState, List children) {
        Intrinsics.m151744j(slotNavState, "<anonymous parameter 0>");
        Intrinsics.m151744j(children, "children");
        Object objW0 = CollectionsKt.m151152w0(children);
        return new ChildSlot(objW0 instanceof Child.Created ? (Child.Created) objW0 : null);
    }
}
