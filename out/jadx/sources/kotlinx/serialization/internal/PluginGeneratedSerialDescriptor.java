package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0096\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0003H\u0016¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010.\u001a\u0004\b/\u0010-R\u001a\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u00102\u001a\u0004\b3\u0010+R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0003058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00106R\"\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u000108058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00109R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010>R\"\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010@R%\u0010G\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030B058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR!\u0010K\u001a\b\u0012\u0004\u0012\u00020\u0001058@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010JR\u001b\u0010N\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010D\u001a\u0004\bM\u0010+R\u0014\u0010R\u001a\u00020O8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010W¨\u0006Y"}, m150671d2 = {"Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/internal/CachedNames;", "", "serialName", "Lkotlinx/serialization/internal/GeneratedSerializer;", "generatedSerializer", "", "elementsCount", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/internal/GeneratedSerializer;I)V", "", CampaignEx.JSON_KEY_AD_Q, "()Ljava/util/Map;", "name", "", "isOptional", "", "o", "(Ljava/lang/String;Z)V", "", "annotation", "v", "(Ljava/lang/annotation/Annotation;)V", "a", "w", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "i", "(I)Z", "", "g", "(I)Ljava/util/List;", "f", "(I)Ljava/lang/String;", "c", "(Ljava/lang/String;)I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/serialization/internal/GeneratedSerializer;", "I", "e", "added", "", "[Ljava/lang/String;", "names", "", "[Ljava/util/List;", "propertiesAnnotations", "Ljava/util/List;", "classAnnotations", "", "[Z", "elementsOptionality", "Ljava/util/Map;", "indices", "Lkotlinx/serialization/KSerializer;", "j", "Lkotlin/Lazy;", "s", "()[Lkotlinx/serialization/KSerializer;", "childSerializers", CampaignEx.JSON_KEY_AD_K, "t", "()[Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeParameterDescriptors", "l", "u", "_hashCode", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "kind", "getAnnotations", "()Ljava/util/List;", "annotations", "", "()Ljava/util/Set;", "serialNames", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public class PluginGeneratedSerialDescriptor implements SerialDescriptor, CachedNames {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String serialName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final GeneratedSerializer generatedSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int elementsCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int added;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String[] names;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List[] propertiesAnnotations;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List classAnnotations;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean[] elementsOptionality;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Map indices;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy childSerializers;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy typeParameterDescriptors;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy _hashCode;

    public PluginGeneratedSerialDescriptor(String serialName, GeneratedSerializer generatedSerializer, int i3) {
        Intrinsics.m151744j(serialName, "serialName");
        this.serialName = serialName;
        this.generatedSerializer = generatedSerializer;
        this.elementsCount = i3;
        this.added = -1;
        String[] strArr = new String[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            strArr[i4] = "[UNINITIALIZED]";
        }
        this.names = strArr;
        int i5 = this.elementsCount;
        this.propertiesAnnotations = new List[i5];
        this.elementsOptionality = new boolean[i5];
        this.indices = MapsKt.m151206k();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.childSerializers = LazyKt.m150665a(lazyThreadSafetyMode, new Function0() { // from class: kotlinx.serialization.internal.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PluginGeneratedSerialDescriptor.m160236r(this.f182792b);
            }
        });
        this.typeParameterDescriptors = LazyKt.m150665a(lazyThreadSafetyMode, new Function0() { // from class: kotlinx.serialization.internal.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PluginGeneratedSerialDescriptor.m160240y(this.f182793b);
            }
        });
        this._hashCode = LazyKt.m150665a(lazyThreadSafetyMode, new Function0() { // from class: kotlinx.serialization.internal.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PluginGeneratedSerialDescriptor.m160233n(this.f182794b));
            }
        });
    }

    public /* synthetic */ PluginGeneratedSerialDescriptor(String str, GeneratedSerializer generatedSerializer, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? null : generatedSerializer, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final int m160233n(PluginGeneratedSerialDescriptor this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return PluginGeneratedSerialDescriptorKt.m160245a(this$0, this$0.m160242t());
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m160234p(PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor, String str, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        pluginGeneratedSerialDescriptor.m160241o(str, z2);
    }

    /* JADX INFO: renamed from: q */
    private final Map m160235q() {
        HashMap map = new HashMap();
        int length = this.names.length;
        for (int i3 = 0; i3 < length; i3++) {
            map.put(this.names[i3], Integer.valueOf(i3));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final KSerializer[] m160236r(PluginGeneratedSerialDescriptor this$0) {
        KSerializer[] kSerializerArrChildSerializers;
        Intrinsics.m151744j(this$0, "this$0");
        GeneratedSerializer generatedSerializer = this$0.generatedSerializer;
        return (generatedSerializer == null || (kSerializerArrChildSerializers = generatedSerializer.childSerializers()) == null) ? PluginHelperInterfacesKt.f182731a : kSerializerArrChildSerializers;
    }

    /* JADX INFO: renamed from: s */
    private final KSerializer[] m160237s() {
        return (KSerializer[]) this.childSerializers.getValue();
    }

    /* JADX INFO: renamed from: u */
    private final int m160238u() {
        return ((Number) this._hashCode.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final CharSequence m160239x(PluginGeneratedSerialDescriptor this$0, int i3) {
        Intrinsics.m151744j(this$0, "this$0");
        return this$0.mo55171f(i3) + ": " + this$0.mo55169d(i3).getSerialName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final SerialDescriptor[] m160240y(PluginGeneratedSerialDescriptor this$0) {
        ArrayList arrayList;
        KSerializer[] kSerializerArrTypeParametersSerializers;
        Intrinsics.m151744j(this$0, "this$0");
        GeneratedSerializer generatedSerializer = this$0.generatedSerializer;
        if (generatedSerializer == null || (kSerializerArrTypeParametersSerializers = generatedSerializer.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                arrayList.add(kSerializer.getDescriptor());
            }
        }
        return Platform_commonKt.m160222b(arrayList);
    }

    @Override // kotlinx.serialization.internal.CachedNames
    /* JADX INFO: renamed from: a */
    public Set getSerialNames() {
        return this.indices.keySet();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: b */
    public boolean mo55167b() {
        return SerialDescriptor.DefaultImpls.m159937c(this);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: c */
    public int mo55168c(String name) {
        Intrinsics.m151744j(name, "name");
        Integer num = (Integer) this.indices.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: d */
    public SerialDescriptor mo55169d(int index) {
        return m160237s()[index].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getElementsCount() {
        return this.elementsCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof PluginGeneratedSerialDescriptor) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) other;
            if (Intrinsics.m151739e(getSerialName(), serialDescriptor.getSerialName()) && Arrays.equals(m160242t(), ((PluginGeneratedSerialDescriptor) other).m160242t()) && getElementsCount() == serialDescriptor.getElementsCount()) {
                int elementsCount = getElementsCount();
                for (int i3 = 0; i3 < elementsCount; i3++) {
                    if (Intrinsics.m151739e(mo55169d(i3).getSerialName(), serialDescriptor.mo55169d(i3).getSerialName()) && Intrinsics.m151739e(mo55169d(i3).getKind(), serialDescriptor.mo55169d(i3).getKind())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: f */
    public String mo55171f(int index) {
        return this.names[index];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: g */
    public List mo55172g(int index) {
        List list = this.propertiesAnnotations[index];
        return list == null ? CollectionsKt.m151042n() : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public List getAnnotations() {
        List list = this.classAnnotations;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialKind getKind() {
        return StructureKind.CLASS.f182610a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getSerialName() {
        return this.serialName;
    }

    public int hashCode() {
        return m160238u();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: i */
    public boolean mo55174i(int index) {
        return this.elementsOptionality[index];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: isInline */
    public boolean getIsInline() {
        return SerialDescriptor.DefaultImpls.m159936b(this);
    }

    /* JADX INFO: renamed from: o */
    public final void m160241o(String name, boolean isOptional) {
        Intrinsics.m151744j(name, "name");
        String[] strArr = this.names;
        int i3 = this.added + 1;
        this.added = i3;
        strArr[i3] = name;
        this.elementsOptionality[i3] = isOptional;
        this.propertiesAnnotations[i3] = null;
        if (i3 == this.elementsCount - 1) {
            this.indices = m160235q();
        }
    }

    /* JADX INFO: renamed from: t */
    public final SerialDescriptor[] m160242t() {
        return (SerialDescriptor[]) this.typeParameterDescriptors.getValue();
    }

    public String toString() {
        return CollectionsKt.m151091E0(RangesKt.m151920u(0, this.elementsCount), ", ", getSerialName() + '(', ")", 0, null, new Function1() { // from class: kotlinx.serialization.internal.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PluginGeneratedSerialDescriptor.m160239x(this.f182791b, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    /* JADX INFO: renamed from: v */
    public final void m160243v(Annotation annotation) {
        Intrinsics.m151744j(annotation, "annotation");
        List arrayList = this.propertiesAnnotations[this.added];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.propertiesAnnotations[this.added] = arrayList;
        }
        arrayList.add(annotation);
    }

    /* JADX INFO: renamed from: w */
    public final void m160244w(Annotation a3) {
        Intrinsics.m151744j(a3, "a");
        if (this.classAnnotations == null) {
            this.classAnnotations = new ArrayList(1);
        }
        List list = this.classAnnotations;
        Intrinsics.m151741g(list);
        list.add(a3);
    }
}
