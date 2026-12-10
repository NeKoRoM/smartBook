package com.arkivanov.decompose.router.slot;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002\"\b\b\u0002\u0010\u0004*\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\n¢\u0006\u0004\b\u000b\u0010\f"}, m150671d2 = {"Lcom/arkivanov/decompose/GenericComponentContext;", "Ctx", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/router/slot/SlotNavigation$Event;", NotificationCompat.CATEGORY_EVENT, "Lcom/arkivanov/decompose/router/slot/SlotNavState;", "newState", "oldState", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/router/slot/SlotNavigation$Event;Lcom/arkivanov/decompose/router/slot/SlotNavState;Lcom/arkivanov/decompose/router/slot/SlotNavState;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ChildSlotFactoryKt$childSlot$10 extends Lambda implements Function3<SlotNavigation.Event<Object>, SlotNavState<Object>, SlotNavState<Object>, Unit> {

    /* JADX INFO: renamed from: g */
    public static final ChildSlotFactoryKt$childSlot$10 f61633g = new ChildSlotFactoryKt$childSlot$10();

    ChildSlotFactoryKt$childSlot$10() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final void m54994b(SlotNavigation.Event event, SlotNavState newState, SlotNavState oldState) {
        Intrinsics.m151744j(event, "event");
        Intrinsics.m151744j(newState, "newState");
        Intrinsics.m151744j(oldState, "oldState");
        event.getOnComplete().invoke(newState.getConfiguration(), oldState.getConfiguration());
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m54994b((SlotNavigation.Event) obj, (SlotNavState) obj2, (SlotNavState) obj3);
        return Unit.f175455a;
    }
}
