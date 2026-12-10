package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.StringValues;
import io.ktor.util.StringValuesBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lio/ktor/util/StringValuesBuilder;", "parameters", "Lio/ktor/http/Parameters;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/util/StringValuesBuilder;)Lio/ktor/http/Parameters;", "Lio/ktor/util/StringValues;", "Lio/ktor/http/ParametersBuilder;", "e", "(Lio/ktor/util/StringValues;)Lio/ktor/http/ParametersBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/util/StringValuesBuilder;Lio/ktor/util/StringValuesBuilder;)V", "c", "(Lio/ktor/util/StringValuesBuilder;Lio/ktor/util/StringValues;)V", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UrlDecodedParametersBuilderKt {
    /* JADX INFO: renamed from: b */
    private static final void m147286b(StringValuesBuilder stringValuesBuilder, StringValuesBuilder stringValuesBuilder2) {
        for (String str : stringValuesBuilder2.names()) {
            List listMo147279a = stringValuesBuilder2.mo147279a(str);
            if (listMo147279a == null) {
                listMo147279a = CollectionsKt.m151042n();
            }
            String strM146851k = CodecsKt.m146851k(str, 0, 0, false, null, 15, null);
            List list = listMo147279a;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CodecsKt.m146851k((String) it.next(), 0, 0, true, null, 11, null));
            }
            stringValuesBuilder.mo147282d(strM146851k, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m147287c(StringValuesBuilder stringValuesBuilder, StringValues stringValues) {
        for (String str : stringValues.names()) {
            List listMo146950a = stringValues.mo146950a(str);
            if (listMo146950a == null) {
                listMo146950a = CollectionsKt.m151042n();
            }
            String strM146853m = CodecsKt.m146853m(str, false, 1, null);
            List list = listMo146950a;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CodecsKt.m146854n((String) it.next()));
            }
            stringValuesBuilder.mo147282d(strM146853m, arrayList);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Parameters m147288d(StringValuesBuilder parameters) {
        Intrinsics.m151744j(parameters, "parameters");
        ParametersBuilder parametersBuilderM147166b = ParametersKt.m147166b(0, 1, null);
        m147286b(parametersBuilderM147166b, parameters);
        return parametersBuilderM147166b.build();
    }

    /* JADX INFO: renamed from: e */
    public static final ParametersBuilder m147289e(StringValues parameters) {
        Intrinsics.m151744j(parameters, "parameters");
        ParametersBuilder parametersBuilderM147166b = ParametersKt.m147166b(0, 1, null);
        m147287c(parametersBuilderM147166b, parameters);
        return parametersBuilderM147166b;
    }
}
