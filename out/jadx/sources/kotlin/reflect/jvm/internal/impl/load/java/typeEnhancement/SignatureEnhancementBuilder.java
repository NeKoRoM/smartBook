package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes6.dex */
final class SignatureEnhancementBuilder {

    /* JADX INFO: renamed from: a */
    private final Map f177814a = new LinkedHashMap();

    /* JADX INFO: loaded from: classes10.dex */
    public final class ClassEnhancementBuilder {

        /* JADX INFO: renamed from: a */
        private final String f177815a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SignatureEnhancementBuilder f177816b;

        /* JADX INFO: loaded from: classes3.dex */
        @SourceDebugExtension
        public final class FunctionEnhancementBuilder {

            /* JADX INFO: renamed from: a */
            private final String f177817a;

            /* JADX INFO: renamed from: b */
            private final List f177818b;

            /* JADX INFO: renamed from: c */
            private Pair f177819c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ ClassEnhancementBuilder f177820d;

            public FunctionEnhancementBuilder(ClassEnhancementBuilder classEnhancementBuilder, String functionName) {
                Intrinsics.m151744j(functionName, "functionName");
                this.f177820d = classEnhancementBuilder;
                this.f177817a = functionName;
                this.f177818b = new ArrayList();
                this.f177819c = TuplesKt.m150704a("V", null);
            }

            /* JADX INFO: renamed from: a */
            public final Pair m154019a() {
                SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f177932a;
                String strM154018b = this.f177820d.m154018b();
                String str = this.f177817a;
                List list = this.f177818b;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).m150681e());
                }
                String strM154216k = signatureBuildingComponents.m154216k(strM154018b, signatureBuildingComponents.m154215j(str, arrayList, (String) this.f177819c.m150681e()));
                TypeEnhancementInfo typeEnhancementInfo = (TypeEnhancementInfo) this.f177819c.m150682f();
                List list2 = this.f177818b;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((TypeEnhancementInfo) ((Pair) it2.next()).m150682f());
                }
                return TuplesKt.m150704a(strM154216k, new PredefinedFunctionEnhancementInfo(typeEnhancementInfo, arrayList2));
            }

            /* JADX INFO: renamed from: b */
            public final void m154020b(String type, JavaTypeQualifiers... qualifiers) {
                TypeEnhancementInfo typeEnhancementInfo;
                Intrinsics.m151744j(type, "type");
                Intrinsics.m151744j(qualifiers, "qualifiers");
                List list = this.f177818b;
                if (qualifiers.length == 0) {
                    typeEnhancementInfo = null;
                } else {
                    Iterable<IndexedValue> iterableL1 = ArraysKt.m150945L1(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(iterableL1, 10)), 16));
                    for (IndexedValue indexedValue : iterableL1) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.m151181c()), (JavaTypeQualifiers) indexedValue.m151182d());
                    }
                    typeEnhancementInfo = new TypeEnhancementInfo(linkedHashMap);
                }
                list.add(TuplesKt.m150704a(type, typeEnhancementInfo));
            }

            /* JADX INFO: renamed from: c */
            public final void m154021c(String type, JavaTypeQualifiers... qualifiers) {
                Intrinsics.m151744j(type, "type");
                Intrinsics.m151744j(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableL1 = ArraysKt.m150945L1(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(iterableL1, 10)), 16));
                for (IndexedValue indexedValue : iterableL1) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.m151181c()), (JavaTypeQualifiers) indexedValue.m151182d());
                }
                this.f177819c = TuplesKt.m150704a(type, new TypeEnhancementInfo(linkedHashMap));
            }

            /* JADX INFO: renamed from: d */
            public final void m154022d(JvmPrimitiveType type) {
                Intrinsics.m151744j(type, "type");
                String strM156665d = type.m156665d();
                Intrinsics.m151743i(strM156665d, "type.desc");
                this.f177819c = TuplesKt.m150704a(strM156665d, null);
            }
        }

        public ClassEnhancementBuilder(SignatureEnhancementBuilder signatureEnhancementBuilder, String className) {
            Intrinsics.m151744j(className, "className");
            this.f177816b = signatureEnhancementBuilder;
            this.f177815a = className;
        }

        /* JADX INFO: renamed from: a */
        public final void m154017a(String name, Function1 block) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(block, "block");
            Map map = this.f177816b.f177814a;
            FunctionEnhancementBuilder functionEnhancementBuilder = new FunctionEnhancementBuilder(this, name);
            block.invoke(functionEnhancementBuilder);
            Pair pairM154019a = functionEnhancementBuilder.m154019a();
            map.put(pairM154019a.m150681e(), pairM154019a.m150682f());
        }

        /* JADX INFO: renamed from: b */
        public final String m154018b() {
            return this.f177815a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map m154016b() {
        return this.f177814a;
    }
}
