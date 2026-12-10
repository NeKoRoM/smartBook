package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.InputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.CloseableKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class ReadPackageFragmentKt {
    /* JADX INFO: renamed from: a */
    public static final Pair m155370a(InputStream inputStream) {
        ProtoBuf.PackageFragment packageFragmentM154838T;
        Intrinsics.m151744j(inputStream, "<this>");
        try {
            BuiltInsBinaryVersion builtInsBinaryVersionM155368a = BuiltInsBinaryVersion.f178554g.m155368a(inputStream);
            if (builtInsBinaryVersionM155368a.m155367h()) {
                ExtensionRegistryLite extensionRegistryLiteM155884d = ExtensionRegistryLite.m155884d();
                BuiltInsProtoBuf.m155369a(extensionRegistryLiteM155884d);
                packageFragmentM154838T = ProtoBuf.PackageFragment.m154838T(inputStream, extensionRegistryLiteM155884d);
            } else {
                packageFragmentM154838T = null;
            }
            Pair pairM150704a = TuplesKt.m150704a(packageFragmentM154838T, builtInsBinaryVersionM155368a);
            CloseableKt.m151481a(inputStream, null);
            return pairM150704a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(inputStream, th);
                throw th2;
            }
        }
    }
}
