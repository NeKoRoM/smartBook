package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tm */
/* JADX INFO: loaded from: classes6.dex */
public final class C24481tm implements ProtobufConverter {

    /* JADX INFO: renamed from: a */
    public final C23400Ck f165793a;

    public C24481tm() {
        this(new C23400Ck());
    }

    public C24481tm(C23400Ck c23400Ck) {
        this.f165793a = c23400Ck;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24070e6 fromModel(@NonNull C24455sm c24455sm) {
        C24070e6 c24070e6 = new C24070e6();
        Integer num = c24455sm.f165721e;
        c24070e6.f164648e = num == null ? -1 : num.intValue();
        c24070e6.f164647d = c24455sm.f165720d;
        c24070e6.f164645b = c24455sm.f165718b;
        c24070e6.f164644a = c24455sm.f165717a;
        c24070e6.f164646c = c24455sm.f165719c;
        C23400Ck c23400Ck = this.f165793a;
        List list = c24455sm.f165722f;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C23450Ek((StackTraceElement) it.next()));
        }
        c24070e6.f164649f = c23400Ck.fromModel(arrayList);
        return c24070e6;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24455sm m145848a(@NonNull C24070e6 c24070e6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }
}
