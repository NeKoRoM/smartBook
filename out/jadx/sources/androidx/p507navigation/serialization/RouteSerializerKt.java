package androidx.p507navigation.serialization;

import androidx.p507navigation.NavType;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\u001a=\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\u0005*\u00020\t2\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0090\u0001\u0010\u0019\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\r2\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00050\u00032S\u0010\u0018\u001aO\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0005¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0011H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "route", "", "", "Landroidx/navigation/NavType;", "typeMap", "f", "(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/reflect/KType;", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Ljava/util/Map;)Landroidx/navigation/NavType;", "Lkotlinx/serialization/KSerializer;", "", "e", "(Lkotlinx/serialization/KSerializer;)I", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "argName", "navType", "", "operation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/serialization/KSerializer;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V", "fieldName", "fieldType", "className", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "navigation-common_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RouteSerializerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final NavType m39154c(SerialDescriptor serialDescriptor, Map map) {
        Object next;
        Iterator it = map.keySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!NavTypeConverterKt.m39130c(serialDescriptor, (KType) next));
        KType kType = (KType) next;
        NavType navTypeM39129b = kType != null ? (NavType) map.get(kType) : null;
        if (!(navTypeM39129b instanceof NavType)) {
            navTypeM39129b = null;
        }
        if (navTypeM39129b == null) {
            navTypeM39129b = NavTypeConverterKt.m39129b(serialDescriptor);
        }
        if (Intrinsics.m151739e(navTypeM39129b, UNKNOWN.f46130t)) {
            return null;
        }
        Intrinsics.m151742h(navTypeM39129b, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
        return navTypeM39129b;
    }

    /* JADX INFO: renamed from: d */
    private static final void m39155d(KSerializer kSerializer, Map map, Function3 function3) {
        int elementsCount = kSerializer.getDescriptor().getElementsCount();
        for (int i3 = 0; i3 < elementsCount; i3++) {
            String strMo55171f = kSerializer.getDescriptor().mo55171f(i3);
            NavType navType = (NavType) map.get(strMo55171f);
            if (navType == null) {
                throw new IllegalStateException(("Cannot locate NavType for argument [" + strMo55171f + ']').toString());
            }
            function3.invoke(Integer.valueOf(i3), strMo55171f, navType);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m39156e(KSerializer kSerializer) {
        Intrinsics.m151744j(kSerializer, "<this>");
        int iHashCode = kSerializer.getDescriptor().getSerialName().hashCode();
        int elementsCount = kSerializer.getDescriptor().getElementsCount();
        for (int i3 = 0; i3 < elementsCount; i3++) {
            iHashCode = (iHashCode * 31) + kSerializer.getDescriptor().mo55171f(i3).hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: f */
    public static final String m39157f(Object route, Map typeMap) {
        Intrinsics.m151744j(route, "route");
        Intrinsics.m151744j(typeMap, "typeMap");
        KSerializer kSerializerM159855b = SerializersKt.m159855b(Reflection.m151767b(route.getClass()));
        final Map mapM39149K = new RouteEncoder(kSerializerM159855b, typeMap).m39149K(route);
        final RouteBuilder routeBuilder = new RouteBuilder(kSerializerM159855b);
        m39155d(kSerializerM159855b, typeMap, new Function3<Integer, String, NavType<Object>, Unit>() { // from class: androidx.navigation.serialization.RouteSerializerKt$generateRouteWithArgs$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final void m39161b(int i3, String argName, NavType navType) {
                Intrinsics.m151744j(argName, "argName");
                Intrinsics.m151744j(navType, "navType");
                Object obj = mapM39149K.get(argName);
                Intrinsics.m151741g(obj);
                routeBuilder.m39135c(i3, argName, navType, (List) obj);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m39161b(((Number) obj).intValue(), (String) obj2, (NavType) obj3);
                return Unit.f175455a;
            }
        });
        return routeBuilder.m39137e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final String m39158g(String str, String str2, String str3, String str4) {
        return "Route " + str3 + " could not find any NavType for argument " + str + " of type " + str2 + " - typeMap received was " + str4;
    }
}
