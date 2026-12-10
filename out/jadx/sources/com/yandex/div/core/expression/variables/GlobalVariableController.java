package com.yandex.div.core.expression.variables;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR*\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u00130\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R*\u0010\u001f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u001d0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010'\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0014\u0010&¨\u0006("}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/GlobalVariableController;", "", "<init>", "()V", "", "Lcom/yandex/div/data/Variable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "mainHandler", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/ConcurrentHashMap;", "variables", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lkotlin/Function1;", "", "Lcom/yandex/div/core/expression/variables/DeclarationObserver;", "c", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "declarationObservers", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Set;", "declaredVariableNames", "e", "pendingDeclaration", "Lcom/yandex/div/core/expression/variables/VariableRequestObserver;", "f", "externalVariableRequestObservers", "g", "Lkotlin/jvm/functions/Function1;", "requestsObserver", "Lcom/yandex/div/core/expression/variables/VariableSource;", "h", "Lcom/yandex/div/core/expression/variables/VariableSource;", "()Lcom/yandex/div/core/expression/variables/VariableSource;", "variableSource", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class GlobalVariableController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ConcurrentHashMap variables;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ConcurrentLinkedQueue declarationObservers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Set declaredVariableNames;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Set pendingDeclaration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ConcurrentLinkedQueue externalVariableRequestObservers;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function1 requestsObserver;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final VariableSource variableSource;

    public GlobalVariableController() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.variables = concurrentHashMap;
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.declarationObservers = concurrentLinkedQueue;
        this.declaredVariableNames = new LinkedHashSet();
        this.pendingDeclaration = new LinkedHashSet();
        this.externalVariableRequestObservers = new ConcurrentLinkedQueue();
        Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.yandex.div.core.expression.variables.GlobalVariableController$requestsObserver$1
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
                Iterator it = this.f132138g.externalVariableRequestObservers.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(variableName);
                }
            }
        };
        this.requestsObserver = function1;
        this.variableSource = VariableSource.INSTANCE.m120503a(concurrentHashMap, function1, concurrentLinkedQueue);
    }

    /* JADX INFO: renamed from: b */
    public final List m120463b() {
        Collection collectionValues = this.variables.values();
        Intrinsics.m151743i(collectionValues, "variables.values");
        return CollectionsKt.m151137o1(collectionValues);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final VariableSource getVariableSource() {
        return this.variableSource;
    }
}
