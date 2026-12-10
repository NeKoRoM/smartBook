package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Jsr305Settings {

    /* JADX INFO: renamed from: a */
    private final ReportLevel f177351a;

    /* JADX INFO: renamed from: b */
    private final ReportLevel f177352b;

    /* JADX INFO: renamed from: c */
    private final Map f177353c;

    /* JADX INFO: renamed from: d */
    private final Lazy f177354d;

    /* JADX INFO: renamed from: e */
    private final boolean f177355e;

    public Jsr305Settings(ReportLevel globalLevel, ReportLevel reportLevel, Map userDefinedLevelForSpecificAnnotation) {
        Intrinsics.m151744j(globalLevel, "globalLevel");
        Intrinsics.m151744j(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f177351a = globalLevel;
        this.f177352b = reportLevel;
        this.f177353c = userDefinedLevelForSpecificAnnotation;
        this.f177354d = LazyKt.m150666b(new Function0<String[]>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.Jsr305Settings$description$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String[] invoke() {
                Jsr305Settings jsr305Settings = this.f177356g;
                List listC = CollectionsKt.m151031c();
                listC.add(jsr305Settings.m153434a().m153472b());
                ReportLevel reportLevelM153435b = jsr305Settings.m153435b();
                if (reportLevelM153435b != null) {
                    listC.add("under-migration:" + reportLevelM153435b.m153472b());
                }
                for (Map.Entry entry : jsr305Settings.m153436c().entrySet()) {
                    listC.add('@' + entry.getKey() + ':' + ((ReportLevel) entry.getValue()).m153472b());
                }
                return (String[]) CollectionsKt.m151029a(listC).toArray(new String[0]);
            }
        });
        ReportLevel reportLevel2 = ReportLevel.IGNORE;
        this.f177355e = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    public /* synthetic */ Jsr305Settings(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i3 & 2) != 0 ? null : reportLevel2, (i3 & 4) != 0 ? MapsKt.m151206k() : map);
    }

    /* JADX INFO: renamed from: a */
    public final ReportLevel m153434a() {
        return this.f177351a;
    }

    /* JADX INFO: renamed from: b */
    public final ReportLevel m153435b() {
        return this.f177352b;
    }

    /* JADX INFO: renamed from: c */
    public final Map m153436c() {
        return this.f177353c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m153437d() {
        return this.f177355e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jsr305Settings)) {
            return false;
        }
        Jsr305Settings jsr305Settings = (Jsr305Settings) obj;
        return this.f177351a == jsr305Settings.f177351a && this.f177352b == jsr305Settings.f177352b && Intrinsics.m151739e(this.f177353c, jsr305Settings.f177353c);
    }

    public int hashCode() {
        int iHashCode = this.f177351a.hashCode() * 31;
        ReportLevel reportLevel = this.f177352b;
        return ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31) + this.f177353c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f177351a + ", migrationLevel=" + this.f177352b + ", userDefinedLevelForSpecificAnnotation=" + this.f177353c + ')';
    }
}
