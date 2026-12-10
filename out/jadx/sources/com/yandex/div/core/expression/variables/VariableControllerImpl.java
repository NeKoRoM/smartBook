package com.yandex.div.core.expression.variables;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.ObserverList;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.data.Variable;
import com.yandex.div.data.VariableDeclarationException;
import com.yandex.div.internal.Assert;
import com.yandex.div.json.ParsingExceptionKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0012¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0012¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0012¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\bH\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\bH\u0012¢\u0006\u0004\b\u0018\u0010\u0016J9\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0016J#\u0010+\u001a\u00020\t2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b+\u0010,R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b$\u0010-R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0.8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020 018\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001e\u00102R2\u00105\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007040.8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b&\u0010/R&\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b(\u00106R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b+\u00108R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b)\u00108¨\u0006;"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/VariableControllerImpl;", "Lcom/yandex/div/core/expression/variables/VariableController;", "delegate", "<init>", "(Lcom/yandex/div/core/expression/variables/VariableController;)V", "", "name", "Lkotlin/Function1;", "Lcom/yandex/div/data/Variable;", "", "observer", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "", "invokeOnSubscription", "s", "(Ljava/lang/String;Lcom/yandex/div/core/view2/errors/ErrorCollector;ZLkotlin/jvm/functions/Function1;)V", CampaignEx.JSON_KEY_AD_Q, "v", "o", "(Lcom/yandex/div/data/Variable;)V", "variable", TtmlNode.TAG_P, "", "names", "Lcom/yandex/div/core/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "c", "(Ljava/lang/String;Lcom/yandex/div/core/view2/errors/ErrorCollector;ZLkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "Lcom/yandex/div/core/expression/variables/VariableSource;", "source", C13832nb.f102296q, "(Lcom/yandex/div/core/expression/variables/VariableSource;)V", "a", "(Ljava/lang/String;)Lcom/yandex/div/data/Variable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "e", "g", "callback", "f", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/core/expression/variables/VariableController;", "", "Ljava/util/Map;", "variables", "", "Ljava/util/List;", "extraVariablesSources", "Lcom/yandex/div/core/ObserverList;", "onChangeObservers", "Lcom/yandex/div/core/ObserverList;", "onAnyVariableChangeObservers", "Lkotlin/jvm/functions/Function1;", "notifyVariableChangedCallback", "declarationObserver", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class VariableControllerImpl implements VariableController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final VariableController delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map variables;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List extraVariablesSources;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map onChangeObservers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ObserverList onAnyVariableChangeObservers;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function1 notifyVariableChangedCallback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 declarationObserver;

    public VariableControllerImpl(VariableController variableController) {
        this.delegate = variableController;
        this.variables = new LinkedHashMap();
        this.extraVariablesSources = new ArrayList();
        this.onChangeObservers = new LinkedHashMap();
        this.onAnyVariableChangeObservers = new ObserverList();
        this.notifyVariableChangedCallback = new Function1<Variable, Unit>() { // from class: com.yandex.div.core.expression.variables.VariableControllerImpl$notifyVariableChangedCallback$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120501b(Variable v2) {
                Intrinsics.m151744j(v2, "v");
                this.f132163g.m120493o(v2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120501b((Variable) obj);
                return Unit.f175455a;
            }
        };
        this.declarationObserver = new Function1<Variable, Unit>() { // from class: com.yandex.div.core.expression.variables.VariableControllerImpl$declarationObserver$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120500b(Variable v2) {
                Intrinsics.m151744j(v2, "v");
                this.f132162g.m120494p(v2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120500b((Variable) obj);
                return Unit.f175455a;
            }
        };
    }

    public /* synthetic */ VariableControllerImpl(VariableController variableController, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : variableController);
    }

    /* JADX INFO: renamed from: m */
    private void m120492m(String name, Function1 observer) {
        Map map = this.onChangeObservers;
        Object observerList = map.get(name);
        if (observerList == null) {
            observerList = new ObserverList();
            map.put(name, observerList);
        }
        ((ObserverList) observerList).m120098f(observer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m120493o(Variable v2) {
        Assert.m123216e();
        Iterator<E> it = this.onAnyVariableChangeObservers.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(v2);
        }
        ObserverList observerList = (ObserverList) this.onChangeObservers.get(v2.getName());
        if (observerList != null) {
            Iterator<E> it2 = observerList.iterator();
            while (it2.hasNext()) {
                ((Function1) it2.next()).invoke(v2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m120494p(Variable variable) {
        variable.m122819a(this.notifyVariableChangedCallback);
        m120493o(variable);
    }

    /* JADX INFO: renamed from: q */
    private void m120495q(String name, Function1 observer) {
        ObserverList observerList = (ObserverList) this.onChangeObservers.get(name);
        if (observerList != null) {
            observerList.m120099m(observer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m120496r(VariableControllerImpl this$0, String name, Function1 observer) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(name, "$name");
        Intrinsics.m151744j(observer, "$observer");
        this$0.m120495q(name, observer);
    }

    /* JADX INFO: renamed from: s */
    private void m120497s(String name, ErrorCollector errorCollector, boolean invokeOnSubscription, Function1 observer) {
        Variable variableMo120466a = mo120466a(name);
        if (variableMo120466a == null) {
            if (errorCollector != null) {
                errorCollector.m122380e(ParsingExceptionKt.m124159o(name, null, 2, null));
            }
            m120492m(name, observer);
        } else {
            if (invokeOnSubscription) {
                Assert.m123216e();
                observer.invoke(variableMo120466a);
            }
            m120492m(name, observer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m120498t(List names, VariableControllerImpl this$0, Function1 observer) {
        Intrinsics.m151744j(names, "$names");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(observer, "$observer");
        Iterator it = names.iterator();
        while (it.hasNext()) {
            this$0.m120495q((String) it.next(), observer);
        }
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: a */
    public Variable mo120466a(String name) {
        Variable variableMo120466a;
        Intrinsics.m151744j(name, "name");
        Variable variable = (Variable) this.variables.get(name);
        if (variable != null) {
            return variable;
        }
        VariableController variableController = this.delegate;
        if (variableController != null && (variableMo120466a = variableController.mo120466a(name)) != null) {
            return variableMo120466a;
        }
        Iterator it = this.extraVariablesSources.iterator();
        while (it.hasNext()) {
            Variable variableMo120473a = ((VariableSource) it.next()).mo120473a(name);
            if (variableMo120473a != null) {
                return variableMo120473a;
            }
        }
        return null;
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: b */
    public Disposable mo120467b(final List names, boolean invokeOnSubscription, final Function1 observer) {
        Intrinsics.m151744j(names, "names");
        Intrinsics.m151744j(observer, "observer");
        Iterator it = names.iterator();
        while (it.hasNext()) {
            m120497s((String) it.next(), null, invokeOnSubscription, observer);
        }
        return new Disposable() { // from class: com.yandex.div.core.expression.variables.c
            @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
            public final void close() {
                VariableControllerImpl.m120498t(names, this, observer);
            }
        };
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: c */
    public Disposable mo120468c(final String name, ErrorCollector errorCollector, boolean invokeOnSubscription, final Function1 observer) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(observer, "observer");
        m120497s(name, errorCollector, invokeOnSubscription, observer);
        return new Disposable() { // from class: com.yandex.div.core.expression.variables.b
            @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
            public final void close() {
                VariableControllerImpl.m120496r(this.f132168b, name, observer);
            }
        };
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: d */
    public void mo120469d() {
        for (VariableSource variableSource : this.extraVariablesSources) {
            variableSource.mo120474b(this.notifyVariableChangedCallback);
            variableSource.mo120477e(this.declarationObserver);
        }
        this.onAnyVariableChangeObservers.clear();
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: e */
    public void mo120470e() {
        for (VariableSource variableSource : this.extraVariablesSources) {
            variableSource.mo120475c(this.notifyVariableChangedCallback);
            variableSource.mo120478f(this.notifyVariableChangedCallback);
            variableSource.mo120476d(this.declarationObserver);
        }
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: f */
    public void mo120471f(final Function1 callback) {
        Intrinsics.m151744j(callback, "callback");
        this.onAnyVariableChangeObservers.m120098f(callback);
        VariableController variableController = this.delegate;
        if (variableController != null) {
            variableController.mo120471f(new Function1<Variable, Unit>() { // from class: com.yandex.div.core.expression.variables.VariableControllerImpl$setOnAnyVariableChangeCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m120502b(Variable it) {
                    Intrinsics.m151744j(it, "it");
                    if (this.f132164g.variables.get(it.getName()) == null) {
                        callback.invoke(it);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m120502b((Variable) obj);
                    return Unit.f175455a;
                }
            });
        }
    }

    @Override // com.yandex.div.core.expression.variables.VariableController
    /* JADX INFO: renamed from: g */
    public void mo120472g(Variable variable) {
        Intrinsics.m151744j(variable, "variable");
        Variable variable2 = (Variable) this.variables.put(variable.getName(), variable);
        if (variable2 == null) {
            m120494p(variable);
            return;
        }
        this.variables.put(variable.getName(), variable2);
        throw new VariableDeclarationException("Variable '" + variable.getName() + "' already declared!", null, 2, null);
    }

    @Override // com.yandex.div.evaluable.VariableProvider
    public /* synthetic */ Object get(String str) {
        return AbstractC18880a.m120504a(this, str);
    }

    /* JADX INFO: renamed from: n */
    public void m120499n(VariableSource source) {
        Intrinsics.m151744j(source, "source");
        source.mo120475c(this.notifyVariableChangedCallback);
        source.mo120476d(this.declarationObserver);
        this.extraVariablesSources.add(source);
    }
}
