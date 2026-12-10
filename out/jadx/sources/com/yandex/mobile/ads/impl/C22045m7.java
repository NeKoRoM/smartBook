package com.yandex.mobile.ads.impl;

import com.kursx.smartbook.p211db.model.Word;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m7 */
/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class C22045m7 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static C21576f m138811a(@NotNull Map headers) {
        Set setT1;
        Long lValueOf;
        Intrinsics.m151744j(headers, "headers");
        String strM138112a = kb0.m138112a(headers, rd0.f157682s);
        String strOptString = "";
        if (strM138112a == null) {
            strM138112a = "";
        }
        String strM138112a2 = kb0.m138112a(headers, rd0.f157659W);
        if (strM138112a2 == null) {
            setT1 = SetsKt.m151242e();
        } else {
            try {
                strOptString = new JSONObject(strM138112a2).optString("test_ids", "");
            } catch (Throwable unused) {
                dl0.m135499d(new Object[0]);
            }
            String str = strOptString;
            Intrinsics.m151741g(str);
            List listO0 = StringsKt.m157995O0(str, new String[]{Word.TAGS_SPLITTER}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listO0.iterator();
            while (it.hasNext()) {
                try {
                    lValueOf = Long.valueOf(Long.parseLong((String) it.next()));
                } catch (Throwable unused2) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    arrayList.add(lValueOf);
                }
            }
            setT1 = CollectionsKt.m151147t1(arrayList);
        }
        return new C21576f(strM138112a, setT1);
    }
}
