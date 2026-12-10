package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC21385a f150740a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private String f150741b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v4 com.yandex.mobile.ads.impl.c22$a[], still in use, count: 1, list:
      (r5v4 com.yandex.mobile.ads.impl.c22$a[]) from 0x00d1: INVOKE (r5v4 com.yandex.mobile.ads.impl.c22$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c22$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class EnumC21385a {
        f150742c("success"),
        f150743d("application_inactive"),
        f150744e("inconsistent_asset_value"),
        f150745f("no_ad_view"),
        f150746g("no_visible_ads"),
        f150747h("no_visible_required_assets"),
        f150748i("not_added_to_hierarchy"),
        f150749j("not_visible_for_percent"),
        f150750k("required_asset_can_not_be_visible"),
        f150751l("required_asset_is_not_subview"),
        f150752m("superview_hidden"),
        f150753n("too_small"),
        f150754o("visible_area_too_small");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f150756b;

        static {
            EnumEntriesKt.m151454a(enumC21385aArr);
        }

        private EnumC21385a(String str) {
            super(str, i);
            this.f150756b = str;
        }

        public static EnumC21385a valueOf(String str) {
            return (EnumC21385a) Enum.valueOf(EnumC21385a.class, str);
        }

        public static EnumC21385a[] values() {
            return (EnumC21385a[]) f150755p.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m134694a() {
            return this.f150756b;
        }
    }

    public c22(@NotNull EnumC21385a status) {
        Intrinsics.m151744j(status, "status");
        this.f150740a = status;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m134691a() {
        return this.f150741b;
    }

    /* JADX INFO: renamed from: a */
    public final void m134692a(@Nullable String str) {
        this.f150741b = str;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final EnumC21385a m134693b() {
        return this.f150740a;
    }
}
