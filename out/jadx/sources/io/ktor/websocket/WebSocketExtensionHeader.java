package io.ktor.websocket;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/websocket/WebSocketExtensionHeader;", "", "", "name", "", "parameters", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Lkotlin/sequences/Sequence;", "Lkotlin/Pair;", "c", "()Lkotlin/sequences/Sequence;", "toString", "a", "Ljava/lang/String;", "Ljava/util/List;", "getParameters", "()Ljava/util/List;", "ktor-websockets"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebSocketExtensionHeader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List parameters;

    public WebSocketExtensionHeader(String name, List parameters) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(parameters, "parameters");
        this.name = name;
        this.parameters = parameters;
    }

    /* JADX INFO: renamed from: b */
    private final String m149318b() {
        if (this.parameters.isEmpty()) {
            return "";
        }
        return ", " + CollectionsKt.m151091E0(this.parameters, StringUtils.COMMA, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c */
    public final Sequence m149320c() {
        return SequencesKt.m157796D(CollectionsKt.m151120g0(this.parameters), new Function1<String, Pair<? extends String, ? extends String>>() { // from class: io.ktor.websocket.WebSocketExtensionHeader$parseParameters$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Pair invoke(String it) {
                Intrinsics.m151744j(it, "it");
                int iJ0 = StringsKt.m158033j0(it, C13832nb.f102278T, 0, false, 6, null);
                String strSubstring = "";
                if (iJ0 < 0) {
                    return TuplesKt.m150704a(it, "");
                }
                String strW0 = StringsKt.m158008W0(it, RangesKt.m151920u(0, iJ0));
                int i3 = iJ0 + 1;
                if (i3 < it.length()) {
                    strSubstring = it.substring(i3);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return TuplesKt.m150704a(strW0, strSubstring);
            }
        });
    }

    public String toString() {
        return this.name + ' ' + m149318b();
    }
}
