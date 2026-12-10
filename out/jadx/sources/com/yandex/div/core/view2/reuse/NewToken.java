package com.yandex.div.core.view2.reuse;

import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n*\b\u0012\u0004\u0012\u00020\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\n¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/core/view2/reuse/NewToken;", "Lcom/yandex/div/core/view2/reuse/Token;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "item", "", "childIndex", "Lcom/yandex/div/core/view2/reuse/ExistingToken;", "lastExistingParent", "<init>", "(Lcom/yandex/div/internal/core/DivItemBuilderResult;ILcom/yandex/div/core/view2/reuse/ExistingToken;)V", "", "g", "(Ljava/util/List;)Ljava/util/List;", "e", "()Ljava/util/List;", "Lcom/yandex/div/core/view2/reuse/ExistingToken;", "f", "()Lcom/yandex/div/core/view2/reuse/ExistingToken;", "h", "(Lcom/yandex/div/core/view2/reuse/ExistingToken;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class NewToken extends Token {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private ExistingToken lastExistingParent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewToken(DivItemBuilderResult item, int i3, ExistingToken existingToken) {
        super(item, i3);
        Intrinsics.m151744j(item, "item");
        this.lastExistingParent = existingToken;
    }

    /* JADX INFO: renamed from: g */
    private final List m122519g(List list) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            arrayList.add(new NewToken((DivItemBuilderResult) obj, i3, this.lastExistingParent));
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List m122520e() {
        Div div;
        ExpressionResolver expressionResolverM123282d = getItem().m123282d();
        Div divM123281c = getItem().m123281c();
        if (!(divM123281c instanceof Div.Text) && !(divM123281c instanceof Div.Image) && !(divM123281c instanceof Div.GifImage) && !(divM123281c instanceof Div.Separator) && !(divM123281c instanceof Div.Indicator) && !(divM123281c instanceof Div.Slider) && !(divM123281c instanceof Div.Input) && !(divM123281c instanceof Div.Select) && !(divM123281c instanceof Div.Video)) {
            if (divM123281c instanceof Div.Container) {
                return m122519g(DivCollectionExtensionsKt.m123261c(((Div.Container) divM123281c).getValue(), expressionResolverM123282d));
            }
            if (divM123281c instanceof Div.Custom) {
                return m122519g(DivCollectionExtensionsKt.m123277s(DivCollectionExtensionsKt.m123270l(((Div.Custom) divM123281c).getValue()), expressionResolverM123282d));
            }
            if (divM123281c instanceof Div.Grid) {
                return m122519g(DivCollectionExtensionsKt.m123274p(((Div.Grid) divM123281c).getValue(), expressionResolverM123282d));
            }
            if (divM123281c instanceof Div.Gallery) {
                return m122519g(DivCollectionExtensionsKt.m123262d(((Div.Gallery) divM123281c).getValue(), expressionResolverM123282d));
            }
            if (divM123281c instanceof Div.Pager) {
                return m122519g(DivCollectionExtensionsKt.m123263e(((Div.Pager) divM123281c).getValue(), expressionResolverM123282d));
            }
            if (divM123281c instanceof Div.Tabs) {
                return m122519g(DivCollectionExtensionsKt.m123275q(((Div.Tabs) divM123281c).getValue(), expressionResolverM123282d));
            }
            if (!(divM123281c instanceof Div.State)) {
                throw new NoWhenBranchMatchedException();
            }
            DivState.State stateM120771e = DivUtilKt.m120771e(((Div.State) divM123281c).getValue(), expressionResolverM123282d);
            return (stateM120771e == null || (div = stateM120771e.div) == null) ? CollectionsKt.m151042n() : m122519g(CollectionsKt.m151033e(DivCollectionExtensionsKt.m123278t(div, expressionResolverM123282d)));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ExistingToken getLastExistingParent() {
        return this.lastExistingParent;
    }

    /* JADX INFO: renamed from: h */
    public final void m122522h(ExistingToken existingToken) {
        this.lastExistingParent = existingToken;
    }
}
