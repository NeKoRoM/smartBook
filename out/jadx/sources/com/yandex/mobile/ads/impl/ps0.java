package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ps0 extends w82<CustomizableMediaView, ms0> {

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ws0 f156858c;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v3 com.yandex.mobile.ads.impl.ps0$a[], still in use, count: 1, list:
      (r8v3 com.yandex.mobile.ads.impl.ps0$a[]) from 0x004b: INVOKE (r8v3 com.yandex.mobile.ads.impl.ps0$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ps0$a */
    public static final class EnumC22268a {
        f156859c(C14170v8.h.f104145K),
        f156860d("video"),
        f156861e("multibanner"),
        f156862f("image"),
        f156863g("mediation");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f156865b;

        static {
            EnumEntriesKt.m151454a(enumC22268aArr);
        }

        private EnumC22268a(String str) {
            super(str, i);
            this.f156865b = str;
        }

        public static EnumC22268a valueOf(String str) {
            return (EnumC22268a) Enum.valueOf(EnumC22268a.class, str);
        }

        public static EnumC22268a[] values() {
            return (EnumC22268a[]) f156864h.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m139861a() {
            return this.f156865b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps0(@NotNull CustomizableMediaView mediaView, @NotNull ws0 mediaViewRenderController) {
        super(mediaView);
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        this.f156858c = mediaViewRenderController;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo136780a(@NotNull CustomizableMediaView customizableMediaView);

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo133956b(@NotNull CustomizableMediaView mediaView, @NotNull ms0 value) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(value, "value");
        this.f156858c.m142554a(mediaView, mo136784d());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo136783a(@NotNull ms0 ms0Var);

    @NotNull
    /* JADX INFO: renamed from: d */
    public abstract EnumC22268a mo136784d();
}
