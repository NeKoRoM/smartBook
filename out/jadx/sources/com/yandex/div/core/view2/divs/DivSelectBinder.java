package com.yandex.div.core.view2.divs;

import android.util.DisplayMetrics;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.expression.variables.TwoWayStringVariableBinder;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivTypefaceResolver;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.animations.UtilsKt;
import com.yandex.div.core.view2.divs.widgets.DivSelectView;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivFontWeight;
import com.yandex.div2.DivSelect;
import com.yandex.div2.DivSizeUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001e\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010!J#\u0010#\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010!J#\u0010$\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010!J#\u0010%\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010!J#\u0010&\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010!J#\u0010'\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010!J/\u0010*\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00100¨\u00061"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivSelectBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivSelect;", "Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/DivTypefaceResolver;", "typefaceResolver", "Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;", "variableBinder", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/DivTypefaceResolver;Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;Lcom/yandex/div/core/view2/errors/ErrorCollectors;)V", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;Lcom/yandex/div2/DivSelect;Lcom/yandex/div/core/view2/BindingContext;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "", "e", "(Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;Lcom/yandex/div2/DivSelect;Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/util/List;", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "Lcom/yandex/div/core/state/DivStatePath;", "path", "l", "(Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;Lcom/yandex/div2/DivSelect;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/errors/ErrorCollector;Lcom/yandex/div/core/state/DivStatePath;)V", "f", "(Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;Lcom/yandex/div2/DivSelect;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", CampaignEx.JSON_KEY_AD_K, "c", "j", "i", "h", "g", "context", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivSelectView;Lcom/yandex/div2/DivSelect;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "Lcom/yandex/div/core/view2/DivTypefaceResolver;", "Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivSelectBinder implements DivViewBinder<DivSelect, DivSelectView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTypefaceResolver typefaceResolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TwoWayStringVariableBinder variableBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    public DivSelectBinder(DivBaseBinder baseBinder, DivTypefaceResolver typefaceResolver, TwoWayStringVariableBinder variableBinder, ErrorCollectors errorCollectors) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(typefaceResolver, "typefaceResolver");
        Intrinsics.m151744j(variableBinder, "variableBinder");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        this.baseBinder = baseBinder;
        this.typefaceResolver = typefaceResolver;
        this.variableBinder = variableBinder;
        this.errorCollectors = errorCollectors;
    }

    /* JADX INFO: renamed from: b */
    private final void m121793b(final DivSelectView divSelectView, final DivSelect divSelect, final BindingContext bindingContext) {
        BaseDivViewExtensionsKt.m121377m0(divSelectView, bindingContext, UtilsKt.m121278e(), null);
        final List<String> listM121795e = m121795e(divSelectView, divSelect, bindingContext.getExpressionResolver());
        divSelectView.setItems(listM121795e);
        divSelectView.setOnItemSelectedListener(new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$applyOptions$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121804b(int i3) {
                divSelectView.setText((CharSequence) listM121795e.get(i3));
                Function1<String, Unit> valueUpdater = divSelectView.getValueUpdater();
                if (valueUpdater != null) {
                    valueUpdater.invoke(((DivSelect.Option) divSelect.options.get(i3)).value.mo124184c(bindingContext.getExpressionResolver()));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121804b(((Number) obj).intValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m121794c(DivSelectView divSelectView, DivSelect divSelect, ExpressionResolver expressionResolver) {
        DivTypefaceResolver divTypefaceResolver = this.typefaceResolver;
        Expression expression = divSelect.fontFamily;
        String str = expression != null ? (String) expression.mo124184c(expressionResolver) : null;
        DivFontWeight divFontWeight = (DivFontWeight) divSelect.fontWeight.mo124184c(expressionResolver);
        Expression expression2 = divSelect.fontWeightValue;
        divSelectView.setTypeface(divTypefaceResolver.m121096a(str, divFontWeight, expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null));
    }

    /* JADX INFO: renamed from: e */
    private final List m121795e(final DivSelectView divSelectView, DivSelect divSelect, ExpressionResolver expressionResolver) {
        final ArrayList arrayList = new ArrayList();
        final int i3 = 0;
        for (Object obj : divSelect.options) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            DivSelect.Option option = (DivSelect.Option) obj;
            Expression expression = option.text;
            if (expression == null) {
                expression = option.value;
            }
            arrayList.add(expression.mo124184c(expressionResolver));
            expression.mo124186f(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$createObservedItemList$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return Unit.f175455a;
                }

                public final void invoke(String it) {
                    Intrinsics.m151744j(it, "it");
                    arrayList.set(i3, it);
                    divSelectView.setItems(arrayList);
                }
            });
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    private final void m121796f(final DivSelectView divSelectView, final DivSelect divSelect, final ExpressionResolver expressionResolver) {
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeFontSize$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121805b(Object obj) {
                int i3;
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                long jLongValue = ((Number) divSelect.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(expressionResolver)).longValue();
                long j3 = jLongValue >> 31;
                if (j3 == 0 || j3 == -1) {
                    i3 = (int) jLongValue;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                    }
                    i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                BaseDivViewExtensionsKt.m121370j(divSelectView, i3, (DivSizeUnit) divSelect.fontSizeUnit.mo124184c(expressionResolver));
                BaseDivViewExtensionsKt.m121380o(divSelectView, ((Number) divSelect.letterSpacing.mo124184c(expressionResolver)).doubleValue(), i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121805b(obj);
                return Unit.f175455a;
            }
        };
        divSelectView.mo120776c(divSelect.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124187g(expressionResolver, function1));
        divSelectView.mo120776c(divSelect.letterSpacing.mo124186f(expressionResolver, function1));
        divSelectView.mo120776c(divSelect.fontSizeUnit.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: g */
    private final void m121797g(final DivSelectView divSelectView, DivSelect divSelect, ExpressionResolver expressionResolver) {
        divSelectView.mo120776c(divSelect.hintColor.mo124187g(expressionResolver, new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeHintColor$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121806b(int i3) {
                divSelectView.setHintTextColor(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121806b(((Number) obj).intValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: h */
    private final void m121798h(final DivSelectView divSelectView, DivSelect divSelect, ExpressionResolver expressionResolver) {
        Expression expression = divSelect.hintText;
        if (expression == null) {
            return;
        }
        divSelectView.mo120776c(expression.mo124187g(expressionResolver, new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeHintText$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String hint) {
                Intrinsics.m151744j(hint, "hint");
                divSelectView.setHint(hint);
            }
        }));
    }

    /* JADX INFO: renamed from: i */
    private final void m121799i(final DivSelectView divSelectView, final DivSelect divSelect, final ExpressionResolver expressionResolver) {
        final Expression expression = divSelect.lineHeight;
        if (expression == null) {
            BaseDivViewExtensionsKt.m121382p(divSelectView, null, (DivSizeUnit) divSelect.fontSizeUnit.mo124184c(expressionResolver));
            return;
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeLineHeight$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121807b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                long jLongValue = ((Number) expression.mo124184c(expressionResolver)).longValue();
                DivSizeUnit divSizeUnit = (DivSizeUnit) divSelect.fontSizeUnit.mo124184c(expressionResolver);
                DivSelectView divSelectView2 = divSelectView;
                Long lValueOf = Long.valueOf(jLongValue);
                DisplayMetrics displayMetrics = divSelectView.getResources().getDisplayMetrics();
                Intrinsics.m151743i(displayMetrics, "resources.displayMetrics");
                divSelectView2.setLineHeight(BaseDivViewExtensionsKt.m121336M0(lValueOf, displayMetrics, divSizeUnit));
                BaseDivViewExtensionsKt.m121382p(divSelectView, Long.valueOf(jLongValue), divSizeUnit);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121807b(obj);
                return Unit.f175455a;
            }
        };
        divSelectView.mo120776c(expression.mo124187g(expressionResolver, function1));
        divSelectView.mo120776c(divSelect.fontSizeUnit.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: j */
    private final void m121800j(final DivSelectView divSelectView, DivSelect divSelect, ExpressionResolver expressionResolver) {
        divSelectView.mo120776c(divSelect.textColor.mo124187g(expressionResolver, new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeTextColor$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121808b(int i3) {
                divSelectView.setTextColor(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121808b(((Number) obj).intValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: k */
    private final void m121801k(final DivSelectView divSelectView, final DivSelect divSelect, final ExpressionResolver expressionResolver) {
        Disposable disposableMo124187g;
        m121794c(divSelectView, divSelect, expressionResolver);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeTypeface$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121809b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133320g.m121794c(divSelectView, divSelect, expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121809b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression = divSelect.fontFamily;
        if (expression != null && (disposableMo124187g = expression.mo124187g(expressionResolver, function1)) != null) {
            divSelectView.mo120776c(disposableMo124187g);
        }
        divSelectView.mo120776c(divSelect.fontWeight.mo124186f(expressionResolver, function1));
        Expression expression2 = divSelect.fontWeightValue;
        divSelectView.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, function1) : null);
    }

    /* JADX INFO: renamed from: l */
    private final void m121802l(final DivSelectView divSelectView, final DivSelect divSelect, BindingContext bindingContext, final ErrorCollector errorCollector, DivStatePath divStatePath) {
        final ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        divSelectView.mo120776c(this.variableBinder.m120482a(bindingContext.getDivView(), divSelect.valueVariable, new TwoWayStringVariableBinder.Callbacks() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeVariable$subscription$1
            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: b */
            public void mo120484b(Function1 valueUpdater) {
                Intrinsics.m151744j(valueUpdater, "valueUpdater");
                divSelectView.setValueUpdater(valueUpdater);
            }

            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo120483a(final String value) {
                CharSequence charSequence;
                Sequence sequenceG0 = CollectionsKt.m151120g0(divSelect.options);
                final ExpressionResolver expressionResolver2 = expressionResolver;
                Iterator f180295a = SequencesKt.m157815r(sequenceG0, new Function1<DivSelect.Option, Boolean>() { // from class: com.yandex.div.core.view2.divs.DivSelectBinder$observeVariable$subscription$1$onVariableChanged$matchingOptionsSequence$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(DivSelect.Option it) {
                        Intrinsics.m151744j(it, "it");
                        return Boolean.valueOf(Intrinsics.m151739e(it.value.mo124184c(expressionResolver2), value));
                    }
                }).getF180295a();
                DivSelectView divSelectView2 = divSelectView;
                if (f180295a.hasNext()) {
                    DivSelect.Option option = (DivSelect.Option) f180295a.next();
                    if (f180295a.hasNext()) {
                        errorCollector.m122381f(new Throwable("Multiple options found with value = \"" + value + "\", selecting first one"));
                    }
                    Expression expression = option.text;
                    if (expression == null) {
                        expression = option.value;
                    }
                    charSequence = (CharSequence) expression.mo124184c(expressionResolver);
                } else {
                    errorCollector.m122381f(new Throwable("No option found with value = \"" + value + '\"'));
                    charSequence = "";
                }
                divSelectView2.setText(charSequence);
            }
        }, divStatePath));
    }

    /* JADX INFO: renamed from: d */
    public void m121803d(BindingContext context, DivSelectView view, DivSelect div, DivStatePath path) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        DivSelect div2 = view.getDiv();
        if (div == div2) {
            return;
        }
        Div2View divView = context.getDivView();
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(divView.getDataTag(), divView.getDivData());
        this.baseBinder.m121553M(context, view, div, div2);
        view.setTextAlignment(5);
        view.setFocusTracker(context.getDivView().getInputFocusTracker());
        m121793b(view, div, context);
        m121802l(view, div, context, errorCollectorM122383a, path);
        m121796f(view, div, expressionResolver);
        m121801k(view, div, expressionResolver);
        m121800j(view, div, expressionResolver);
        m121799i(view, div, expressionResolver);
        m121798h(view, div, expressionResolver);
        m121797g(view, div, expressionResolver);
    }
}
