package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Platform {
    /* JADX INFO: renamed from: a */
    static Object[] m80911a(Object[] objArr, int i3, int i4, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i3, i4, objArr2.getClass());
    }

    /* JADX INFO: renamed from: b */
    static Object[] m80912b(Object[] objArr, int i3) {
        return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i3);
    }

    /* JADX INFO: renamed from: c */
    static Map m80913c(int i3) {
        return CompactHashMap.m79790C(i3);
    }

    /* JADX INFO: renamed from: d */
    static Set m80914d(int i3) {
        return CompactHashSet.m79858k(i3);
    }

    /* JADX INFO: renamed from: e */
    static Map m80915e(int i3) {
        return CompactLinkedHashMap.m79886f0(i3);
    }

    /* JADX INFO: renamed from: f */
    static Set m80916f(int i3) {
        return CompactLinkedHashSet.m79894L(i3);
    }

    /* JADX INFO: renamed from: g */
    static Set m80917g() {
        return CompactHashSet.m79856g();
    }

    /* JADX INFO: renamed from: h */
    static Map m80918h() {
        return CompactHashMap.m79820x();
    }

    /* JADX INFO: renamed from: i */
    static MapMaker m80919i(MapMaker mapMaker) {
        return mapMaker.m80540h();
    }
}
