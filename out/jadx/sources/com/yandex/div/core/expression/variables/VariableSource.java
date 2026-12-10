package com.yandex.div.core.expression.variables;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Variable;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b`\u0018\u0000 \u00052\u00020\u0001:\u0001\u0010J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\r\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u000e\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000e\u0010\u000bJ#\u0010\u000f\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000f\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/VariableSource;", "", "", "name", "Lcom/yandex/div/data/Variable;", "a", "(Ljava/lang/String;)Lcom/yandex/div/data/Variable;", "Lkotlin/Function1;", "", "observer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;)V", "c", "f", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface VariableSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f132167a;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b2\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\b0\u000eH\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/div/core/expression/variables/VariableSource$Companion;", "", "<init>", "()V", "", "", "Lcom/yandex/div/data/Variable;", "variables", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "variableName", "", "requestObserver", "", "declarationObservers", "Lcom/yandex/div/core/expression/variables/VariableSource;", "a", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;Ljava/util/Collection;)Lcom/yandex/div/core/expression/variables/VariableSource;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f132167a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final VariableSource m120503a(Map variables, Function1 requestObserver, Collection declarationObservers) {
            Intrinsics.m151744j(variables, "variables");
            Intrinsics.m151744j(requestObserver, "requestObserver");
            Intrinsics.m151744j(declarationObservers, "declarationObservers");
            return new SingleVariableSource(variables, requestObserver, declarationObservers);
        }
    }

    /* JADX INFO: renamed from: a */
    Variable mo120473a(String name);

    /* JADX INFO: renamed from: b */
    void mo120474b(Function1 observer);

    /* JADX INFO: renamed from: c */
    void mo120475c(Function1 observer);

    /* JADX INFO: renamed from: d */
    void mo120476d(Function1 observer);

    /* JADX INFO: renamed from: e */
    void mo120477e(Function1 observer);

    /* JADX INFO: renamed from: f */
    void mo120478f(Function1 observer);
}
