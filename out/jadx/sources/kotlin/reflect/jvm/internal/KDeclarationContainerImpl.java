package kotlin.reflect.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000 J2\u00020\u0001:\u0003KLMB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\r\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u000f\u001a\u0004\u0018\u00010\f*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012*\u0006\u0012\u0002\b\u00030\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\u00020\u00192\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00152\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00112\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010#\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u0006\u001a\u00020%H&¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020*0&2\u0006\u0010\u0006\u001a\u00020%H&¢\u0006\u0004\b+\u0010)J\u0019\u0010-\u001a\u0004\u0018\u00010'2\u0006\u0010,\u001a\u00020\u001eH&¢\u0006\u0004\b-\u0010.J)\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003030&2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0004¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\u00020'2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020*2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b;\u0010<J'\u0010>\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\n¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b@\u0010AJ\u001b\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\bB\u0010AR\u0018\u0010E\u001a\u0006\u0012\u0002\b\u00030\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020F0&8&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006N"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "<init>", "()V", "Ljava/lang/Class;", "", "name", "", "parameterTypes", "returnType", "", "isStaticDefault", "Ljava/lang/reflect/Method;", "L", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "O", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "Ljava/lang/reflect/Constructor;", "N", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", "result", CampaignEx.JSON_KEY_DESC, "isConstructor", "", "h", "(Ljava/util/List;Ljava/lang/String;Z)V", "J", "(Ljava/lang/String;)Ljava/util/List;", "", "begin", TtmlNode.END, "M", "(Ljava/lang/String;II)Ljava/lang/Class;", "K", "(Ljava/lang/String;)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "H", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "B", "index", "D", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "scope", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "belonginess", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "E", "(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;)Ljava/util/Collection;", InAppPurchaseMetaData.KEY_SIGNATURE, "w", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "s", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "v", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "isMember", "r", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "l", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", CampaignEx.JSON_KEY_AD_Q, "F", "()Ljava/lang/Class;", "methodOwner", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "z", "()Ljava/util/Collection;", "constructorDescriptors", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "Data", "MemberBelonginess", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final Class f176233c = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: d */
    private static final Regex f176234d = new Regex("<v#(\\d+)>");

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Companion;", "", "<init>", "()V", "Lkotlin/text/Regex;", "LOCAL_PROPERTY_SIGNATURE", "Lkotlin/text/Regex;", "a", "()Lkotlin/text/Regex;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Regex m152146a() {
            return KDeclarationContainerImpl.f176234d;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "a", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public abstract class Data {

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ KProperty[] f176236c = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal moduleData;

        public Data() {
            this.moduleData = ReflectProperties.m152251d(new Function0<RuntimeModuleData>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$Data$moduleData$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final RuntimeModuleData invoke() {
                    return ModuleByClassLoaderKt.m152247a(kDeclarationContainerImpl.getJClass());
                }
            });
        }

        /* JADX INFO: renamed from: a */
        public final RuntimeModuleData m152147a() {
            Object objM152255c = this.moduleData.m152255c(this, f176236c[0]);
            Intrinsics.m151743i(objM152255c, "<get-moduleData>(...)");
            return (RuntimeModuleData) objM152255c;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0084\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\u0007j\u0002\b\t¨\u0006\n"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "<init>", "(Ljava/lang/String;I)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "member", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z", "c", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    protected enum MemberBelonginess {
        DECLARED,
        INHERITED;

        /* JADX INFO: renamed from: b */
        public final boolean m152150b(CallableMemberDescriptor member) {
            Intrinsics.m151744j(member, "member");
            return member.getKind().m152673a() == (this == DECLARED);
        }
    }

    /* JADX INFO: renamed from: J */
    private final List m152128J(String desc) {
        int iJ0;
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        while (desc.charAt(i3) != ')') {
            int i4 = i3;
            while (desc.charAt(i4) == '[') {
                i4++;
            }
            char cCharAt = desc.charAt(i4);
            if (StringsKt.m158005V("VZCBSIFJD", cCharAt, false, 2, null)) {
                iJ0 = i4 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
                }
                iJ0 = StringsKt.m158033j0(desc, ';', i3, false, 4, null) + 1;
            }
            arrayList.add(m152131M(desc, i3, iJ0));
            i3 = iJ0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    private final Class m152129K(String desc) {
        return m152131M(desc, StringsKt.m158033j0(desc, ')', 0, false, 6, null) + 1, desc.length());
    }

    /* JADX INFO: renamed from: L */
    private final Method m152130L(Class cls, String str, Class[] clsArr, Class cls2, boolean z2) {
        Method methodM152130L;
        if (z2) {
            clsArr[0] = cls;
        }
        Method methodM152133O = m152133O(cls, str, clsArr, cls2);
        if (methodM152133O != null) {
            return methodM152133O;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodM152130L = m152130L(superclass, str, clsArr, cls2, z2)) != null) {
            return methodM152130L;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.m151743i(interfaces, "interfaces");
        for (Class<?> superInterface : interfaces) {
            Intrinsics.m151743i(superInterface, "superInterface");
            Method methodM152130L2 = m152130L(superInterface, str, clsArr, cls2, z2);
            if (methodM152130L2 != null) {
                return methodM152130L2;
            }
            if (z2) {
                Class clsM153168a = ReflectJavaClassFinderKt.m153168a(ReflectClassUtilKt.m153219f(superInterface), superInterface.getName() + "$DefaultImpls");
                if (clsM153168a != null) {
                    clsArr[0] = superInterface;
                    Method methodM152133O2 = m152133O(clsM153168a, str, clsArr, cls2);
                    if (methodM152133O2 != null) {
                        return methodM152133O2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    private final Class m152131M(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'L') {
            ClassLoader classLoaderM153219f = ReflectClassUtilKt.m153219f(getJClass());
            String strSubstring = desc.substring(begin + 1, end - 1);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Class<?> clsLoadClass = classLoaderM153219f.loadClass(StringsKt.m157962I(strSubstring, '/', '.', false, 4, null));
            Intrinsics.m151743i(clsLoadClass, "jClass.safeClassLoader.l…d - 1).replace('/', '.'))");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            return UtilKt.m152284f(m152131M(desc, begin + 1, end));
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            Intrinsics.m151743i(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == 'C') {
            return Character.TYPE;
        }
        if (cCharAt == 'B') {
            return Byte.TYPE;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'D') {
            return Double.TYPE;
        }
        throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
    }

    /* JADX INFO: renamed from: N */
    private final Constructor m152132N(Class cls, List list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: O */
    private final Method m152133O(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.m151739e(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.m151743i(declaredMethods, "declaredMethods");
            for (Method method : declaredMethods) {
                if (Intrinsics.m151739e(method.getName(), str) && Intrinsics.m151739e(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m152136h(List result, String desc, boolean isConstructor) {
        List listM152128J = m152128J(desc);
        result.addAll(listM152128J);
        int size = (listM152128J.size() + 31) / 32;
        for (int i3 = 0; i3 < size; i3++) {
            Class TYPE = Integer.TYPE;
            Intrinsics.m151743i(TYPE, "TYPE");
            result.add(TYPE);
        }
        if (!isConstructor) {
            result.add(Object.class);
            return;
        }
        Class DEFAULT_CONSTRUCTOR_MARKER = f176233c;
        result.remove(DEFAULT_CONSTRUCTOR_MARKER);
        Intrinsics.m151743i(DEFAULT_CONSTRUCTOR_MARKER, "DEFAULT_CONSTRUCTOR_MARKER");
        result.add(DEFAULT_CONSTRUCTOR_MARKER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final int m152137y(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: renamed from: B */
    public abstract Collection mo152019B(Name name);

    /* JADX INFO: renamed from: D */
    public abstract PropertyDescriptor mo152020D(int index);

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    /* JADX INFO: renamed from: E */
    protected final Collection m152138E(MemberScope scope, MemberBelonginess belonginess) {
        KCallableImpl kCallableImpl;
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(belonginess, "belonginess");
        CreateKCallableVisitor createKCallableVisitor = new CreateKCallableVisitor(this) { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$getMembers$visitor$1
            {
                super(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorVisitorEmptyBodies, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public KCallableImpl mo152154f(ConstructorDescriptor descriptor, Unit data) {
                Intrinsics.m151744j(descriptor, "descriptor");
                Intrinsics.m151744j(data, "data");
                throw new IllegalStateException("No constructors should appear here: " + descriptor);
            }
        };
        Collection<DeclarationDescriptor> collectionM156711a = ResolutionScope.DefaultImpls.m156711a(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (DeclarationDescriptor declarationDescriptor : collectionM156711a) {
            if (declarationDescriptor instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) declarationDescriptor;
                if (Intrinsics.m151739e(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f176749h) || !belonginess.m152150b(callableMemberDescriptor)) {
                    kCallableImpl = null;
                } else {
                    kCallableImpl = (KCallableImpl) declarationDescriptor.mo152675V(createKCallableVisitor, Unit.f175455a);
                }
            } else {
                kCallableImpl = null;
            }
            if (kCallableImpl != null) {
                arrayList.add(kCallableImpl);
            }
        }
        return CollectionsKt.m151137o1(arrayList);
    }

    /* JADX INFO: renamed from: F */
    protected Class mo152139F() {
        Class clsM153220g = ReflectClassUtilKt.m153220g(getJClass());
        return clsM153220g == null ? getJClass() : clsM153220g;
    }

    /* JADX INFO: renamed from: H */
    public abstract Collection mo152021H(Name name);

    /* JADX INFO: renamed from: l */
    public final Constructor m152140l(String desc) {
        Intrinsics.m151744j(desc, "desc");
        return m152132N(getJClass(), m152128J(desc));
    }

    /* JADX INFO: renamed from: q */
    public final Constructor m152141q(String desc) {
        Intrinsics.m151744j(desc, "desc");
        Class jClass = getJClass();
        ArrayList arrayList = new ArrayList();
        m152136h(arrayList, desc, true);
        Unit unit = Unit.f175455a;
        return m152132N(jClass, arrayList);
    }

    /* JADX INFO: renamed from: r */
    public final Method m152142r(String name, String desc, boolean isMember) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(desc, "desc");
        if (Intrinsics.m151739e(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(getJClass());
        }
        m152136h(arrayList, desc, false);
        return m152130L(mo152139F(), name + "$default", (Class[]) arrayList.toArray(new Class[0]), m152129K(desc), isMember);
    }

    /* JADX INFO: renamed from: s */
    public final FunctionDescriptor m152143s(String name, String signature) {
        List listMo152019B;
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(signature, "signature");
        if (Intrinsics.m151739e(name, "<init>")) {
            listMo152019B = CollectionsKt.m151137o1(mo152022z());
        } else {
            Name nameM155663g = Name.m155663g(name);
            Intrinsics.m151743i(nameM155663g, "identifier(name)");
            listMo152019B = mo152019B(nameM155663g);
        }
        Collection collection = listMo152019B;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (Intrinsics.m151739e(RuntimeTypeMapper.f176357a.m152274g((FunctionDescriptor) obj).get_signature(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (FunctionDescriptor) CollectionsKt.m151111Y0(arrayList);
        }
        String strE0 = CollectionsKt.m151091E0(collection, "\n", null, null, 0, null, new Function1<FunctionDescriptor, CharSequence>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$findFunctionDescriptor$allMembers$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(FunctionDescriptor descriptor) {
                Intrinsics.m151744j(descriptor, "descriptor");
                return DescriptorRenderer.f179056j.mo156047q(descriptor) + " | " + RuntimeTypeMapper.f176357a.m152274g(descriptor).get_signature();
            }
        }, 30, null);
        StringBuilder sb = new StringBuilder();
        sb.append("Function '");
        sb.append(name);
        sb.append("' (JVM signature: ");
        sb.append(signature);
        sb.append(") not resolved in ");
        sb.append(this);
        sb.append(':');
        sb.append(strE0.length() == 0 ? " no members found" : '\n' + strE0);
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* JADX INFO: renamed from: v */
    public final Method m152144v(String name, String desc) {
        Method methodM152130L;
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(desc, "desc");
        if (Intrinsics.m151739e(name, "<init>")) {
            return null;
        }
        Class[] clsArr = (Class[]) m152128J(desc).toArray(new Class[0]);
        Class clsM152129K = m152129K(desc);
        Method methodM152130L2 = m152130L(mo152139F(), name, clsArr, clsM152129K, false);
        if (methodM152130L2 != null) {
            return methodM152130L2;
        }
        if (!mo152139F().isInterface() || (methodM152130L = m152130L(Object.class, name, clsArr, clsM152129K, false)) == null) {
            return null;
        }
        return methodM152130L;
    }

    /* JADX INFO: renamed from: w */
    public final PropertyDescriptor m152145w(String name, String signature) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(signature, "signature");
        MatchResult matchResultM157910g = f176234d.m157910g(signature);
        if (matchResultM157910g != null) {
            String str = (String) matchResultM157910g.mo157890a().getMatch().mo157892c().get(1);
            PropertyDescriptor propertyDescriptorMo152020D = mo152020D(Integer.parseInt(str));
            if (propertyDescriptorMo152020D != null) {
                return propertyDescriptorMo152020D;
            }
            throw new KotlinReflectionInternalError("Local property #" + str + " not found in " + getJClass());
        }
        Name nameM155663g = Name.m155663g(name);
        Intrinsics.m151743i(nameM155663g, "identifier(name)");
        Collection collectionMo152021H = mo152021H(nameM155663g);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo152021H) {
            if (Intrinsics.m151739e(RuntimeTypeMapper.f176357a.m152273f((PropertyDescriptor) obj).getString(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new KotlinReflectionInternalError("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (PropertyDescriptor) CollectionsKt.m151111Y0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            DescriptorVisibility visibility = ((PropertyDescriptor) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        final C24874x62283bb c24874x62283bb = new Function2<DescriptorVisibility, DescriptorVisibility, Integer>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$findPropertyDescriptor$mostVisibleProperties$2
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(DescriptorVisibility descriptorVisibility, DescriptorVisibility descriptorVisibility2) {
                Integer numM152712d = DescriptorVisibilities.m152712d(descriptorVisibility, descriptorVisibility2);
                return Integer.valueOf(numM152712d == null ? 0 : numM152712d.intValue());
            }
        };
        Collection collectionValues = MapsKt.m151199j(linkedHashMap, new Comparator(c24874x62283bb) { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$$Lambda$0

            /* JADX INFO: renamed from: b */
            private final Function2 f176235b;

            {
                this.f176235b = c24874x62283bb;
            }

            @Override // java.util.Comparator
            public int compare(Object obj3, Object obj4) {
                return KDeclarationContainerImpl.m152137y(this.f176235b, obj3, obj4);
            }
        }).values();
        Intrinsics.m151743i(collectionValues, "properties\n             …\n                }.values");
        List mostVisibleProperties = (List) CollectionsKt.m151092F0(collectionValues);
        if (mostVisibleProperties.size() == 1) {
            Intrinsics.m151743i(mostVisibleProperties, "mostVisibleProperties");
            return (PropertyDescriptor) CollectionsKt.m151148u0(mostVisibleProperties);
        }
        Name nameM155663g2 = Name.m155663g(name);
        Intrinsics.m151743i(nameM155663g2, "identifier(name)");
        String strE0 = CollectionsKt.m151091E0(mo152021H(nameM155663g2), "\n", null, null, 0, null, new Function1<PropertyDescriptor, CharSequence>() { // from class: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$findPropertyDescriptor$allMembers$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(PropertyDescriptor descriptor) {
                Intrinsics.m151744j(descriptor, "descriptor");
                return DescriptorRenderer.f179056j.mo156047q(descriptor) + " | " + RuntimeTypeMapper.f176357a.m152273f(descriptor).getString();
            }
        }, 30, null);
        StringBuilder sb = new StringBuilder();
        sb.append("Property '");
        sb.append(name);
        sb.append("' (JVM signature: ");
        sb.append(signature);
        sb.append(") not resolved in ");
        sb.append(this);
        sb.append(':');
        sb.append(strE0.length() == 0 ? " no members found" : '\n' + strE0);
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* JADX INFO: renamed from: z */
    public abstract Collection mo152022z();
}
