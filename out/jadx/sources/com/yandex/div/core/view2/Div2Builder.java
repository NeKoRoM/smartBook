package com.yandex.div.core.view2;

import android.view.View;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.expression.ExpressionFallbacksHelperKt;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div.json.ParsingException;
import com.yandex.div2.Div;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/view2/Div2Builder;", "", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Lcom/yandex/div/core/view2/DivBinder;", "viewBinder", "<init>", "(Lcom/yandex/div/core/view2/DivViewCreator;Lcom/yandex/div/core/view2/DivBinder;)V", "Lcom/yandex/div2/Div;", "data", "Lcom/yandex/div/core/view2/BindingContext;", "context", "Lcom/yandex/div/core/state/DivStatePath;", "path", "Landroid/view/View;", "a", "(Lcom/yandex/div2/Div;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/state/DivStatePath;)Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivViewCreator;", "Lcom/yandex/div/core/view2/DivBinder;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class Div2Builder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivBinder viewBinder;

    public Div2Builder(DivViewCreator viewCreator, DivBinder viewBinder) {
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(viewBinder, "viewBinder");
        this.viewCreator = viewCreator;
        this.viewBinder = viewBinder;
    }

    /* JADX INFO: renamed from: a */
    public View m120952a(Div data, BindingContext context, DivStatePath path) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(path, "path");
        View viewM120953b = m120953b(data, context, path);
        try {
            this.viewBinder.m121056b(context, viewM120953b, data, path);
        } catch (ParsingException e3) {
            if (!ExpressionFallbacksHelperKt.m120355b(e3)) {
                throw e3;
            }
        }
        return viewM120953b;
    }

    /* JADX INFO: renamed from: b */
    public View m120953b(Div data, BindingContext context, DivStatePath path) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(path, "path");
        View viewM121133L = this.viewCreator.m121133L(data, context.getExpressionResolver());
        viewM121133L.setLayoutParams(new DivLayoutParams(-1, -2));
        return viewM121133L;
    }
}
