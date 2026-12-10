package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C14170v8;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class co1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final x10 f151092a = new x10();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m134982a(@NotNull Context context, @NotNull rq1 sensitiveModeChecker, @NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        sensitiveModeChecker.getClass();
        int i3 = 0;
        String[] strArr = {new i70(new i70.C21775a(rq1.m140443b(context)).m137327j(environmentConfiguration.m134166f()).m137307e(environmentConfiguration.m134163d()).m137285a(advertisingConfiguration.m142688a(), advertisingConfiguration.m142692b()).m137284a(advertisingConfiguration.m142693c()).m137242A0().m137330k(context).m137365z0().m137290a(rq1.m140442a(context)).m137278a(context, environmentConfiguration.m134159b()).m137293b(context).m137248D0().m137250E0(), i3).toString(), CollectionsKt.m151091E0(environmentConfiguration.m134165e(), C14170v8.i.f104244c, null, null, 0, null, bo1.f150491b, 30, null)};
        ArrayList arrayList = new ArrayList();
        while (i3 < 2) {
            String str = strArr[i3];
            if (!StringsKt.m158041n0(str)) {
                arrayList.add(str);
            }
            i3++;
        }
        return this.f151092a.m142597a(context, CollectionsKt.m151091E0(arrayList, C14170v8.i.f104244c, null, null, 0, null, null, 62, null));
    }
}
