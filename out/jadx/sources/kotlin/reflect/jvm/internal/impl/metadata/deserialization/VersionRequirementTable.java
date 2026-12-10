package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes14.dex */
public final class VersionRequirementTable {

    /* JADX INFO: renamed from: b */
    public static final Companion f178623b = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final VersionRequirementTable f178624c = new VersionRequirementTable(CollectionsKt.m151042n());

    /* JADX INFO: renamed from: a */
    private final List f178625a;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final VersionRequirementTable m155418a(ProtoBuf.VersionRequirementTable table) {
            Intrinsics.m151744j(table, "table");
            if (table.m155351s() == 0) {
                return m155419b();
            }
            List listM155352t = table.m155352t();
            Intrinsics.m151743i(listM155352t, "table.requirementList");
            return new VersionRequirementTable(listM155352t, null);
        }

        /* JADX INFO: renamed from: b */
        public final VersionRequirementTable m155419b() {
            return VersionRequirementTable.f178624c;
        }
    }

    private VersionRequirementTable(List list) {
        this.f178625a = list;
    }

    public /* synthetic */ VersionRequirementTable(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }
}
