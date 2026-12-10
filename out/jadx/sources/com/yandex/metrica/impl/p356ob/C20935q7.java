package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.plugins.StackTraceItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q7 */
/* JADX INFO: loaded from: classes8.dex */
public final class C20935q7 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C20908p7 m132794a(@Nullable String str, @Nullable String str2, @Nullable List<? extends StackTraceItem> list, @Nullable String str3, @Nullable String str4, @Nullable Map<String, String> map, @Nullable String str5, @Nullable Boolean bool) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (StackTraceItem stackTraceItem : list) {
                arrayList.add(new C20800l7(stackTraceItem.getClassName(), stackTraceItem.getFileName(), stackTraceItem.getLine(), stackTraceItem.getColumn(), stackTraceItem.getMethodName(), null));
            }
        } else {
            arrayList = null;
        }
        return new C20908p7(new C20854n7(str, str2, arrayList, null, null), null, null, str3, str4, map, str5, bool);
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C20908p7 m132795a(@Nullable Throwable th, @Nullable C20611e7 c20611e7, @Nullable List<StackTraceElement> list, @Nullable String str, @Nullable Boolean bool) {
        ArrayList arrayList = null;
        C20854n7 c20854n7M132724a = th != null ? C20881o7.m132724a(th) : null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C20800l7((StackTraceElement) it.next()));
            }
        }
        return new C20908p7(c20854n7M132724a, c20611e7, arrayList, null, null, null, str, bool);
    }
}
