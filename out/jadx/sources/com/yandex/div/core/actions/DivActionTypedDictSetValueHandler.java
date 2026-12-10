package com.yandex.div.core.actions;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.data.Variable;
import com.yandex.div.internal.core.VariableMutationHandler;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivActionDictSetValue;
import com.yandex.div2.DivActionTyped;
import com.yandex.div2.DivTypedValue;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Singleton
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div/core/actions/DivActionTypedDictSetValueHandler;", "Lcom/yandex/div/core/actions/DivActionTypedHandler;", "<init>", "()V", "Lcom/yandex/div2/DivActionDictSetValue;", "action", "Lcom/yandex/div/core/view2/Div2View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivActionDictSetValue;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/DivActionTyped;", "", "a", "(Lcom/yandex/div2/DivActionTyped;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivActionTypedDictSetValueHandler implements DivActionTypedHandler {
    /* JADX INFO: renamed from: b */
    private final void m120122b(DivActionDictSetValue action, final Div2View view, ExpressionResolver resolver) {
        String str = (String) action.variableName.mo124184c(resolver);
        final String str2 = (String) action.com.ironsource.v8.h.W java.lang.String.mo124184c(resolver);
        DivTypedValue divTypedValue = action.value;
        final Object objM120134b = divTypedValue != null ? DivActionTypedUtilsKt.m120134b(divTypedValue, resolver) : null;
        VariableMutationHandler.INSTANCE.m123291c(view, str, resolver, new Function1<Variable, Variable>() { // from class: com.yandex.div.core.actions.DivActionTypedDictSetValueHandler$handleSetValue$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Variable invoke(Variable variable) throws JSONException {
                Intrinsics.m151744j(variable, "variable");
                if (!(variable instanceof Variable.DictVariable)) {
                    DivActionTypedUtilsKt.m120135c(view, new IllegalArgumentException("dict_set_value action requires dict variable"));
                    return variable;
                }
                Object objM122821c = variable.m122821c();
                JSONObject jSONObject = objM122821c instanceof JSONObject ? (JSONObject) objM122821c : null;
                if (jSONObject == null) {
                    DivActionTypedUtilsKt.m120135c(view, new IllegalArgumentException("Invalid variable value"));
                    return variable;
                }
                JSONObject jSONObjectM120125b = DivActionTypedDictSetValueHandlerKt.m120125b(jSONObject);
                Object obj = objM120134b;
                if (obj == null) {
                    jSONObjectM120125b.remove(str2);
                    ((Variable.DictVariable) variable).m122841q(jSONObjectM120125b);
                } else {
                    JSONObject jSONObjectPut = jSONObjectM120125b.put(str2, obj);
                    Intrinsics.m151743i(jSONObjectPut, "newDict.put(key, newValue)");
                    ((Variable.DictVariable) variable).m122841q(jSONObjectPut);
                }
                return variable;
            }
        });
    }

    @Override // com.yandex.div.core.actions.DivActionTypedHandler
    /* JADX INFO: renamed from: a */
    public boolean mo120105a(DivActionTyped action, Div2View view, ExpressionResolver resolver) {
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        if (!(action instanceof DivActionTyped.DictSetValue)) {
            return false;
        }
        m120122b(((DivActionTyped.DictSetValue) action).getValue(), view, resolver);
        return true;
    }
}
