package com.yandex.div.core.actions;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivActionArrayInsertValue;
import com.yandex.div2.DivActionArrayRemoveValue;
import com.yandex.div2.DivActionArraySetValue;
import com.yandex.div2.DivActionTyped;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/core/actions/DivActionTypedArrayMutationHandler;", "Lcom/yandex/div/core/actions/DivActionTypedHandler;", "<init>", "()V", "Lcom/yandex/div2/DivActionArrayInsertValue;", "action", "Lcom/yandex/div/core/view2/Div2View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivActionArrayInsertValue;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/DivActionArrayRemoveValue;", "c", "(Lcom/yandex/div2/DivActionArrayRemoveValue;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/DivActionArraySetValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivActionArraySetValue;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/DivActionTyped;", "", "a", "(Lcom/yandex/div2/DivActionTyped;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivActionTypedArrayMutationHandler implements DivActionTypedHandler {
    /* JADX INFO: renamed from: b */
    private final void m120102b(DivActionArrayInsertValue action, final Div2View view, ExpressionResolver resolver) {
        final String str = (String) action.variableName.mo124184c(resolver);
        Expression expression = action.index;
        final Integer numValueOf = expression != null ? Integer.valueOf((int) ((Number) expression.mo124184c(resolver)).longValue()) : null;
        final Object objM120134b = DivActionTypedUtilsKt.m120134b(action.value, resolver);
        DivActionTypedArrayMutationHandlerKt.m120116d(view, str, resolver, new Function1<JSONArray, JSONArray>() { // from class: com.yandex.div.core.actions.DivActionTypedArrayMutationHandler$handle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JSONArray invoke(JSONArray array) {
                Intrinsics.m151744j(array, "array");
                int length = array.length();
                Integer num = numValueOf;
                if (num == null || num.intValue() == length) {
                    final Object obj = objM120134b;
                    return DivActionTypedArrayMutationHandlerKt.m120115c(array, new Function1<List<Object>, Unit>() { // from class: com.yandex.div.core.actions.DivActionTypedArrayMutationHandler$handle$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m120107b(List mutate) {
                            Intrinsics.m151744j(mutate, "$this$mutate");
                            mutate.add(obj);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m120107b((List) obj2);
                            return Unit.f175455a;
                        }
                    });
                }
                if (RangesKt.m151920u(0, length).m151882m(num.intValue())) {
                    final Integer num2 = numValueOf;
                    final Object obj2 = objM120134b;
                    return DivActionTypedArrayMutationHandlerKt.m120115c(array, new Function1<List<Object>, Unit>() { // from class: com.yandex.div.core.actions.DivActionTypedArrayMutationHandler$handle$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m120108b(List mutate) {
                            Intrinsics.m151744j(mutate, "$this$mutate");
                            mutate.add(num2.intValue(), obj2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                            m120108b((List) obj3);
                            return Unit.f175455a;
                        }
                    });
                }
                DivActionTypedUtilsKt.m120135c(view, new IndexOutOfBoundsException("Index out of bound (" + numValueOf + ") for mutation " + str + " (" + length + ')'));
                return array;
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final void m120103c(DivActionArrayRemoveValue action, final Div2View view, ExpressionResolver resolver) {
        final String str = (String) action.variableName.mo124184c(resolver);
        final int iLongValue = (int) ((Number) action.index.mo124184c(resolver)).longValue();
        DivActionTypedArrayMutationHandlerKt.m120116d(view, str, resolver, new Function1<JSONArray, JSONArray>() { // from class: com.yandex.div.core.actions.DivActionTypedArrayMutationHandler$handle$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JSONArray invoke(JSONArray array) {
                Intrinsics.m151744j(array, "array");
                int length = array.length();
                final int i3 = iLongValue;
                if (i3 >= 0 && i3 < length) {
                    return DivActionTypedArrayMutationHandlerKt.m120115c(array, new Function1<List<Object>, Unit>() { // from class: com.yandex.div.core.actions.DivActionTypedArrayMutationHandler$handle$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m120110b(List mutate) {
                            Intrinsics.m151744j(mutate, "$this$mutate");
                            mutate.remove(i3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m120110b((List) obj);
                            return Unit.f175455a;
                        }
                    });
                }
                DivActionTypedUtilsKt.m120135c(view, new IndexOutOfBoundsException("Index out of bound (" + iLongValue + ") for mutation " + str + " (" + length + ')'));
                return array;
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private final void m120104d(DivActionArraySetValue action, final Div2View view, ExpressionResolver resolver) {
        final String str = (String) action.variableName.mo124184c(resolver);
        final int iLongValue = (int) ((Number) action.index.mo124184c(resolver)).longValue();
        final Object objM120134b = DivActionTypedUtilsKt.m120134b(action.value, resolver);
        DivActionTypedArrayMutationHandlerKt.m120116d(view, str, resolver, new Function1<JSONArray, JSONArray>() { // from class: com.yandex.div.core.actions.DivActionTypedArrayMutationHandler$handle$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JSONArray invoke(JSONArray array) {
                Intrinsics.m151744j(array, "array");
                int length = array.length();
                final int i3 = iLongValue;
                if (i3 >= 0 && i3 < length) {
                    final Object obj = objM120134b;
                    return DivActionTypedArrayMutationHandlerKt.m120115c(array, new Function1<List<Object>, Unit>() { // from class: com.yandex.div.core.actions.DivActionTypedArrayMutationHandler$handle$3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m120112b(List mutate) {
                            Intrinsics.m151744j(mutate, "$this$mutate");
                            mutate.set(i3, obj);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m120112b((List) obj2);
                            return Unit.f175455a;
                        }
                    });
                }
                DivActionTypedUtilsKt.m120135c(view, new IndexOutOfBoundsException("Index out of bound (" + iLongValue + ") for mutation " + str + " (" + length + ')'));
                return array;
            }
        });
    }

    @Override // com.yandex.div.core.actions.DivActionTypedHandler
    /* JADX INFO: renamed from: a */
    public boolean mo120105a(DivActionTyped action, Div2View view, ExpressionResolver resolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        if (action instanceof DivActionTyped.ArrayInsertValue) {
            m120102b(((DivActionTyped.ArrayInsertValue) action).getValue(), view, resolver);
            return true;
        }
        if (action instanceof DivActionTyped.ArrayRemoveValue) {
            m120103c(((DivActionTyped.ArrayRemoveValue) action).getValue(), view, resolver);
            return true;
        }
        if (!(action instanceof DivActionTyped.ArraySetValue)) {
            return false;
        }
        m120104d(((DivActionTyped.ArraySetValue) action).getValue(), view, resolver);
        return true;
    }
}
