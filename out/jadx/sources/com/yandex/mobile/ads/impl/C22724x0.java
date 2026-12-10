package com.yandex.mobile.ads.impl;

import android.content.pm.ActivityInfo;
import com.json.mediationsdk.metadata.C13781a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x0 */
/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class C22724x0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final String f160705a = "com.yandex.mobile.ads.common.AdActivity has missed configuration attribute %s.";

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Map<Integer, String> f160706b = MapsKt.m151210o(TuplesKt.m150704a(16, "ActivityInfo.CONFIG_KEYBOARD"), TuplesKt.m150704a(32, "ActivityInfo.CONFIG_KEYBOARD_HIDDEN"), TuplesKt.m150704a(128, "ActivityInfo.CONFIG_ORIENTATION"), TuplesKt.m150704a(256, "ActivityInfo.CONFIG_SCREEN_LAYOUT"), TuplesKt.m150704a(512, "ActivityInfo.CONFIG_UI_MODE"), TuplesKt.m150704a(1024, "ActivityInfo.CONFIG_SCREEN_SIZE"), TuplesKt.m150704a(Integer.valueOf(C13781a.f101803n), "CONFIG_SMALLEST_SCREEN_SIZE"));

    /* JADX INFO: renamed from: a */
    public static void m142594a(@NotNull ActivityInfo adActivity) {
        Object obj;
        Intrinsics.m151744j(adActivity, "adActivity");
        Map<Integer, String> map = f160706b;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Integer, String> next = it.next();
            int iIntValue = next.getKey().intValue();
            String value = next.getValue();
            if ((iIntValue & adActivity.configChanges) == 0) {
                obj = value;
            }
            arrayList.add(obj);
        }
        for (Object obj2 : arrayList) {
            if (((String) obj2) != null) {
                obj = obj2;
                break;
            }
        }
        String str = (String) obj;
        if (str == null) {
            return;
        }
        String strM142272a = C22666w0.m142272a(new Object[]{str}, 1, f160705a, "format(...)");
        throw new nk0(strM142272a, strM142272a);
    }
}
