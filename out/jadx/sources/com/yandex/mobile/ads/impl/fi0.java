package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreakType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class fi0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i72 f152408a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fi0$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C21609a implements Comparator<dd1> {
        @Override // java.util.Comparator
        public final int compare(dd1 dd1Var, dd1 dd1Var2) {
            dd1 first = dd1Var;
            dd1 second = dd1Var2;
            Intrinsics.m151744j(first, "first");
            Intrinsics.m151744j(second, "second");
            if (Intrinsics.m151739e(first, second)) {
                return 0;
            }
            String strM141652e = first.m135432a().m141652e();
            String strM141652e2 = second.m135432a().m141652e();
            return (!Intrinsics.m151739e(strM141652e, InstreamAdBreakType.PREROLL) && (Intrinsics.m151739e(strM141652e2, InstreamAdBreakType.PREROLL) || Intrinsics.m151739e(strM141652e, InstreamAdBreakType.POSTROLL) || (!Intrinsics.m151739e(strM141652e2, InstreamAdBreakType.POSTROLL) && first.m135433b() >= second.m135433b()))) ? 1 : -1;
        }
    }

    public fi0(@NotNull i72 videoPlayerController) {
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        this.f152408a = videoPlayerController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ei0 m136184a(@NotNull List<C22577uq> adBreaks) {
        Object obj;
        Object next;
        Intrinsics.m151744j(adBreaks, "adBreaks");
        ArrayList arrayList = new ArrayList();
        ArrayList<C22577uq> arrayList2 = new ArrayList();
        for (Object obj2 : adBreaks) {
            if (Intrinsics.m151739e(((C22577uq) obj2).m141652e(), InstreamAdBreakType.MIDROLL)) {
                arrayList2.add(obj2);
            }
        }
        for (C22577uq c22577uq : arrayList2) {
            C22645vq c22645vqM141649b = c22577uq.m141649b();
            long jM142183b = c22645vqM141649b.m142183b();
            if (C22645vq.a.f160150b == c22645vqM141649b.m142182a()) {
                jM142183b = (long) ((jM142183b / 100) * this.f152408a.m137370b());
            }
            arrayList.add(new dd1(c22577uq, jM142183b));
        }
        Collections.sort(arrayList, new C21609a());
        Iterator<T> it = adBreaks.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((C22577uq) next).m141652e(), InstreamAdBreakType.PREROLL));
        C22577uq c22577uq2 = (C22577uq) next;
        for (Object obj3 : adBreaks) {
            if (Intrinsics.m151739e(((C22577uq) obj3).m141652e(), InstreamAdBreakType.POSTROLL)) {
                obj = obj3;
                break;
            }
        }
        return new ei0(arrayList, c22577uq2, (C22577uq) obj);
    }
}
