package com.yandex.mobile.ads.impl;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g42 {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty<Object>[] f152660d = {Reflection.m151771f(new MutablePropertyReference1Impl(g42.class, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getView()Landroid/view/View;", 0))};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC21649a f152661a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f152662b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f152663c;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v2 com.yandex.mobile.ads.impl.g42$a[], still in use, count: 1, list:
      (r8v2 com.yandex.mobile.ads.impl.g42$a[]) from 0x0035: INVOKE (r8v2 com.yandex.mobile.ads.impl.g42$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g42$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class EnumC21649a {
        f152664b,
        f152665c,
        f152666d,
        f152667e;

        static {
            EnumEntriesKt.m151454a(enumC21649aArr);
        }

        private EnumC21649a() {
            super(str, i);
        }

        public static EnumC21649a valueOf(String str) {
            return (EnumC21649a) Enum.valueOf(EnumC21649a.class, str);
        }

        public static EnumC21649a[] values() {
            return (EnumC21649a[]) f152668f.clone();
        }
    }

    public g42(@NotNull View view, @NotNull EnumC21649a purpose, @Nullable String str) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(purpose, "purpose");
        this.f152661a = purpose;
        this.f152662b = str;
        this.f152663c = wh1.m142438a(view);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m136588a() {
        return this.f152662b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final EnumC21649a m136589b() {
        return this.f152661a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final View m136590c() {
        return (View) this.f152663c.getValue(this, f152660d[0]);
    }
}
