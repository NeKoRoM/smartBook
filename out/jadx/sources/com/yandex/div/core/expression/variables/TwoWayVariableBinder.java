package com.yandex.div.core.expression.variables;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.expression.ExpressionsRuntimeProvider;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.data.Variable;
import com.yandex.div2.DivData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0018B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u000b*\u00028\u0000H&¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/TwoWayVariableBinder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "Lcom/yandex/div/core/expression/ExpressionsRuntimeProvider;", "expressionsRuntimeProvider", "<init>", "(Lcom/yandex/div/core/view2/errors/ErrorCollectors;Lcom/yandex/div/core/expression/ExpressionsRuntimeProvider;)V", "Lcom/yandex/div/core/view2/Div2View;", "divView", "", "variableName", "Lcom/yandex/div/core/expression/variables/TwoWayVariableBinder$Callbacks;", "callbacks", "Lcom/yandex/div/core/state/DivStatePath;", "path", "Lcom/yandex/div/core/Disposable;", "a", "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;Lcom/yandex/div/core/expression/variables/TwoWayVariableBinder$Callbacks;Lcom/yandex/div/core/state/DivStatePath;)Lcom/yandex/div/core/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "Lcom/yandex/div/core/expression/ExpressionsRuntimeProvider;", "Callbacks", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class TwoWayVariableBinder<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExpressionsRuntimeProvider expressionsRuntimeProvider;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001H'¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00040\u0007H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/TwoWayVariableBinder$Callbacks;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "value", "", "a", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "valueUpdater", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface Callbacks<T> {
        /* JADX INFO: renamed from: a */
        void mo120483a(Object value);

        /* JADX INFO: renamed from: b */
        void mo120484b(Function1 valueUpdater);
    }

    public TwoWayVariableBinder(ErrorCollectors errorCollectors, ExpressionsRuntimeProvider expressionsRuntimeProvider) {
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        Intrinsics.m151744j(expressionsRuntimeProvider, "expressionsRuntimeProvider");
        this.errorCollectors = errorCollectors;
        this.expressionsRuntimeProvider = expressionsRuntimeProvider;
    }

    /* JADX INFO: renamed from: a */
    public Disposable m120482a(Div2View divView, final String variableName, final Callbacks callbacks, DivStatePath path) {
        VariableController variableController;
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(variableName, "variableName");
        Intrinsics.m151744j(callbacks, "callbacks");
        Intrinsics.m151744j(path, "path");
        DivData divData = divView.getDivData();
        if (divData == null) {
            return Disposable.f131685v8;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DivDataTag dataTag = divView.getDataTag();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ExpressionsRuntime expressionsRuntimeM121351Z = BaseDivViewExtensionsKt.m121351Z(divView, path.getFullPath(), path.getParentFullPath(), null, 8, null);
        if (expressionsRuntimeM121351Z == null || (variableController = expressionsRuntimeM121351Z.getVariableController()) == null) {
            variableController = this.expressionsRuntimeProvider.m120391h(dataTag, divData, divView).getVariableController();
        }
        final VariableController variableController2 = variableController;
        callbacks.mo120484b(new Function1<T, Unit>() { // from class: com.yandex.div.core.expression.variables.TwoWayVariableBinder$bindVariable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120485b(Object obj) {
                if (Intrinsics.m151739e(objectRef.f175969b, obj)) {
                    return;
                }
                objectRef.f175969b = obj;
                Variable variableMo120466a = (Variable) objectRef2.f175969b;
                if (variableMo120466a == null) {
                    variableMo120466a = variableController2.mo120466a(variableName);
                    objectRef2.f175969b = variableMo120466a;
                }
                if (variableMo120466a != null) {
                    variableMo120466a.m122824l(this.mo120479b(obj));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120485b(obj);
                return Unit.f175455a;
            }
        });
        return variableController2.mo120468c(variableName, this.errorCollectors.m122383a(dataTag, divData), true, new Function1<Variable, Unit>() { // from class: com.yandex.div.core.expression.variables.TwoWayVariableBinder$bindVariable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120486b(Variable changed) {
                Intrinsics.m151744j(changed, "changed");
                Object objM122821c = changed.m122821c();
                if (objM122821c == null) {
                    objM122821c = null;
                }
                if (Intrinsics.m151739e(objectRef.f175969b, objM122821c)) {
                    return;
                }
                objectRef.f175969b = objM122821c;
                callbacks.mo120483a(objM122821c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120486b((Variable) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo120479b(Object obj);
}
