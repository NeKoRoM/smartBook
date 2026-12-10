package com.arkivanov.decompose.router.slot;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\n¢\u0006\u0004\b\t\u0010\n"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/slot/SlotNavState;", "state", "Lcom/arkivanov/decompose/router/slot/SlotNavigation$Event;", NotificationCompat.CATEGORY_EVENT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/slot/SlotNavState;Lcom/arkivanov/decompose/router/slot/SlotNavigation$Event;)Lcom/arkivanov/decompose/router/slot/SlotNavState;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildSlotFactoryKt$childSlot$8 extends Lambda implements Function2<SlotNavState<Object>, SlotNavigation.Event<Object>, SlotNavState<Object>> {

    /* JADX INFO: renamed from: g */
    public static final ChildSlotFactoryKt$childSlot$8 f61642g = new ChildSlotFactoryKt$childSlot$8();

    ChildSlotFactoryKt$childSlot$8() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SlotNavState invoke(SlotNavState state, SlotNavigation.Event event) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(event, "event");
        return new SlotNavState(event.getTransformer().invoke(state.getConfiguration()));
    }
}
