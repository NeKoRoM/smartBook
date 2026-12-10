package com.yandex.div.core.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div2/Div;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/core/util/DivTreeWalk;", "c", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/util/DivTreeWalk;", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivTreeWalkKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final List m120765b(Div div, ExpressionResolver expressionResolver) {
        if (!(div instanceof Div.Text) && !(div instanceof Div.Image) && !(div instanceof Div.GifImage) && !(div instanceof Div.Separator) && !(div instanceof Div.Indicator) && !(div instanceof Div.Slider) && !(div instanceof Div.Input) && !(div instanceof Div.Custom) && !(div instanceof Div.Select) && !(div instanceof Div.Video)) {
            if (div instanceof Div.Container) {
                return DivCollectionExtensionsKt.m123261c(((Div.Container) div).getValue(), expressionResolver);
            }
            if (div instanceof Div.Grid) {
                return DivCollectionExtensionsKt.m123274p(((Div.Grid) div).getValue(), expressionResolver);
            }
            if (div instanceof Div.Gallery) {
                return DivCollectionExtensionsKt.m123262d(((Div.Gallery) div).getValue(), expressionResolver);
            }
            if (div instanceof Div.Pager) {
                return DivCollectionExtensionsKt.m123263e(((Div.Pager) div).getValue(), expressionResolver);
            }
            if (div instanceof Div.Tabs) {
                return DivCollectionExtensionsKt.m123275q(((Div.Tabs) div).getValue(), expressionResolver);
            }
            if (div instanceof Div.State) {
                return DivCollectionExtensionsKt.m123276r(((Div.State) div).getValue(), expressionResolver);
            }
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: c */
    public static final DivTreeWalk m120766c(Div div, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        return new DivTreeWalk(div, resolver);
    }
}
