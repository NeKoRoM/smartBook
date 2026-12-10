package com.yandex.div.core.downloader;

import com.yandex.div.core.view2.Div2View;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivDownloadCallbacks;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
final class DivDownloadActionHandler$handleAction$callback$1$onFail$1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ DivDownloadCallbacks f131970g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Div2View f131971h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ExpressionResolver f131972i;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m168476invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m168476invoke() {
        List list;
        DivDownloadCallbacks divDownloadCallbacks = this.f131970g;
        if (divDownloadCallbacks == null || (list = divDownloadCallbacks.onFailActions) == null) {
            return;
        }
        Div2View div2View = this.f131971h;
        ExpressionResolver expressionResolver = this.f131972i;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            div2View.m120996b0((DivAction) it.next(), "patch", expressionResolver);
        }
    }
}
