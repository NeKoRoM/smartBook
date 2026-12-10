package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class a92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Lazy f149837a = LazyKt.m150666b(C21254a.f149839b);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f149838b = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a92$a */
    /* JADX INFO: loaded from: classes10.dex */
    static final class C21254a extends Lambda implements Function0<Handler> {

        /* JADX INFO: renamed from: b */
        public static final C21254a f149839b = new C21254a();

        C21254a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m133872a(@Nullable final ViewGroup viewGroup, final boolean z2) {
        ((Handler) f149837a.getValue()).post(new Runnable() { // from class: com.yandex.mobile.ads.impl.gh2
            @Override // java.lang.Runnable
            public final void run() {
                a92.m133873b(viewGroup, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m133873b(ViewGroup viewGroup, boolean z2) {
        int childCount;
        if (viewGroup == null || viewGroup.getChildCount() <= 0 || (childCount = viewGroup.getChildCount() - (!z2 ? 1 : 0)) <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(childCount);
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof AbstractC22501ti) {
                arrayList.add(childAt);
            }
        }
        viewGroup.removeViews(0, childCount);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((AbstractC22501ti) arrayList.get(i4)).mo133887d();
        }
        arrayList.clear();
    }
}
