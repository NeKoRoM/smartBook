package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class JvmNameResolver extends JvmNameResolverBase {

    /* JADX INFO: renamed from: h */
    private final JvmProtoBuf.StringTableTypes f178734h;

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmNameResolver(JvmProtoBuf.StringTableTypes types, String[] strings) {
        Set setT1;
        Intrinsics.m151744j(types, "types");
        Intrinsics.m151744j(strings, "strings");
        List _init_$lambda$0 = types.m155521u();
        if (_init_$lambda$0.isEmpty()) {
            setT1 = SetsKt.m151242e();
        } else {
            Intrinsics.m151743i(_init_$lambda$0, "_init_$lambda$0");
            setT1 = CollectionsKt.m151147t1(_init_$lambda$0);
        }
        List listM155522v = types.m155522v();
        Intrinsics.m151743i(listM155522v, "types.recordList");
        super(strings, setT1, JvmNameResolverKt.m155601a(listM155522v));
        this.f178734h = types;
    }
}
