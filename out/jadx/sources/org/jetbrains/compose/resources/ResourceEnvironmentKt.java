package org.jetbrains.compose.resources;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.text.intl.Locale;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001b\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\" \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lorg/jetbrains/compose/resources/ResourceEnvironment;", "g", "()Lorg/jetbrains/compose/resources/ResourceEnvironment;", "Lorg/jetbrains/compose/resources/Resource;", "environment", "Lorg/jetbrains/compose/resources/ResourceItem;", "f", "(Lorg/jetbrains/compose/resources/Resource;Lorg/jetbrains/compose/resources/ResourceEnvironment;)Lorg/jetbrains/compose/resources/ResourceItem;", "", "Lorg/jetbrains/compose/resources/Qualifier;", "qualifier", "a", "(Ljava/util/List;Lorg/jetbrains/compose/resources/Qualifier;)Ljava/util/List;", "Lorg/jetbrains/compose/resources/DensityQualifier;", "density", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Lorg/jetbrains/compose/resources/DensityQualifier;)Ljava/util/List;", "Lorg/jetbrains/compose/resources/LanguageQualifier;", "language", "Lorg/jetbrains/compose/resources/RegionQualifier;", TtmlNode.TAG_REGION, "c", "(Ljava/util/List;Lorg/jetbrains/compose/resources/LanguageQualifier;Lorg/jetbrains/compose/resources/RegionQualifier;)Ljava/util/List;", "Lorg/jetbrains/compose/resources/ComposeEnvironment;", "Lorg/jetbrains/compose/resources/ComposeEnvironment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lorg/jetbrains/compose/resources/ComposeEnvironment;", "DefaultComposeEnvironment", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "e", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalComposeEnvironment", "Lkotlin/reflect/KFunction0;", "Lkotlin/reflect/KFunction;", "getGetResourceEnvironment", "()Lkotlin/reflect/KFunction;", "setGetResourceEnvironment", "(Lkotlin/reflect/KFunction;)V", "getResourceEnvironment", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ResourceEnvironmentKt {

    /* JADX INFO: renamed from: a */
    private static final ComposeEnvironment f186134a = new ComposeEnvironment() { // from class: org.jetbrains.compose.resources.ResourceEnvironmentKt$DefaultComposeEnvironment$1
        @Override // org.jetbrains.compose.resources.ComposeEnvironment
        /* JADX INFO: renamed from: a */
        public ResourceEnvironment mo163618a(Composer composer, int i3) {
            composer.mo14936q(1808039825);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1808039825, i3, -1, "org.jetbrains.compose.resources.DefaultComposeEnvironment.<no name provided>.rememberEnvironment (ResourceEnvironment.kt:44)");
            }
            Locale localeM23185a = Locale.INSTANCE.m23185a();
            boolean zM3990a = DarkThemeKt.m3990a(composer, 0);
            Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
            composer.mo14936q(1697238779);
            boolean zMo14935p = composer.mo14935p(localeM23185a) | composer.mo14938s(zM3990a) | composer.mo14935p(density);
            Object objMo14909L = composer.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new ResourceEnvironment(new LanguageQualifier(localeM23185a.m23181a()), new RegionQualifier(localeM23185a.m23183c()), ThemeQualifier.INSTANCE.m163729a(zM3990a), DensityQualifier.INSTANCE.m163622a(density.getDensity()));
                composer.mo14902E(objMo14909L);
            }
            ResourceEnvironment resourceEnvironment = (ResourceEnvironment) objMo14909L;
            composer.mo14933n();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return resourceEnvironment;
        }
    };

    /* JADX INFO: renamed from: b */
    private static final ProvidableCompositionLocal f186135b = CompositionLocalKt.m15174g(new Function0<ComposeEnvironment>() { // from class: org.jetbrains.compose.resources.ResourceEnvironmentKt$LocalComposeEnvironment$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComposeEnvironment invoke() {
            return ResourceEnvironmentKt.m163673d();
        }
    });

    /* JADX INFO: renamed from: c */
    private static KFunction f186136c = ResourceEnvironmentKt$getResourceEnvironment$1.f186138b;

    /* JADX INFO: renamed from: a */
    private static final List m163670a(List list, Qualifier qualifier) {
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Set qualifiers = ((ResourceItem) obj).getQualifiers();
            if (!(qualifiers instanceof Collection) || !qualifiers.isEmpty()) {
                Iterator it = qualifiers.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m151739e((Qualifier) it.next(), qualifier)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            Set qualifiers2 = ((ResourceItem) obj2).getQualifiers();
            if (!(qualifiers2 instanceof Collection) || !qualifiers2.isEmpty()) {
                Iterator it2 = qualifiers2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (((Qualifier) it2.next()).getClass() != qualifier.getClass());
            }
            arrayList2.add(obj2);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    private static final List m163671b(List list, DensityQualifier densityQualifier) {
        List listN = CollectionsKt.m151042n();
        EnumEntries enumEntriesM163620c = DensityQualifier.m163620c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumEntriesM163620c) {
            if (((DensityQualifier) obj).getDpi() >= densityQualifier.getDpi()) {
                arrayList.add(obj);
            }
        }
        for (DensityQualifier densityQualifier2 : CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: org.jetbrains.compose.resources.ResourceEnvironmentKt$filterByDensity$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ComparisonsKt.m151394d(Integer.valueOf(((DensityQualifier) obj2).getDpi()), Integer.valueOf(((DensityQualifier) obj3).getDpi()));
            }
        })) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                Set qualifiers = ((ResourceItem) obj2).getQualifiers();
                if (!(qualifiers instanceof Collection) || !qualifiers.isEmpty()) {
                    Iterator it = qualifiers.iterator();
                    while (it.hasNext()) {
                        if (((Qualifier) it.next()) == densityQualifier2) {
                            arrayList2.add(obj2);
                            break;
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                listN = arrayList2;
                break;
            }
            listN = arrayList2;
        }
        if (!listN.isEmpty()) {
            return listN;
        }
        List listQ0 = CollectionsKt.m151103Q0(DensityQualifier.m163620c(), DensityQualifier.LDPI);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listQ0) {
            if (((DensityQualifier) obj3).getDpi() < densityQualifier.getDpi()) {
                arrayList3.add(obj3);
            }
        }
        for (DensityQualifier densityQualifier3 : CollectionsKt.m151116d1(arrayList3, new Comparator() { // from class: org.jetbrains.compose.resources.ResourceEnvironmentKt$filterByDensity$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(Object obj4, Object obj5) {
                return ComparisonsKt.m151394d(Integer.valueOf(((DensityQualifier) obj5).getDpi()), Integer.valueOf(((DensityQualifier) obj4).getDpi()));
            }
        })) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list) {
                Set qualifiers2 = ((ResourceItem) obj4).getQualifiers();
                if (!(qualifiers2 instanceof Collection) || !qualifiers2.isEmpty()) {
                    Iterator it2 = qualifiers2.iterator();
                    while (it2.hasNext()) {
                        if (((Qualifier) it2.next()) == densityQualifier3) {
                            arrayList4.add(obj4);
                            break;
                        }
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                listN = arrayList4;
                break;
            }
            listN = arrayList4;
        }
        if (!listN.isEmpty()) {
            return listN;
        }
        List list2 = list;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list2) {
            Set qualifiers3 = ((ResourceItem) obj5).getQualifiers();
            if (!(qualifiers3 instanceof Collection) || !qualifiers3.isEmpty()) {
                Iterator it3 = qualifiers3.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (!(((Qualifier) it3.next()) instanceof DensityQualifier));
            }
            arrayList5.add(obj5);
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : list2) {
            Set qualifiers4 = ((ResourceItem) obj6).getQualifiers();
            if (!(qualifiers4 instanceof Collection) || !qualifiers4.isEmpty()) {
                Iterator it4 = qualifiers4.iterator();
                while (it4.hasNext()) {
                    if (((Qualifier) it4.next()) == DensityQualifier.LDPI) {
                        arrayList6.add(obj6);
                        break;
                    }
                }
            }
        }
        return arrayList6;
    }

    /* JADX INFO: renamed from: c */
    private static final List m163672c(List list, LanguageQualifier languageQualifier, RegionQualifier regionQualifier) {
        Qualifier qualifier;
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Set qualifiers = ((ResourceItem) obj).getQualifiers();
            if (!(qualifiers instanceof Collection) || !qualifiers.isEmpty()) {
                Iterator it = qualifiers.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m151739e((Qualifier) it.next(), languageQualifier)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            Set qualifiers2 = ((ResourceItem) obj2).getQualifiers();
            if (!(qualifiers2 instanceof Collection) || !qualifiers2.isEmpty()) {
                Iterator it2 = qualifiers2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.m151739e((Qualifier) it2.next(), regionQualifier)) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList) {
            Set qualifiers3 = ((ResourceItem) obj3).getQualifiers();
            if (!(qualifiers3 instanceof Collection) || !qualifiers3.isEmpty()) {
                Iterator it3 = qualifiers3.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (!(((Qualifier) it3.next()) instanceof RegionQualifier));
            }
            arrayList3.add(obj3);
        }
        if (!arrayList3.isEmpty()) {
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list2) {
            Set qualifiers4 = ((ResourceItem) obj4).getQualifiers();
            if (!(qualifiers4 instanceof Collection) || !qualifiers4.isEmpty()) {
                Iterator it4 = qualifiers4.iterator();
                do {
                    if (it4.hasNext()) {
                        qualifier = (Qualifier) it4.next();
                        if (qualifier instanceof LanguageQualifier) {
                            break;
                        }
                    }
                } while (!(qualifier instanceof RegionQualifier));
            }
            arrayList4.add(obj4);
        }
        return arrayList4;
    }

    /* JADX INFO: renamed from: d */
    public static final ComposeEnvironment m163673d() {
        return f186134a;
    }

    /* JADX INFO: renamed from: e */
    public static final ProvidableCompositionLocal m163674e() {
        return f186135b;
    }

    /* JADX INFO: renamed from: f */
    public static final ResourceItem m163675f(Resource resource, ResourceEnvironment environment) {
        Intrinsics.m151744j(resource, "<this>");
        Intrinsics.m151744j(environment, "environment");
        List listM163672c = m163672c(CollectionsKt.m151137o1(resource.getItems()), environment.getLanguage(), environment.getRegion());
        if (listM163672c.size() == 1) {
            return (ResourceItem) CollectionsKt.m151148u0(listM163672c);
        }
        List listM163670a = m163670a(listM163672c, environment.getTheme());
        if (listM163670a.size() == 1) {
            return (ResourceItem) CollectionsKt.m151148u0(listM163670a);
        }
        List listM163671b = m163671b(listM163670a, environment.getDensity());
        if (listM163671b.size() == 1) {
            return (ResourceItem) CollectionsKt.m151148u0(listM163671b);
        }
        if (listM163671b.isEmpty()) {
            throw new IllegalStateException(("Resource with ID='" + resource.getId() + "' not found").toString());
        }
        throw new IllegalStateException(("Resource with ID='" + resource.getId() + "' has more than one file: " + CollectionsKt.m151091E0(listM163671b, null, null, null, 0, null, new Function1<ResourceItem, CharSequence>() { // from class: org.jetbrains.compose.resources.ResourceEnvironmentKt$getResourceItemByEnvironment$4$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(ResourceItem it) {
                Intrinsics.m151744j(it, "it");
                return it.getPath();
            }
        }, 31, null)).toString());
    }

    /* JADX INFO: renamed from: g */
    public static final ResourceEnvironment m163676g() {
        return (ResourceEnvironment) ((Function0) f186136c).invoke();
    }
}
