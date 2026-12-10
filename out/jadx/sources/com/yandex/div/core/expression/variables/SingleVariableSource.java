package com.yandex.div.core.expression.variables;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Variable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0010\b\u0010\u0018\u00002\u00020\u0001BX\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0006\u0012\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00060\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J#\u0010\u0017\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J#\u0010\u0018\u001a\u00020\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R/\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR&\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00060\f8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/SingleVariableSource;", "Lcom/yandex/div/core/expression/variables/VariableSource;", "", "", "Lcom/yandex/div/data/Variable;", "variables", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "variableName", "", "requestObserver", "", "declarationObservers", "<init>", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;Ljava/util/Collection;)V", "a", "(Ljava/lang/String;)Lcom/yandex/div/data/Variable;", "observer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)V", "c", "f", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/Collection;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class SingleVariableSource implements VariableSource {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map variables;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 requestObserver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Collection declarationObservers;

    public SingleVariableSource(Map variables, Function1 requestObserver, Collection declarationObservers) {
        Intrinsics.m151744j(variables, "variables");
        Intrinsics.m151744j(requestObserver, "requestObserver");
        Intrinsics.m151744j(declarationObservers, "declarationObservers");
        this.variables = variables;
        this.requestObserver = requestObserver;
        this.declarationObservers = declarationObservers;
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: a */
    public Variable mo120473a(String name) {
        Intrinsics.m151744j(name, "name");
        this.requestObserver.invoke(name);
        return (Variable) this.variables.get(name);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: b */
    public void mo120474b(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        Iterator it = this.variables.values().iterator();
        while (it.hasNext()) {
            ((Variable) it.next()).m122823k(observer);
        }
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: c */
    public void mo120475c(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        Iterator it = this.variables.values().iterator();
        while (it.hasNext()) {
            ((Variable) it.next()).m122819a(observer);
        }
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: d */
    public void mo120476d(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.declarationObservers.add(observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: e */
    public void mo120477e(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        this.declarationObservers.remove(observer);
    }

    @Override // com.yandex.div.core.expression.variables.VariableSource
    /* JADX INFO: renamed from: f */
    public void mo120478f(Function1 observer) {
        Intrinsics.m151744j(observer, "observer");
        Iterator it = this.variables.values().iterator();
        while (it.hasNext()) {
            observer.invoke((Variable) it.next());
        }
    }
}
