package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public enum DescriptorRendererModifier {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);


    /* JADX INFO: renamed from: c */
    public static final Companion f179083c = new Companion(null);

    /* JADX INFO: renamed from: d */
    public static final Set f179084d;

    /* JADX INFO: renamed from: f */
    public static final Set f179085f;

    /* JADX INFO: renamed from: b */
    private final boolean f179101b;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DescriptorRendererModifier[] descriptorRendererModifierArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (DescriptorRendererModifier descriptorRendererModifier : descriptorRendererModifierArrValues) {
            if (descriptorRendererModifier.f179101b) {
                arrayList.add(descriptorRendererModifier);
            }
        }
        f179084d = CollectionsKt.m151147t1(arrayList);
        f179085f = ArraysKt.m150943K1(values());
    }

    DescriptorRendererModifier(boolean z2) {
        this.f179101b = z2;
    }
}
