package androidx.compose.foundation.text;

import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u001af\u0010\u000e\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007j\u0002`\r0\u00060\u0005*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a@\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00002'\u0010\u0014\u001a#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007j\u0002`\r0\u0006H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\"Q\u0010\u0018\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007j\u0002`\r0\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017*:\b\u0000\u0010\u0019\"\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u00072\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007*\u0018\b\u0000\u0010\u001a\"\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "", "", "Landroidx/compose/foundation/text/InlineTextContent;", "inlineContent", "Lkotlin/Pair;", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "Landroidx/compose/foundation/text/PlaceholderRange;", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/foundation/text/InlineContentRange;", "c", "(Landroidx/compose/ui/text/AnnotatedString;Ljava/util/Map;)Lkotlin/Pair;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/AnnotatedString;)Z", "text", "inlineContents", "a", "(Landroidx/compose/ui/text/AnnotatedString;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Pair;", "EmptyInlineContent", "InlineContentRange", "PlaceholderRange", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnnotatedStringResolveInlineContentKt {

    /* JADX INFO: renamed from: a */
    private static final Pair f9528a = new Pair(CollectionsKt.m151042n(), CollectionsKt.m151042n());

    /* JADX INFO: renamed from: a */
    public static final void m6893a(final AnnotatedString annotatedString, final List list, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1794596951);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(annotatedString) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(list) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1794596951, i4, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:73)");
            }
            int size = list.size();
            int i5 = 0;
            int i6 = 0;
            while (i6 < size) {
                AnnotatedString.Range range = (AnnotatedString.Range) list.get(i6);
                Function3 function3 = (Function3) range.getItem();
                int start = range.getStart();
                int end = range.getEnd();
                AnnotatedStringResolveInlineContentKt$InlineChildren$1$2 annotatedStringResolveInlineContentKt$InlineChildren$1$2 = new MeasurePolicy() { // from class: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$1$2
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list2, long j3) {
                        final ArrayList arrayList = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i7 = 0; i7 < size2; i7++) {
                            arrayList.add(((Measurable) list2.get(i7)).mo19637f0(j3));
                        }
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), Constraints.m23517k(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m6896b(Placeable.PlacementScope placementScope) {
                                List list3 = arrayList;
                                int size3 = list3.size();
                                for (int i8 = 0; i8 < size3; i8++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list3.get(i8), 0, 0, 0.0f, 4, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m6896b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list2, int i7) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list2, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list2, int i7) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list2, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list2, int i7) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list2, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list2, int i7) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list2, i7);
                    }
                };
                Modifier.Companion companion = Modifier.INSTANCE;
                int iM14891a = ComposablesKt.m14891a(composerMo14944y, i5);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion2.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, annotatedStringResolveInlineContentKt$InlineChildren$1$2, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                Function2 function2M19970b = companion2.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                function3.invoke(annotatedString.subSequence(start, end).getText(), composerMo14944y, 0);
                composerMo14944y.mo14926g();
                i6++;
                i5 = 0;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m6897b(Composer composer2, int i7) {
                    AnnotatedStringResolveInlineContentKt.m6893a(annotatedString, list, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m6897b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m6894b(AnnotatedString annotatedString) {
        return annotatedString.m22003o("androidx.compose.foundation.text.inlineContent", 0, annotatedString.getText().length());
    }

    /* JADX INFO: renamed from: c */
    public static final Pair m6895c(AnnotatedString annotatedString, Map map) {
        if (map == null || map.isEmpty()) {
            return f9528a;
        }
        List listM21997i = annotatedString.m21997i("androidx.compose.foundation.text.inlineContent", 0, annotatedString.getText().length());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listM21997i.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range range = (AnnotatedString.Range) listM21997i.get(i3);
            InlineTextContent inlineTextContent = (InlineTextContent) map.get(range.m22021e());
            if (inlineTextContent != null) {
                arrayList.add(new AnnotatedString.Range(inlineTextContent.getPlaceholder(), range.m22022f(), range.m22020d()));
                arrayList2.add(new AnnotatedString.Range(inlineTextContent.getChildren(), range.m22022f(), range.m22020d()));
            }
        }
        return new Pair(arrayList, arrayList2);
    }
}
