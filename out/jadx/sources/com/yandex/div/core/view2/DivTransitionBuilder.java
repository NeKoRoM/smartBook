package com.yandex.div.core.view2;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.view2.animations.Fade;
import com.yandex.div.core.view2.animations.Scale;
import com.yandex.div.core.view2.animations.Slide;
import com.yandex.div.core.view2.animations.TransitionsKt;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAnimationInterpolator;
import com.yandex.div2.DivAppearanceTransition;
import com.yandex.div2.DivChangeTransition;
import com.yandex.div2.DivDimension;
import com.yandex.div2.DivSlideTransition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes4.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u0011\u0010\u0010J+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u0012\u0010\u0010J#\u0010\u0016\u001a\u00020\u000e*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0014*\u00020\u0018H\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u000e*\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000bH\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010#\u001a\u00020\"2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010$J+\u0010&\u001a\u0004\u0018\u00010\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u0014\u0010,\u001a\u00020)8RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, m150671d2 = {"Lcom/yandex/div/core/view2/DivTransitionBuilder;", "", "Landroid/content/Context;", "context", "Lcom/yandex/div/core/view2/DivViewIdProvider;", "viewIdProvider", "<init>", "(Landroid/content/Context;Lcom/yandex/div/core/view2/DivViewIdProvider;)V", "Lkotlin/sequences/Sequence;", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "itemSequence", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "Landroidx/transition/Transition;", "c", "(Lkotlin/sequences/Sequence;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivAppearanceTransition;", "", "transitionMode", "g", "(Lcom/yandex/div2/DivAppearanceTransition;ILcom/yandex/div/json/expressions/ExpressionResolver;)Landroidx/transition/Transition;", "Lcom/yandex/div2/DivSlideTransition$Edge;", "i", "(Lcom/yandex/div2/DivSlideTransition$Edge;)I", "Lcom/yandex/div2/DivChangeTransition;", "h", "(Lcom/yandex/div2/DivChangeTransition;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroidx/transition/Transition;", "from", "to", "fromResolver", "toResolver", "Landroidx/transition/TransitionSet;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/sequences/Sequence;Lkotlin/sequences/Sequence;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroidx/transition/TransitionSet;", "divAppearanceTransition", "e", "Landroid/content/Context;", "Lcom/yandex/div/core/view2/DivViewIdProvider;", "Landroid/util/DisplayMetrics;", "f", "()Landroid/util/DisplayMetrics;", "displayMetrics", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivTransitionBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivViewIdProvider viewIdProvider;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132631a;

        static {
            int[] iArr = new int[DivSlideTransition.Edge.values().length];
            try {
                iArr[DivSlideTransition.Edge.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivSlideTransition.Edge.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivSlideTransition.Edge.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivSlideTransition.Edge.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f132631a = iArr;
        }
    }

    public DivTransitionBuilder(Context context, DivViewIdProvider viewIdProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(viewIdProvider, "viewIdProvider");
        this.context = context;
        this.viewIdProvider = viewIdProvider;
    }

    /* JADX INFO: renamed from: a */
    private List m121087a(Sequence itemSequence, ExpressionResolver resolver) {
        ArrayList arrayList = new ArrayList();
        Iterator f180295a = itemSequence.getF180295a();
        while (f180295a.hasNext()) {
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) f180295a.next();
            String id = divItemBuilderResult.m123281c().m124531d().getId();
            DivChangeTransition transitionChange = divItemBuilderResult.m123281c().m124531d().getTransitionChange();
            if (id != null && transitionChange != null) {
                Transition transitionM121092h = m121092h(transitionChange, resolver);
                transitionM121092h.mo41000b(this.viewIdProvider.m121143a(id));
                arrayList.add(transitionM121092h);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private List m121088b(Sequence itemSequence, ExpressionResolver resolver) {
        ArrayList arrayList = new ArrayList();
        Iterator f180295a = itemSequence.getF180295a();
        while (f180295a.hasNext()) {
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) f180295a.next();
            String id = divItemBuilderResult.m123281c().m124531d().getId();
            DivAppearanceTransition transitionIn = divItemBuilderResult.m123281c().m124531d().getTransitionIn();
            if (id != null && transitionIn != null) {
                Transition transitionM121091g = m121091g(transitionIn, 1, resolver);
                transitionM121091g.mo41000b(this.viewIdProvider.m121143a(id));
                arrayList.add(transitionM121091g);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private List m121089c(Sequence itemSequence, ExpressionResolver resolver) {
        ArrayList arrayList = new ArrayList();
        Iterator f180295a = itemSequence.getF180295a();
        while (f180295a.hasNext()) {
            DivItemBuilderResult divItemBuilderResult = (DivItemBuilderResult) f180295a.next();
            String id = divItemBuilderResult.m123281c().m124531d().getId();
            DivAppearanceTransition transitionOut = divItemBuilderResult.m123281c().m124531d().getTransitionOut();
            if (id != null && transitionOut != null) {
                Transition transitionM121091g = m121091g(transitionOut, 2, resolver);
                transitionM121091g.mo41000b(this.viewIdProvider.m121143a(id));
                arrayList.add(transitionM121091g);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    private DisplayMetrics m121090f() {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "context.resources.displayMetrics");
        return displayMetrics;
    }

    /* JADX INFO: renamed from: g */
    private Transition m121091g(DivAppearanceTransition divAppearanceTransition, int i3, ExpressionResolver expressionResolver) {
        if (divAppearanceTransition instanceof DivAppearanceTransition.Set) {
            TransitionSet transitionSet = new TransitionSet();
            Iterator it = ((DivAppearanceTransition.Set) divAppearanceTransition).getValue().items.iterator();
            while (it.hasNext()) {
                Transition transitionM121091g = m121091g((DivAppearanceTransition) it.next(), i3, expressionResolver);
                transitionSet.mo41011k0(Math.max(transitionSet.m41028x(), transitionM121091g.m40987H() + transitionM121091g.m41028x()));
                transitionSet.m41063v0(transitionM121091g);
            }
            return transitionSet;
        }
        if (divAppearanceTransition instanceof DivAppearanceTransition.Fade) {
            DivAppearanceTransition.Fade fade = (DivAppearanceTransition.Fade) divAppearanceTransition;
            Fade fade2 = new Fade((float) ((Number) fade.getValue().alpha.mo124184c(expressionResolver)).doubleValue());
            fade2.m41113z0(i3);
            fade2.mo41011k0(((Number) fade.getValue().getDuration().mo124184c(expressionResolver)).longValue());
            fade2.mo41020p0(((Number) fade.getValue().getStartDelay().mo124184c(expressionResolver)).longValue());
            fade2.mo41014m0(DivUtilKt.m120769c((DivAnimationInterpolator) fade.getValue().getInterpolator().mo124184c(expressionResolver)));
            return fade2;
        }
        if (divAppearanceTransition instanceof DivAppearanceTransition.Scale) {
            DivAppearanceTransition.Scale scale = (DivAppearanceTransition.Scale) divAppearanceTransition;
            Scale scale2 = new Scale((float) ((Number) scale.getValue().scale.mo124184c(expressionResolver)).doubleValue(), (float) ((Number) scale.getValue().pivotX.mo124184c(expressionResolver)).doubleValue(), (float) ((Number) scale.getValue().pivotY.mo124184c(expressionResolver)).doubleValue());
            scale2.m41113z0(i3);
            scale2.mo41011k0(((Number) scale.getValue().getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DURATION java.lang.String().mo124184c(expressionResolver)).longValue());
            scale2.mo41020p0(((Number) scale.getValue().getStartDelay().mo124184c(expressionResolver)).longValue());
            scale2.mo41014m0(DivUtilKt.m120769c((DivAnimationInterpolator) scale.getValue().getInterpolator().mo124184c(expressionResolver)));
            return scale2;
        }
        if (!(divAppearanceTransition instanceof DivAppearanceTransition.Slide)) {
            throw new NoWhenBranchMatchedException();
        }
        DivAppearanceTransition.Slide slide = (DivAppearanceTransition.Slide) divAppearanceTransition;
        DivDimension divDimension = slide.getValue().distance;
        Slide slide2 = new Slide(divDimension != null ? BaseDivViewExtensionsKt.m121318D0(divDimension, m121090f(), expressionResolver) : -1, m121093i((DivSlideTransition.Edge) slide.getValue().edge.mo124184c(expressionResolver)));
        slide2.m41113z0(i3);
        slide2.mo41011k0(((Number) slide.getValue().getDuration().mo124184c(expressionResolver)).longValue());
        slide2.mo41020p0(((Number) slide.getValue().getStartDelay().mo124184c(expressionResolver)).longValue());
        slide2.mo41014m0(DivUtilKt.m120769c((DivAnimationInterpolator) slide.getValue().getInterpolator().mo124184c(expressionResolver)));
        return slide2;
    }

    /* JADX INFO: renamed from: h */
    private Transition m121092h(DivChangeTransition divChangeTransition, ExpressionResolver expressionResolver) {
        if (divChangeTransition instanceof DivChangeTransition.Set) {
            TransitionSet transitionSet = new TransitionSet();
            Iterator it = ((DivChangeTransition.Set) divChangeTransition).getValue().items.iterator();
            while (it.hasNext()) {
                transitionSet.m41063v0(m121092h((DivChangeTransition) it.next(), expressionResolver));
            }
            return transitionSet;
        }
        if (!(divChangeTransition instanceof DivChangeTransition.Bounds)) {
            throw new NoWhenBranchMatchedException();
        }
        ChangeBounds changeBounds = new ChangeBounds();
        DivChangeTransition.Bounds bounds = (DivChangeTransition.Bounds) divChangeTransition;
        changeBounds.mo41011k0(((Number) bounds.getValue().getCom.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DURATION java.lang.String().mo124184c(expressionResolver)).longValue());
        changeBounds.mo41020p0(((Number) bounds.getValue().getStartDelay().mo124184c(expressionResolver)).longValue());
        changeBounds.mo41014m0(DivUtilKt.m120769c((DivAnimationInterpolator) bounds.getValue().getInterpolator().mo124184c(expressionResolver)));
        return changeBounds;
    }

    /* JADX INFO: renamed from: i */
    private int m121093i(DivSlideTransition.Edge edge) {
        int i3 = WhenMappings.f132631a[edge.ordinal()];
        if (i3 == 1) {
            return 3;
        }
        if (i3 == 2) {
            return 48;
        }
        if (i3 == 3) {
            return 5;
        }
        if (i3 == 4) {
            return 80;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public TransitionSet m121094d(Sequence from, Sequence to, ExpressionResolver fromResolver, ExpressionResolver toResolver) {
        Intrinsics.m151744j(fromResolver, "fromResolver");
        Intrinsics.m151744j(toResolver, "toResolver");
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.m41058E0(0);
        if (from != null) {
            TransitionsKt.m121273a(transitionSet, m121089c(from, fromResolver));
        }
        if (from != null && to != null) {
            TransitionsKt.m121273a(transitionSet, m121087a(from, fromResolver));
        }
        if (to != null) {
            TransitionsKt.m121273a(transitionSet, m121088b(to, toResolver));
        }
        return transitionSet;
    }

    /* JADX INFO: renamed from: e */
    public Transition m121095e(DivAppearanceTransition divAppearanceTransition, int transitionMode, ExpressionResolver resolver) {
        Intrinsics.m151744j(resolver, "resolver");
        if (divAppearanceTransition == null) {
            return null;
        }
        return m121091g(divAppearanceTransition, transitionMode, resolver);
    }
}
