package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class gv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uu0 f152964a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gv0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21696a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final String f152965a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final a f152966b;

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.gv0$a$a[], still in use, count: 1, list:
          (r4v2 com.yandex.mobile.ads.impl.gv0$a$a[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.gv0$a$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gv0$a$a */
        /* JADX INFO: loaded from: classes6.dex */
        public static final class a {
            f152967b,
            f152968c;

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
                return (a[]) f152969d.clone();
            }
        }

        public C21696a(@NotNull String message, @NotNull a type) {
            Intrinsics.m151744j(message, "message");
            Intrinsics.m151744j(type, "type");
            this.f152965a = message;
            this.f152966b = type;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m136830a() {
            return this.f152965a;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m136831b() {
            return this.f152966b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C21696a)) {
                return false;
            }
            C21696a c21696a = (C21696a) obj;
            return Intrinsics.m151739e(this.f152965a, c21696a.f152965a) && this.f152966b == c21696a.f152966b;
        }

        public final int hashCode() {
            return this.f152966b.hashCode() + (this.f152965a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "MediationNetworkMessage(message=" + this.f152965a + ", type=" + this.f152966b + ")";
        }
    }

    public gv0(@NotNull uu0 mediationNetworkValidator) {
        Intrinsics.m151744j(mediationNetworkValidator, "mediationNetworkValidator");
        this.f152964a = mediationNetworkValidator;
    }

    /* JADX INFO: renamed from: a */
    private static void m136826a(ArrayList arrayList, String str) {
        int iMax = Math.max(4, 44 - str.length());
        int i3 = iMax / 2;
        String strF = StringsKt.m157959F("-", i3);
        String strF2 = StringsKt.m157959F("-", (iMax % 2) + i3);
        String strF3 = StringsKt.m157959F(" ", 1);
        arrayList.add(new C21696a(strF + strF3 + str + strF3 + strF2, C21696a.a.f152967b));
    }

    /* JADX INFO: renamed from: a */
    private static void m136827a(ArrayList arrayList, String str, String str2) {
        if (str != null && !StringsKt.m158041n0(str)) {
            arrayList.add(new C21696a("SDK Version: " + str, C21696a.a.f152967b));
        }
        if (str2 == null || StringsKt.m158041n0(str2)) {
            return;
        }
        arrayList.add(new C21696a("ADAPTERS Version: " + str2, C21696a.a.f152967b));
    }

    /* JADX INFO: renamed from: a */
    private static void m136828a(ArrayList arrayList, List list, String str, boolean z2) {
        C21696a.a aVar;
        String str2;
        String str3;
        if (z2) {
            aVar = C21696a.a.f152967b;
            str2 = "ADAPTERS";
            str3 = "INTEGRATED SUCCESSFULLY";
        } else {
            aVar = C21696a.a.f152968c;
            str2 = "MISSING ADAPTERS";
            str3 = "NOT INTEGRATED";
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((tu0.C22525c) it.next()).m141187a());
        }
        arrayList.add(new C21696a(CollectionsKt.m151091E0(arrayList2, null, str2 + ": ", null, 0, null, null, 61, null), aVar));
        arrayList.add(new C21696a(str + ": " + str3, aVar));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m136829a(@NotNull ArrayList networks) {
        boolean z2;
        Intrinsics.m151744j(networks, "networks");
        ArrayList arrayList = new ArrayList();
        Iterator it = networks.iterator();
        while (it.hasNext()) {
            tu0 network = (tu0) it.next();
            m136826a(arrayList, network.m141184c());
            String strM141185d = network.m141185d();
            String strM141188b = ((tu0.C22525c) CollectionsKt.m151148u0(network.m141183b())).m141188b();
            this.f152964a.getClass();
            Intrinsics.m151744j(network, "network");
            List<tu0.C22525c> listM141183b = network.m141183b();
            if (!(listM141183b instanceof Collection) || !listM141183b.isEmpty()) {
                Iterator<T> it2 = listM141183b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    if (!((tu0.C22525c) it2.next()).m141189c()) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            if (z2) {
                m136827a(arrayList, strM141185d, strM141188b);
            }
            m136828a(arrayList, network.m141183b(), network.m141184c(), z2);
        }
        return arrayList;
    }
}
