package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.remotepermissions.impl.c */
/* JADX INFO: loaded from: classes13.dex */
public final class C24697c implements ProtobufConverter {
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24695a toModel(@NotNull C24700f c24700f) {
        Set setE;
        byte[][] bArr = c24700f.f166336a;
        if (bArr != null) {
            ArrayList arrayList = new ArrayList(bArr.length);
            for (byte[] bArr2 : bArr) {
                arrayList.add(new String(bArr2, Charsets.UTF_8));
            }
            setE = CollectionsKt.m151147t1(arrayList);
            if (setE == null) {
                setE = SetsKt.m151242e();
            }
        } else {
            setE = SetsKt.m151242e();
        }
        return new C24695a(setE);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C24700f fromModel(@NotNull C24695a c24695a) {
        C24700f c24700f = new C24700f();
        Set set = c24695a.f166328a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()).getBytes(Charsets.UTF_8));
        }
        Object[] array = arrayList.toArray(new byte[0][]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        c24700f.f166336a = (byte[][]) array;
        return c24700f;
    }
}
