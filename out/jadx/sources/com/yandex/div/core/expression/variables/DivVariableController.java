package com.yandex.div.core.expression.variables;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Variable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0013\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0013\u0010\u0011J#\u0010\u0014\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0014\u0010\u0011J#\u0010\u0015\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR*\u0010$\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R*\u0010+\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rj\u0002`*0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u001a\u00101\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b(\u00100¨\u00062"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/DivVariableController;", "", "internalVariableController", "<init>", "(Lcom/yandex/div/core/expression/variables/DivVariableController;)V", "", "variableName", "", "g", "(Ljava/lang/String;)Z", "Lcom/yandex/div/data/Variable;", "e", "(Ljava/lang/String;)Lcom/yandex/div/data/Variable;", "Lkotlin/Function1;", "", "observer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)V", "i", "c", "j", "h", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/List;", "a", "Lcom/yandex/div/core/expression/variables/DivVariableController;", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "variables", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/yandex/div/core/expression/variables/DeclarationObserver;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "declarationObservers", "", "Ljava/util/Set;", "declaredVariableNames", "f", "pendingDeclaration", "Lcom/yandex/div/core/expression/variables/VariableRequestObserver;", "externalVariableRequestObservers", "Lkotlin/jvm/functions/Function1;", "requestsObserver", "Lcom/yandex/div/core/expression/variables/MultiVariableSource;", "Lcom/yandex/div/core/expression/variables/MultiVariableSource;", "()Lcom/yandex/div/core/expression/variables/MultiVariableSource;", "variableSource", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivVariableController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivVariableController internalVariableController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Handler mainHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ConcurrentHashMap variables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ConcurrentLinkedQueue declarationObservers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Set declaredVariableNames;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Set pendingDeclaration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ConcurrentLinkedQueue externalVariableRequestObservers;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Function1 requestsObserver;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MultiVariableSource variableSource;

    /* JADX WARN: Multi-variable type inference failed */
    public DivVariableController() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DivVariableController(DivVariableController divVariableController) {
        this.internalVariableController = divVariableController;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.variables = new ConcurrentHashMap();
        this.declarationObservers = new ConcurrentLinkedQueue();
        this.declaredVariableNames = new LinkedHashSet();
        this.pendingDeclaration = new LinkedHashSet();
        this.externalVariableRequestObservers = new ConcurrentLinkedQueue();
        Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.yandex.div.core.expression.variables.DivVariableController$requestsObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String variableName) {
                Intrinsics.m151744j(variableName, "variableName");
                Iterator it = this.f132125g.externalVariableRequestObservers.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(variableName);
                }
            }
        };
        this.requestsObserver = function1;
        this.variableSource = new MultiVariableSource(this, function1);
    }

    public /* synthetic */ DivVariableController(DivVariableController divVariableController, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : divVariableController);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m120450g(String variableName) {
        boolean zContains;
        synchronized (this.declaredVariableNames) {
            zContains = this.declaredVariableNames.contains(variableName);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: b */
    public final void m120451b(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.declarationObservers.add(observer);
        DivVariableController divVariableController = this.internalVariableController;
        if (divVariableController != null) {
            divVariableController.m120451b(observer);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m120452c(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        Collection collectionValues = this.variables.values();
        Intrinsics.m151743i(collectionValues, "variables.values");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((Variable) it.next()).m122819a(observer);
        }
        DivVariableController divVariableController = this.internalVariableController;
        if (divVariableController != null) {
            divVariableController.m120452c(observer);
        }
    }

    /* JADX INFO: renamed from: d */
    public final List m120453d() {
        List listN;
        Collection collectionValues = this.variables.values();
        Intrinsics.m151743i(collectionValues, "variables.values");
        DivVariableController divVariableController = this.internalVariableController;
        if (divVariableController == null || (listN = divVariableController.m120453d()) == null) {
            listN = CollectionsKt.m151042n();
        }
        return CollectionsKt.m151106T0(collectionValues, listN);
    }

    /* JADX INFO: renamed from: e */
    public final Variable m120454e(String variableName) {
        Intrinsics.m151744j(variableName, "variableName");
        if (m120450g(variableName)) {
            return (Variable) this.variables.get(variableName);
        }
        DivVariableController divVariableController = this.internalVariableController;
        if (divVariableController != null) {
            return divVariableController.m120454e(variableName);
        }
        return null;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final MultiVariableSource getVariableSource() {
        return this.variableSource;
    }

    /* JADX INFO: renamed from: h */
    public final void m120456h(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        Collection<Variable> collectionValues = this.variables.values();
        Intrinsics.m151743i(collectionValues, "variables.values");
        for (Variable it : collectionValues) {
            Intrinsics.m151743i(it, "it");
            observer.invoke(it);
        }
        DivVariableController divVariableController = this.internalVariableController;
        if (divVariableController != null) {
            divVariableController.m120456h(observer);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m120457i(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.declarationObservers.remove(observer);
        DivVariableController divVariableController = this.internalVariableController;
        if (divVariableController != null) {
            divVariableController.m120457i(observer);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m120458j(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        Collection collectionValues = this.variables.values();
        Intrinsics.m151743i(collectionValues, "variables.values");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((Variable) it.next()).m122823k(observer);
        }
        DivVariableController divVariableController = this.internalVariableController;
        if (divVariableController != null) {
            divVariableController.m120458j(observer);
        }
    }
}
