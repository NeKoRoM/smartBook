package com.yandex.div.core.view2.animations;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivContainer;
import com.yandex.div2.DivCustom;
import com.yandex.div2.DivData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\r*\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u001c\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010 \u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b \u0010!J5\u0010$\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Lcom/yandex/div/core/view2/animations/DivComparator;", "", "<init>", "()V", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "g", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lcom/yandex/div2/DivBase;", "", "h", "(Lcom/yandex/div2/DivBase;)Z", "Lcom/yandex/div2/DivContainer;", "j", "(Lcom/yandex/div2/DivContainer;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivData;", "old", "new", "", "stateId", "oldResolver", "newResolver", "Lcom/yandex/div/core/view2/animations/DivComparatorReporter;", "reporter", "i", "(Lcom/yandex/div2/DivData;Lcom/yandex/div2/DivData;JLcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/animations/DivComparatorReporter;)Z", "c", "(Lcom/yandex/div2/Div;Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/animations/DivComparatorReporter;)Z", "e", "(Lcom/yandex/div2/DivBase;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/animations/DivComparatorReporter;)Z", "oldChildren", "newChildren", "a", "(Ljava/util/List;Ljava/util/List;Lcom/yandex/div/core/view2/animations/DivComparatorReporter;)Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivComparator {

    /* JADX INFO: renamed from: a */
    public static final DivComparator f132722a = new DivComparator();

    private DivComparator() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m121211b(DivComparator divComparator, List list, List list2, DivComparatorReporter divComparatorReporter, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            divComparatorReporter = null;
        }
        return divComparator.m121217a(list, list2, divComparatorReporter);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m121212d(DivComparator divComparator, Div div, Div div2, ExpressionResolver expressionResolver, ExpressionResolver expressionResolver2, DivComparatorReporter divComparatorReporter, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            divComparatorReporter = null;
        }
        return divComparator.m121218c(div, div2, expressionResolver, expressionResolver2, divComparatorReporter);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m121213f(DivComparator divComparator, DivBase divBase, DivBase divBase2, ExpressionResolver expressionResolver, ExpressionResolver expressionResolver2, DivComparatorReporter divComparatorReporter, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            divComparatorReporter = null;
        }
        return divComparator.m121219e(divBase, divBase2, expressionResolver, expressionResolver2, divComparatorReporter);
    }

    /* JADX INFO: renamed from: g */
    private final List m121214g(Div div, ExpressionResolver resolver) {
        if (div instanceof Div.Container) {
            return DivCollectionExtensionsKt.m123261c(((Div.Container) div).getValue(), resolver);
        }
        if (div instanceof Div.Grid) {
            return DivCollectionExtensionsKt.m123274p(((Div.Grid) div).getValue(), resolver);
        }
        if (!(div instanceof Div.Image) && !(div instanceof Div.GifImage) && !(div instanceof Div.Text) && !(div instanceof Div.Separator) && !(div instanceof Div.Gallery) && !(div instanceof Div.Pager) && !(div instanceof Div.Tabs) && !(div instanceof Div.State) && !(div instanceof Div.Custom) && !(div instanceof Div.Input) && !(div instanceof Div.Select) && !(div instanceof Div.Indicator) && !(div instanceof Div.Slider) && !(div instanceof Div.Video)) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: h */
    private final boolean m121215h(DivBase divBase) {
        return (divBase.getTransitionIn() == null && divBase.getTransitionOut() == null && divBase.getTransitionChange() == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m121216j(DivContainer divContainer, ExpressionResolver expressionResolver) {
        return divContainer.orientation.mo124184c(expressionResolver) == DivContainer.Orientation.OVERLAP;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m121217a(List oldChildren, List newChildren, DivComparatorReporter reporter) {
        Intrinsics.m151744j(oldChildren, "oldChildren");
        Intrinsics.m151744j(newChildren, "newChildren");
        if (oldChildren.size() != newChildren.size()) {
            if (reporter != null) {
                reporter.mo121228t();
            }
            return false;
        }
        List<Pair> listY1 = CollectionsKt.m151157y1(oldChildren, newChildren);
        if (!(listY1 instanceof Collection) || !listY1.isEmpty()) {
            for (Pair pair : listY1) {
                if (!f132722a.m121218c(((DivItemBuilderResult) pair.m150681e()).m123281c(), ((DivItemBuilderResult) pair.m150682f()).m123281c(), ((DivItemBuilderResult) pair.m150681e()).m123282d(), ((DivItemBuilderResult) pair.m150682f()).m123282d(), reporter)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m121218c(Div old, Div div, ExpressionResolver oldResolver, ExpressionResolver newResolver, DivComparatorReporter reporter) {
        Intrinsics.m151744j(oldResolver, "oldResolver");
        Intrinsics.m151744j(newResolver, "newResolver");
        if (!Intrinsics.m151739e(old != null ? old.getClass() : null, div != null ? div.getClass() : null)) {
            if (reporter != null) {
                reporter.mo121223f();
            }
            return false;
        }
        if (old == null || div == null || old == div) {
            return true;
        }
        return m121219e(old.m124531d(), div.m124531d(), oldResolver, newResolver, reporter) && m121217a(m121214g(old, oldResolver), m121214g(div, newResolver), reporter);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m121219e(DivBase old, DivBase divBase, ExpressionResolver oldResolver, ExpressionResolver newResolver, DivComparatorReporter reporter) {
        Intrinsics.m151744j(old, "old");
        Intrinsics.m151744j(divBase, "new");
        Intrinsics.m151744j(oldResolver, "oldResolver");
        Intrinsics.m151744j(newResolver, "newResolver");
        if (old.getId() != null && divBase.getId() != null && !Intrinsics.m151739e(old.getId(), divBase.getId()) && (m121215h(old) || m121215h(divBase))) {
            if (reporter != null) {
                reporter.mo121222e();
            }
            return false;
        }
        if ((old instanceof DivCustom) && (divBase instanceof DivCustom) && !Intrinsics.m151739e(((DivCustom) old).customType, ((DivCustom) divBase).customType)) {
            if (reporter != null) {
                reporter.mo121229v();
            }
            return false;
        }
        if (!(old instanceof DivContainer) || !(divBase instanceof DivContainer)) {
            return true;
        }
        DivContainer divContainer = (DivContainer) old;
        DivContainer divContainer2 = (DivContainer) divBase;
        if (m121216j(divContainer, oldResolver) != m121216j(divContainer2, newResolver)) {
            if (reporter != null) {
                reporter.mo121227s();
            }
            return false;
        }
        if (BaseDivViewExtensionsKt.m121371j0(divContainer, oldResolver) == BaseDivViewExtensionsKt.m121371j0(divContainer2, newResolver)) {
            return true;
        }
        if (reporter != null) {
            reporter.mo121226p();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m121220i(DivData old, DivData divData, long stateId, ExpressionResolver oldResolver, ExpressionResolver newResolver, DivComparatorReporter reporter) {
        Object obj;
        Object next;
        Intrinsics.m151744j(divData, "new");
        Intrinsics.m151744j(oldResolver, "oldResolver");
        Intrinsics.m151744j(newResolver, "newResolver");
        if (old == null) {
            if (reporter != null) {
                reporter.mo121224i();
            }
            return false;
        }
        Iterator it = old.states.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DivData.State) next).stateId != stateId);
        DivData.State state = (DivData.State) next;
        for (Object obj2 : divData.states) {
            if (((DivData.State) obj2).stateId == stateId) {
                obj = obj2;
                break;
            }
        }
        DivData.State state2 = (DivData.State) obj;
        if (state == null || state2 == null) {
            if (reporter != null) {
                reporter.mo121225k();
            }
            return false;
        }
        boolean zM121218c = m121218c(state.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, state2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, oldResolver, newResolver, reporter);
        if (zM121218c && reporter != null) {
            reporter.mo121221c();
        }
        return zM121218c;
    }
}
