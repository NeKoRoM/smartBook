package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleServiceEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Mc */
/* JADX INFO: loaded from: classes10.dex */
public final class C23634Mc extends AbstractC24188ig {

    /* JADX INFO: renamed from: b */
    public final ArrayList f163576b;

    public C23634Mc(@NotNull C24123g5 c24123g5) {
        super(c24123g5);
        String strM144806b = c24123g5.mo143979b().m144806b();
        strM144806b = strM144806b == null ? "empty" : strM144806b;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String.format("[ModulesEventHandler-%s]", Arrays.copyOf(new Object[]{strM144806b}, 1));
        LinkedHashMap linkedHashMapM144101a = C24235ka.m145367h().m145380l().m144101a(strM144806b);
        ArrayList arrayList = new ArrayList(linkedHashMapM144101a.size());
        for (Map.Entry entry : linkedHashMapM144101a.entrySet()) {
            arrayList.add(TuplesKt.m150704a(entry.getValue(), new C23417Dc(c24123g5, (String) entry.getKey())));
        }
        this.f163576b = arrayList;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC24188ig
    /* JADX INFO: renamed from: a */
    public final boolean mo144091a(@NotNull C23794T5 c23794t5) {
        ArrayList<Pair> arrayList = this.f163576b;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            for (Pair pair : arrayList) {
                ModuleServiceEventHandler moduleServiceEventHandler = (ModuleServiceEventHandler) pair.getFirst();
                C23417Dc c23417Dc = (C23417Dc) pair.getSecond();
                if (moduleServiceEventHandler.handle(new C23490Gc(c23417Dc.f163109b, c23417Dc.f163108a, new C23466Fc(c23417Dc.f163110c, c23794t5)), c23794t5)) {
                    return true;
                }
            }
        }
        return false;
    }
}
