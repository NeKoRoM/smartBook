package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C14170v8;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C22156o0 {

    /* JADX INFO: renamed from: m */
    static final /* synthetic */ KProperty<Object>[] f156098m = {C22170o9.m139387a(C22156o0.class, "activityInteractionEventListener", "getActivityInteractionEventListener()Lcom/monetization/ads/base/tracker/interaction/ActivityInteractionEventListener;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f156099a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C21976l7<?> f156100b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final FalseClick f156101c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22876z6 f156102d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hj1 f156103e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final x40 f156104f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final t40 f156105g;

    /* JADX INFO: renamed from: h */
    private final boolean f156106h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final vh1 f156107i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private a f156108j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private r21 f156109k;

    /* JADX INFO: renamed from: l */
    private long f156110l;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.o0$a[], still in use, count: 1, list:
      (r4v3 com.yandex.mobile.ads.impl.o0$a[]) from 0x002f: INVOKE (r4v3 com.yandex.mobile.ads.impl.o0$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o0$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        f156111c("browser"),
        f156112d(C14170v8.h.f104145K),
        f156113e("custom");


        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f156115b;

        static {
            EnumEntriesKt.m151454a(aVarArr);
        }

        private a(String str) {
            super(str, i);
            this.f156115b = str;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f156114f.clone();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m139325a() {
            return this.f156115b;
        }
    }

    public /* synthetic */ C22156o0(Context context, C21645g3 c21645g3, C21976l7 c21976l7, InterfaceC22102n0 interfaceC22102n0, FalseClick falseClick) {
        C22876z6 c22876z6 = new C22876z6();
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        tv0 tv0VarM141970a = C22622vb.m141970a(context, ef2Var, kd2.f154614a);
        x40 x40Var = falseClick != null ? new x40(context, c21645g3, falseClick) : null;
        t40 t40VarM140972a = t40.C22482a.m140972a(context);
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        this(context, c21645g3, c21976l7, interfaceC22102n0, falseClick, c22876z6, tv0VarM141970a, x40Var, t40VarM140972a, un1VarM142488a != null && un1VarM142488a.m141533f0());
    }

    public C22156o0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @Nullable C21976l7 c21976l7, @NotNull InterfaceC22102n0 activityInteractionEventListener, @Nullable FalseClick falseClick, @NotNull C22876z6 adRequestReportDataProvider, @NotNull hj1 metricaReporter, @Nullable x40 x40Var, @NotNull t40 falseClickDataStorage, boolean z2) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(activityInteractionEventListener, "activityInteractionEventListener");
        Intrinsics.m151744j(adRequestReportDataProvider, "adRequestReportDataProvider");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(falseClickDataStorage, "falseClickDataStorage");
        this.f156099a = adConfiguration;
        this.f156100b = c21976l7;
        this.f156101c = falseClick;
        this.f156102d = adRequestReportDataProvider;
        this.f156103e = metricaReporter;
        this.f156104f = x40Var;
        this.f156105g = falseClickDataStorage;
        this.f156106h = z2;
        this.f156107i = wh1.m142438a(activityInteractionEventListener);
    }

    /* JADX INFO: renamed from: a */
    private final dj1 m139321a(a aVar, String str) {
        ej1 ej1VarM143506a = this.f156102d.m143506a(this.f156099a.m136541a());
        ej1VarM143506a.m135833b(aVar.m139325a(), "type");
        ej1VarM143506a.m135833b(this.f156099a.m136554b().m137087a(), "ad_type");
        ej1VarM143506a.m135833b(this.f156099a.m136556c(), "block_id");
        ej1VarM143506a.m135833b(this.f156099a.m136556c(), "ad_unit_id");
        ej1VarM143506a.m135833b(str, "interval");
        r21 r21Var = this.f156109k;
        if (r21Var != null) {
            ej1VarM143506a = fj1.m136204a(ej1VarM143506a, r21Var.m140223a());
        }
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151539M;
        Map<String, Object> reportData = ej1VarM143506a.m135832b();
        C21976l7<?> c21976l7 = this.f156100b;
        C21576f c21576fM138412a = c21976l7 != null ? c21976l7.m138412a() : null;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        return new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), c21576fM138412a);
    }

    /* JADX INFO: renamed from: a */
    public final void m139322a(@NotNull a type) {
        Intrinsics.m151744j(type, "type");
        Objects.toString(type);
        dl0.m135495a(new Object[0]);
        if (this.f156110l == 0 || this.f156108j != type) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f156110l;
        String interval = rl0.m140388a(jCurrentTimeMillis);
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(interval, "interval");
        this.f156103e.mo137040a(m139321a(type, interval));
        dl0.m135499d(type.m139325a(), interval);
        InterfaceC22102n0 interfaceC22102n0 = (InterfaceC22102n0) this.f156107i.getValue(this, f156098m[0]);
        if (interfaceC22102n0 != null) {
            interfaceC22102n0.onReturnedToApplication();
        }
        x40 x40Var = this.f156104f;
        if (x40Var != null) {
            x40Var.m142661a(jCurrentTimeMillis);
            if (this.f156106h) {
                this.f156105g.m140969a(this.f156110l);
            }
        }
        this.f156110l = 0L;
        this.f156108j = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m139323a(@Nullable r21 r21Var) {
        this.f156109k = r21Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m139324b(@NotNull a type) {
        Intrinsics.m151744j(type, "type");
        Objects.toString(type);
        dl0.m135495a(new Object[0]);
        this.f156110l = System.currentTimeMillis();
        this.f156108j = type;
        if (type == a.f156111c && this.f156106h) {
            Map<String, Object> mapM135477b = m139321a(type, null).m135477b();
            C21976l7<?> c21976l7 = this.f156100b;
            this.f156105g.m140970a(new r40(this.f156099a.m136554b(), this.f156110l, type, this.f156101c, mapM135477b, c21976l7 != null ? c21976l7.m138412a() : null));
        }
    }
}
