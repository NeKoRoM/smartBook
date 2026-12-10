package com.kursx.smartbook.onboarding;

import com.kursx.smartbook.common.Constants;
import com.kursx.smartbook.entities.CheckableItem;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "Lcom/kursx/smartbook/entities/CheckableItem;", "a", "(Lcom/kursx/smartbook/prefs/Preferences;)Ljava/util/List;", "onboarding_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SharedMethodsKt {
    /* JADX INFO: renamed from: a */
    public static final List m104601a(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        List listM104955q = prefs.m104955q(SBKey.PREFERRED_LANGUAGES.f112642c, "en");
        Set<String> setT1 = CollectionsKt.m151147t1(CollectionsKt.m151106T0(Constants.f107059a.m101028a(), listM104955q));
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setT1, 10));
        for (String str : setT1) {
            arrayList.add(new CheckableItem(str, listM104955q.contains(str)));
        }
        return CollectionsKt.m151143r1(arrayList);
    }
}
