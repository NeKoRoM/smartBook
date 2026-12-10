package com.yandex.div.core.actions;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.internal.KLog;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.DivActionTyped;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u001c\b\u0007\u0012\u0011\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/actions/DivActionTypedHandlerCombiner;", "", "", "Lcom/yandex/div/core/actions/DivActionTypedHandler;", "Lkotlin/jvm/JvmSuppressWildcards;", "handlers", "<init>", "(Ljava/util/Set;)V", "Lcom/yandex/div2/DivActionTyped;", "action", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "a", "(Lcom/yandex/div2/DivActionTyped;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivActionTypedHandlerCombiner {

    /* JADX INFO: renamed from: b */
    private static final Companion f131854b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set handlers;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/actions/DivActionTypedHandlerCombiner$Companion;", "", "()V", "TAG", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DivActionTypedHandlerCombiner(Set handlers) {
        Intrinsics.m151744j(handlers, "handlers");
        this.handlers = handlers;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m120127a(DivActionTyped action, Div2View div2View, ExpressionResolver resolver) {
        Object next;
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(div2View, "div2View");
        Intrinsics.m151744j(resolver, "resolver");
        Iterator it = this.handlers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((DivActionTypedHandler) next).mo120105a(action, div2View, resolver));
        boolean z2 = next != null;
        if (!z2) {
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.DEBUG)) {
                kLog.m123250b(3, "DivTypedActionHandlerCombiner", "Unexpected " + action.getClass() + " was not handled");
            }
        }
        return z2;
    }
}
