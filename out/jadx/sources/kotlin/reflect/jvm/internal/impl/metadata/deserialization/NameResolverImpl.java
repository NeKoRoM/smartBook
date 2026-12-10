package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedList;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes9.dex */
public final class NameResolverImpl implements NameResolver {

    /* JADX INFO: renamed from: a */
    private final ProtoBuf.StringTable f178619a;

    /* JADX INFO: renamed from: b */
    private final ProtoBuf.QualifiedNameTable f178620b;

    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f178621a;

        static {
            int[] iArr = new int[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.values().length];
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoBuf.QualifiedNameTable.QualifiedName.Kind.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f178621a = iArr;
        }
    }

    public NameResolverImpl(ProtoBuf.StringTable strings, ProtoBuf.QualifiedNameTable qualifiedNames) {
        Intrinsics.m151744j(strings, "strings");
        Intrinsics.m151744j(qualifiedNames, "qualifiedNames");
        this.f178619a = strings;
        this.f178620b = qualifiedNames;
    }

    /* JADX INFO: renamed from: c */
    private final Triple m155393c(int i3) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z2 = false;
        while (i3 != -1) {
            ProtoBuf.QualifiedNameTable.QualifiedName qualifiedNameM154952s = this.f178620b.m154952s(i3);
            String strM155004s = this.f178619a.m155004s(qualifiedNameM154952s.m154979w());
            ProtoBuf.QualifiedNameTable.QualifiedName.Kind kindM154977u = qualifiedNameM154952s.m154977u();
            Intrinsics.m151741g(kindM154977u);
            int i4 = WhenMappings.f178621a[kindM154977u.ordinal()];
            if (i4 == 1) {
                linkedList2.addFirst(strM155004s);
            } else if (i4 == 2) {
                linkedList.addFirst(strM155004s);
            } else if (i4 == 3) {
                linkedList2.addFirst(strM155004s);
                z2 = true;
            }
            i3 = qualifiedNameM154952s.m154978v();
        }
        return new Triple(linkedList, linkedList2, Boolean.valueOf(z2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    /* JADX INFO: renamed from: a */
    public String mo155391a(int i3) {
        Triple tripleM155393c = m155393c(i3);
        List list = (List) tripleM155393c.getFirst();
        String strE0 = CollectionsKt.m151091E0((List) tripleM155393c.getSecond(), ".", null, null, 0, null, null, 62, null);
        if (list.isEmpty()) {
            return strE0;
        }
        return CollectionsKt.m151091E0(list, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null) + '/' + strE0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    /* JADX INFO: renamed from: b */
    public boolean mo155392b(int i3) {
        return ((Boolean) m155393c(i3).m150703i()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    public String getString(int i3) {
        String strM155004s = this.f178619a.m155004s(i3);
        Intrinsics.m151743i(strM155004s, "strings.getString(index)");
        return strM155004s;
    }
}
