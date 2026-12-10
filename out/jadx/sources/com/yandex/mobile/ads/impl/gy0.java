package com.yandex.mobile.ads.impl;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Unit;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class gy0 extends AbstractRunnableC22507tl {

    /* JADX INFO: renamed from: g */
    static final /* synthetic */ KProperty<Object>[] f153023g = {C22170o9.m139387a(gy0.class, "viewPager", "getViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0)};

    /* JADX INFO: renamed from: c */
    @NotNull
    private final qy0 f153024c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final jy0 f153025d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final vh1 f153026e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private EnumC21706a f153027f;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.gy0$a[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.gy0$a[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.gy0$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gy0$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class EnumC21706a {
        f153028b,
        f153029c;

        static {
            EnumEntriesKt.m151454a(enumC21706aArr);
        }

        private EnumC21706a() {
            super(str, i);
        }

        public static EnumC21706a valueOf(String str) {
            return (EnumC21706a) Enum.valueOf(EnumC21706a.class, str);
        }

        public static EnumC21706a[] values() {
            return (EnumC21706a[]) f153030d.clone();
        }
    }

    public gy0(@NotNull ViewPager2 viewPager, @NotNull qy0 multiBannerSwiper, @NotNull jy0 multiBannerEventTracker) {
        Intrinsics.m151744j(viewPager, "viewPager");
        Intrinsics.m151744j(multiBannerSwiper, "multiBannerSwiper");
        Intrinsics.m151744j(multiBannerEventTracker, "multiBannerEventTracker");
        this.f153024c = multiBannerSwiper;
        this.f153025d = multiBannerEventTracker;
        this.f153026e = wh1.m142438a(viewPager);
        this.f153027f = EnumC21706a.f153028b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Unit unit;
        ViewPager2 viewPager2 = (ViewPager2) this.f153026e.getValue(this, f153023g[0]);
        if (viewPager2 != null) {
            if (w92.m142372b(viewPager2) > 0) {
                RecyclerView.Adapter adapter = viewPager2.getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                if (itemCount != 0) {
                    int currentItem = viewPager2.getCurrentItem();
                    if (currentItem == 0) {
                        this.f153027f = EnumC21706a.f153028b;
                    } else if (currentItem == itemCount - 1) {
                        this.f153027f = EnumC21706a.f153029c;
                    }
                } else {
                    m141126a();
                }
                int iOrdinal = this.f153027f.ordinal();
                if (iOrdinal == 0) {
                    this.f153024c.m140203a();
                } else if (iOrdinal == 1) {
                    this.f153024c.m140204b();
                }
                this.f153025d.m137872a();
            }
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m141126a();
        }
    }
}
