package com.yandex.div.internal.util;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aA\u0010\u0006\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n\"\u0004\b\u0000\u0010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"K", "V", "", C14170v8.h.f104159W, "", PglCryptUtils.KEY_MESSAGE, "a", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "obj", "Lkotlin/properties/ReadWriteProperty;", "", "c", "(Ljava/lang/Object;)Lkotlin/properties/ReadWriteProperty;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final Object m123565a(Map map, Object obj, String str) {
        Intrinsics.m151744j(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        throw new NoSuchElementException(str);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m123566b(Map map, Object obj, String str, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        return m123565a(map, obj, str);
    }

    /* JADX INFO: renamed from: c */
    public static final ReadWriteProperty m123567c(Object obj) {
        return new WeakRef(obj);
    }
}
