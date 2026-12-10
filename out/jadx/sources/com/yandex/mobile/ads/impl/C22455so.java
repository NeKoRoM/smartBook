package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.ImageView;
import com.yandex.mobile.ads.C21220R;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.so */
/* JADX INFO: loaded from: classes3.dex */
public final class C22455so {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f158407a;

    /* JADX INFO: renamed from: b */
    private final int f158408b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final gz0 f158409c;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.so$a[], still in use, count: 1, list:
      (r6v2 com.yandex.mobile.ads.impl.so$a[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.so$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.so$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class a {
        f158410b,
        f158411c,
        f158412d;

        static {
            EnumEntriesKt.m151454a(aVarArr);
        }

        private a() {
            super(str, i);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f158413e.clone();
        }
    }

    @JvmOverloads
    public C22455so(@NotNull C21563er nativeAdAssets, int i3, @NotNull gz0 nativeAdAdditionalViewProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(nativeAdAdditionalViewProvider, "nativeAdAdditionalViewProvider");
        this.f158407a = nativeAdAssets;
        this.f158408b = i3;
        this.f158409c = nativeAdAdditionalViewProvider;
    }

    /* JADX INFO: renamed from: a */
    private final ImageView m140790a(View container, a aVar, C21685gr c21685gr) {
        a aVar2;
        C21685gr c21685grM135894g = this.f158407a.m135894g();
        C21685gr c21685grM135892e = this.f158407a.m135892e();
        if (c21685grM135894g != null) {
            aVar2 = a.f158411c;
        } else {
            aVar2 = c21685grM135892e != null ? a.f158410b : a.f158412d;
        }
        if (c21685gr == null || aVar2 != aVar) {
            return null;
        }
        int iM136792d = c21685gr.m136792d();
        int iM136790b = c21685gr.m136790b();
        int i3 = this.f158408b;
        if (i3 > iM136792d || i3 > iM136790b) {
            this.f158409c.getClass();
            Intrinsics.m151744j(container, "container");
            return (ImageView) container.findViewById(C21220R.id.icon_small);
        }
        this.f158409c.getClass();
        Intrinsics.m151744j(container, "container");
        return (ImageView) container.findViewById(C21220R.id.icon_large);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ImageView m140791a(@NotNull View parentView) {
        Intrinsics.m151744j(parentView, "parentView");
        return m140790a(parentView, a.f158410b, this.f158407a.m135892e());
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final ImageView m140792b(@NotNull View parentView) {
        Intrinsics.m151744j(parentView, "parentView");
        return m140790a(parentView, a.f158411c, this.f158407a.m135894g());
    }
}
