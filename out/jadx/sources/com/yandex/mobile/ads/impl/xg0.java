package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class xg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Json f160946a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22629vh f160947b;

    public xg0(@NotNull Json jsonSerializer, @NotNull C22629vh dataEncoder) {
        Intrinsics.m151744j(jsonSerializer, "jsonSerializer");
        Intrinsics.m151744j(dataEncoder, "dataEncoder");
        this.f160946a = jsonSerializer;
        this.f160947b = dataEncoder;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142770a(@NotNull C21570ev reportData) {
        Intrinsics.m151744j(reportData, "reportData");
        Json json = this.f160946a;
        Json.INSTANCE.getSerializersModule();
        String strMo159884c = json.mo159884c(C21570ev.Companion.serializer(), reportData);
        this.f160947b.getClass();
        String strM142001a = C22629vh.m142001a(strMo159884c);
        if (strM142001a == null) {
            strM142001a = "";
        }
        List listR0 = CollectionsKt.m151104R0(new CharRange('A', 'Z'), new CharRange('a', 'z'));
        IntRange intRange = new IntRange(1, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).mo2657a();
            Character ch = (Character) CollectionsKt.m151108V0(listR0, Random.INSTANCE);
            ch.getClass();
            arrayList.add(ch);
        }
        return CollectionsKt.m151091E0(arrayList, "", null, null, 0, null, null, 62, null) + strM142001a;
    }
}
