package io.ktor.websocket;

import com.kursx.smartbook.p211db.model.Word;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "value", "", "Lio/ktor/websocket/WebSocketExtensionHeader;", "a", "(Ljava/lang/String;)Ljava/util/List;", "ktor-websockets"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebSocketExtensionHeaderKt {
    /* JADX INFO: renamed from: a */
    public static final List m149322a(String value) {
        Intrinsics.m151744j(value, "value");
        List listO0 = StringsKt.m157995O0(value, new String[]{StringUtils.COMMA}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listO0, 10));
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            List listO1 = StringsKt.m157995O0((String) it.next(), new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null);
            String string = StringsKt.m158044o1((String) CollectionsKt.m151148u0(listO1)).toString();
            List listM0 = CollectionsKt.m151132m0(listO1, 1);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM0, 10));
            Iterator it2 = listM0.iterator();
            while (it2.hasNext()) {
                arrayList2.add(StringsKt.m158044o1((String) it2.next()).toString());
            }
            arrayList.add(new WebSocketExtensionHeader(string, arrayList2));
        }
        return arrayList;
    }
}
