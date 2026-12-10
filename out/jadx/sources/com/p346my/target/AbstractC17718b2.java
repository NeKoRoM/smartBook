package com.p346my.target;

import android.content.Context;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.b2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17718b2 {
    /* JADX INFO: renamed from: a */
    public final C17735c2 m116485a(String str, String str2, Context context) {
        return m116486b(str, str2, null, context);
    }

    /* JADX INFO: renamed from: a */
    public abstract C17735c2 mo116405a(String str, String str2, Map map, Context context);

    /* JADX INFO: renamed from: b */
    public final C17735c2 m116486b(String str, String str2, Map map, Context context) {
        return mo116405a(str, str2, map, context);
    }
}
