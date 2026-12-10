package kotlinx.serialization.modules;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PlatformKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJX\u0010\u0011\u001a\u00020\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042/\u0010\u0010\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0018\u001a\u00020\b\"\b\b\u0000\u0010\u0013*\u00020\u0002\"\b\b\u0001\u0010\u0014*\u00028\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019JR\u0010\u001d\u001a\u00020\b\"\b\b\u0000\u0010\u0013*\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042)\u0010\u001c\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001a\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b0\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0012JT\u0010\"\u001a\u00020\b\"\b\b\u0000\u0010\u0013*\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042+\u0010!\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001f\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 0\u000bH\u0016¢\u0006\u0004\b\"\u0010\u0012J9\u0010'\u001a\u00020\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0010\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b'\u0010(JZ\u0010)\u001a\u00020\b\"\b\b\u0000\u0010\u0013*\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042)\u0010\u001c\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001a\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b0\u000b2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b)\u0010*J\\\u0010+\u001a\u00020\b\"\b\b\u0000\u0010\u0013*\u00020\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042+\u0010!\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001f\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 0\u000b2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b+\u0010*JW\u0010.\u001a\u00020\b\"\b\b\u0000\u0010\u0013*\u00020\u0002\"\b\b\u0001\u0010\u0014*\u00028\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\b\b\u0002\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b.\u0010/R$\u00102\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020$008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00101R8\u00103\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000600008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R<\u00105\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001b0\u000bj\u0006\u0012\u0002\b\u0003`4008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00101R4\u00106\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000600008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101RO\u00108\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u001f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010 0\u000bj\u0006\u0012\u0002\b\u0003`7008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00101R\u0016\u0010:\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00109¨\u0006;"}, m150671d2 = {"Lkotlinx/serialization/modules/SerializersModuleBuilder;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "kClass", "Lkotlinx/serialization/KSerializer;", "serializer", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", IronSourceConstants.EVENTS_PROVIDER, "e", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "c", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "value", "Lkotlinx/serialization/SerializationStrategy;", "defaultSerializerProvider", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "className", "Lkotlinx/serialization/DeserializationStrategy;", "defaultDeserializerProvider", "a", "forClass", "Lkotlinx/serialization/modules/ContextualProvider;", "", "allowOverwrite", "j", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/modules/ContextualProvider;Z)V", "g", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;Z)V", "f", "concreteClass", "concreteSerializer", "h", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;Z)V", "", "Ljava/util/Map;", "class2ContextualProvider", "polyBase2Serializers", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "polyBase2DefaultSerializerProvider", "polyBase2NamedSerializers", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "polyBase2DefaultDeserializerProvider", "Z", "hasInterfaceContextualSerializers", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SerializersModuleBuilder implements SerializersModuleCollector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map class2ContextualProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map polyBase2Serializers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map polyBase2DefaultSerializerProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map polyBase2NamedSerializers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map polyBase2DefaultDeserializerProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean hasInterfaceContextualSerializers;

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m160767i(SerializersModuleBuilder serializersModuleBuilder, KClass kClass, KClass kClass2, KSerializer kSerializer, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        serializersModuleBuilder.m160771h(kClass, kClass2, kSerializer, z2);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m160768k(SerializersModuleBuilder serializersModuleBuilder, KClass kClass, ContextualProvider contextualProvider, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        serializersModuleBuilder.m160772j(kClass, contextualProvider, z2);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: a */
    public void mo160705a(KClass baseClass, Function1 defaultDeserializerProvider) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(defaultDeserializerProvider, "defaultDeserializerProvider");
        m160769f(baseClass, defaultDeserializerProvider, false);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: b */
    public void mo160706b(KClass baseClass, Function1 defaultSerializerProvider) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(defaultSerializerProvider, "defaultSerializerProvider");
        m160770g(baseClass, defaultSerializerProvider, false);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: c */
    public void mo160707c(KClass baseClass, KClass actualClass, KSerializer actualSerializer) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(actualClass, "actualClass");
        Intrinsics.m151744j(actualSerializer, "actualSerializer");
        m160767i(this, baseClass, actualClass, actualSerializer, false, 8, null);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: d */
    public void mo160708d(KClass kClass, KSerializer serializer) {
        Intrinsics.m151744j(kClass, "kClass");
        Intrinsics.m151744j(serializer, "serializer");
        m160768k(this, kClass, new ContextualProvider.Argless(serializer), false, 4, null);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: e */
    public void mo160709e(KClass kClass, Function1 provider) {
        Intrinsics.m151744j(kClass, "kClass");
        Intrinsics.m151744j(provider, "provider");
        m160768k(this, kClass, new ContextualProvider.WithTypeArguments(provider), false, 4, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m160769f(KClass baseClass, Function1 defaultDeserializerProvider, boolean allowOverwrite) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(defaultDeserializerProvider, "defaultDeserializerProvider");
        Function1 function1 = (Function1) this.polyBase2DefaultDeserializerProvider.get(baseClass);
        if (function1 == null || Intrinsics.m151739e(function1, defaultDeserializerProvider) || allowOverwrite) {
            this.polyBase2DefaultDeserializerProvider.put(baseClass, defaultDeserializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + baseClass + " is already registered: " + function1);
    }

    /* JADX INFO: renamed from: g */
    public final void m160770g(KClass baseClass, Function1 defaultSerializerProvider, boolean allowOverwrite) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(defaultSerializerProvider, "defaultSerializerProvider");
        Function1 function1 = (Function1) this.polyBase2DefaultSerializerProvider.get(baseClass);
        if (function1 == null || Intrinsics.m151739e(function1, defaultSerializerProvider) || allowOverwrite) {
            this.polyBase2DefaultSerializerProvider.put(baseClass, defaultSerializerProvider);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + baseClass + " is already registered: " + function1);
    }

    /* JADX INFO: renamed from: h */
    public final void m160771h(KClass baseClass, KClass concreteClass, KSerializer concreteSerializer, boolean allowOverwrite) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(concreteClass, "concreteClass");
        Intrinsics.m151744j(concreteSerializer, "concreteSerializer");
        String serialName = concreteSerializer.getDescriptor().getSerialName();
        Map map = this.polyBase2Serializers;
        Object map2 = map.get(baseClass);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(baseClass, map2);
        }
        Map map3 = (Map) map2;
        KSerializer kSerializer = (KSerializer) map3.get(concreteClass);
        Map map4 = this.polyBase2NamedSerializers;
        Object map5 = map4.get(baseClass);
        if (map5 == null) {
            map5 = new HashMap();
            map4.put(baseClass, map5);
        }
        Map map6 = (Map) map5;
        if (allowOverwrite) {
            if (kSerializer != null) {
                map6.remove(kSerializer.getDescriptor().getSerialName());
            }
            map3.put(concreteClass, concreteSerializer);
            map6.put(serialName, concreteSerializer);
            return;
        }
        if (kSerializer != null) {
            if (!Intrinsics.m151739e(kSerializer, concreteSerializer)) {
                throw new SerializerAlreadyRegisteredException(baseClass, concreteClass);
            }
        }
        KSerializer kSerializer2 = (KSerializer) map6.get(serialName);
        if (kSerializer2 == null) {
            map3.put(concreteClass, concreteSerializer);
            map6.put(serialName, concreteSerializer);
            return;
        }
        Object obj = this.polyBase2Serializers.get(baseClass);
        Intrinsics.m151741g(obj);
        for (Object obj2 : MapsKt.m151222G((Map) obj)) {
            if (((Map.Entry) obj2).getValue() == kSerializer2) {
                throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + serialName + "': '" + concreteClass + "' and '" + ((Map.Entry) obj2) + '\'');
            }
        }
        obj2 = null;
        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + baseClass + "' have the same serial name '" + serialName + "': '" + concreteClass + "' and '" + ((Map.Entry) obj2) + '\'');
    }

    /* JADX INFO: renamed from: j */
    public final void m160772j(KClass forClass, ContextualProvider provider, boolean allowOverwrite) {
        ContextualProvider contextualProvider;
        Intrinsics.m151744j(forClass, "forClass");
        Intrinsics.m151744j(provider, "provider");
        if (allowOverwrite || (contextualProvider = (ContextualProvider) this.class2ContextualProvider.get(forClass)) == null || Intrinsics.m151739e(contextualProvider, provider)) {
            this.class2ContextualProvider.put(forClass, provider);
            if (PlatformKt.m160214k(forClass)) {
                this.hasInterfaceContextualSerializers = true;
                return;
            }
            return;
        }
        throw new SerializerAlreadyRegisteredException("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
    }
}
