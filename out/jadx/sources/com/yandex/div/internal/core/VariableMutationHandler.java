package com.yandex.div.internal.core;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.actions.DivActionTypedUtilsKt;
import com.yandex.div.core.annotations.InternalApi;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.expression.variables.VariableController;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.data.Variable;
import com.yandex.div.data.VariableMutationException;
import com.yandex.div.json.expressions.ExpressionResolver;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@InternalApi
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/internal/core/VariableMutationHandler;", "", "a", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class VariableMutationHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015JG\u0010\u0019\u001a\u0004\u0018\u00010\u0010\"\b\b\u0000\u0010\u0016*\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div/internal/core/VariableMutationHandler$Companion;", "", "<init>", "()V", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "", "name", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/data/Variable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/data/Variable;", "", "e", PglCryptUtils.KEY_MESSAGE, "Lcom/yandex/div/data/VariableMutationException;", "a", "(Ljava/lang/Throwable;Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;)Lcom/yandex/div/data/VariableMutationException;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/data/VariableMutationException;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "valueMutation", "c", "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/data/VariableMutationException;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final VariableMutationException m123289a(Throwable e3, Div2View div2View, String message) {
            VariableMutationException variableMutationException = new VariableMutationException(message, e3);
            DivActionTypedUtilsKt.m120135c(div2View, variableMutationException);
            return variableMutationException;
        }

        /* JADX INFO: renamed from: b */
        private final Variable m123290b(Div2View div2View, String name, ExpressionResolver resolver) {
            VariableController variableController;
            ExpressionsRuntime expressionsRuntimeM121355b0 = BaseDivViewExtensionsKt.m121355b0(div2View, resolver);
            if (expressionsRuntimeM121355b0 == null) {
                expressionsRuntimeM121355b0 = div2View.getExpressionsRuntime();
            }
            if (expressionsRuntimeM121355b0 == null || (variableController = expressionsRuntimeM121355b0.getVariableController()) == null) {
                return null;
            }
            return variableController.mo120466a(name);
        }

        /* JADX INFO: renamed from: c */
        public final VariableMutationException m123291c(Div2View div2View, String name, ExpressionResolver resolver, Function1 valueMutation) {
            Object objM150685b;
            Intrinsics.m151744j(div2View, "div2View");
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(resolver, "resolver");
            Intrinsics.m151744j(valueMutation, "valueMutation");
            Variable variableM123290b = m123290b(div2View, name, resolver);
            if (variableM123290b == null) {
                return m123289a(null, div2View, "Variable '" + name + "' not defined!");
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                variableM123290b.m122825m((Variable) valueMutation.invoke(variableM123290b));
                objM150685b = Result.m150685b(Unit.f175455a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            Throwable thM150688e = Result.m150688e(objM150685b);
            if (thM150688e == null) {
                return null;
            }
            return VariableMutationHandler.INSTANCE.m123289a(thM150688e, div2View, "Variable '" + name + "' mutation failed!");
        }

        /* JADX INFO: renamed from: d */
        public final VariableMutationException m123292d(Div2View div2View, String name, String value, ExpressionResolver resolver) {
            Object objM150685b;
            Intrinsics.m151744j(div2View, "div2View");
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(value, "value");
            Intrinsics.m151744j(resolver, "resolver");
            Variable variableM123290b = m123290b(div2View, name, resolver);
            if (variableM123290b == null) {
                return m123289a(null, div2View, "Variable '" + name + "' not defined!");
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                variableM123290b.m122824l(value);
                objM150685b = Result.m150685b(Unit.f175455a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            Throwable thM150688e = Result.m150688e(objM150685b);
            if (thM150688e == null) {
                return null;
            }
            return VariableMutationHandler.INSTANCE.m123289a(thM150688e, div2View, "Variable '" + name + "' mutation failed!");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final VariableMutationException m123288a(Div2View div2View, String str, String str2, ExpressionResolver expressionResolver) {
        return INSTANCE.m123292d(div2View, str, str2, expressionResolver);
    }
}
