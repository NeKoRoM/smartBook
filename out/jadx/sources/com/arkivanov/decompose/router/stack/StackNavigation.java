package com.arkivanov.decompose.router.stack;

import com.arkivanov.decompose.router.children.NavigationSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00050\u0004:\u0001\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/arkivanov/decompose/router/stack/StackNavigation;", "C", "", "Lcom/arkivanov/decompose/router/stack/StackNavigator;", "Lcom/arkivanov/decompose/router/children/NavigationSource;", "Lcom/arkivanov/decompose/router/stack/StackNavigation$Event;", "Event", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface StackNavigation<C> extends StackNavigator<C>, NavigationSource<Event<C>> {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001B|\u0012-\u0010\b\u001a)\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003\u0012D\b\u0002\u0010\r\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fR>\u0010\b\u001a)\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013RS\u0010\r\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/arkivanov/decompose/router/stack/StackNavigation$Event;", "", "C", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "stack", "transformer", "Lkotlin/Function2;", "newStack", "oldStack", "", "onComplete", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Event<C> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Function1 transformer;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function2 onComplete;

        /* JADX INFO: renamed from: com.arkivanov.decompose.router.stack.StackNavigation$Event$1 */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", "C", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Ljava/util/List;)V"}, m150672k = 3, m150673mv = {1, 9, 0})
        final class C54171 extends Lambda implements Function2<List<Object>, List<Object>, Unit> {

            /* JADX INFO: renamed from: g */
            public static final C54171 f61678g = new C54171();

            C54171() {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m55036b(List list, List list2) {
                Intrinsics.m151744j(list, "<anonymous parameter 0>");
                Intrinsics.m151744j(list2, "<anonymous parameter 1>");
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m55036b((List) obj, (List) obj2);
                return Unit.f175455a;
            }
        }

        public Event(Function1 transformer, Function2 onComplete) {
            Intrinsics.m151744j(transformer, "transformer");
            Intrinsics.m151744j(onComplete, "onComplete");
            this.transformer = transformer;
            this.onComplete = onComplete;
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
