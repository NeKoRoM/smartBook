package com.arkivanov.decompose.router.slot;

import com.arkivanov.decompose.router.children.NavigationSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00050\u0004:\u0001\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/arkivanov/decompose/router/slot/SlotNavigation;", "C", "", "Lcom/arkivanov/decompose/router/slot/SlotNavigator;", "Lcom/arkivanov/decompose/router/children/NavigationSource;", "Lcom/arkivanov/decompose/router/slot/SlotNavigation$Event;", "Event", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface SlotNavigation<C> extends SlotNavigator<C>, NavigationSource<Event<C>> {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001R6\u0010\u000b\u001a!\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nRK\u0010\u0012\u001a6\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\f8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lcom/arkivanov/decompose/router/slot/SlotNavigation$Event;", "", "C", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "configuration", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function1;", "transformer", "Lkotlin/Function2;", "newConfiguration", "oldConfiguration", "", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "onComplete", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Event<C> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function1 transformer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function2 onComplete;

        /* JADX INFO: renamed from: com.arkivanov.decompose.router.slot.SlotNavigation$Event$1 */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u00012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"", "C", "<anonymous parameter 0>", "<anonymous parameter 1>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
        final class C54151 extends Lambda implements Function2<Object, Object, Unit> {

            /* JADX INFO: renamed from: g */
            public static final C54151 f61649g = new C54151();

            C54151() {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m55008b(Object obj, Object obj2) {
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m55008b(obj, obj2);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Function2 getOnComplete() {
            return this.onComplete;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Function1 getTransformer() {
            return this.transformer;
        }
    }
}
