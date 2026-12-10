package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class TypeTable {

    /* JADX INFO: renamed from: a */
    private final List f178622a;

    public TypeTable(ProtoBuf.TypeTable typeTable) {
        Intrinsics.m151744j(typeTable, "typeTable");
        List listM155244x = typeTable.m155244x();
        if (typeTable.m155245y()) {
            int iM155241u = typeTable.m155241u();
            List listM155244x2 = typeTable.m155244x();
            Intrinsics.m151743i(listM155244x2, "typeTable.typeList");
            List list = listM155244x2;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                ProtoBuf.Type typeBuild = (ProtoBuf.Type) obj;
                if (i3 >= iM155241u) {
                    typeBuild = typeBuild.toBuilder().m155114H(true).build();
                }
                arrayList.add(typeBuild);
                i3 = i4;
            }
            listM155244x = arrayList;
        }
        Intrinsics.m151743i(listM155244x, "run {\n        val origin… else originalTypes\n    }");
        this.f178622a = listM155244x;
    }

    /* JADX INFO: renamed from: a */
    public final ProtoBuf.Type m155416a(int i3) {
        return (ProtoBuf.Type) this.f178622a.get(i3);
    }
}
