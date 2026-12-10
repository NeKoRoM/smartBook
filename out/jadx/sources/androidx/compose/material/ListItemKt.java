package androidx.compose.material;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.style.LineHeightStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0092\u0001\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0015\b\u0002\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a:\u0010\u0012\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0013\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "icon", "secondaryText", "", "singleLineSecondaryText", "overlineText", "trailing", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "", "Landroidx/compose/ui/unit/Dp;", "offsets", "content", "a", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "offset", "c", "(FLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "", "contentAlpha", "f", "(Landroidx/compose/ui/text/TextStyle;FLkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ListItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m9737a(final List list, Modifier modifier, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1631148337);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(list) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1631148337, i5, -1, "androidx.compose.material.BaselinesOffsetColumn (ListItem.kt:354)");
            }
            boolean zMo14911N = composerMo14944y.mo14911N(list);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material.ListItemKt$BaselinesOffsetColumn$1$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list2, long j3) {
                        int height;
                        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, Integer.MAX_VALUE, 3, null);
                        final ArrayList arrayList = new ArrayList(list2.size());
                        int size = list2.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            arrayList.add(((Measurable) list2.get(i7)).mo19637f0(jM23510d));
                        }
                        int size2 = arrayList.size();
                        Integer numValueOf = 0;
                        for (int i8 = 0; i8 < size2; i8++) {
                            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((Placeable) arrayList.get(i8)).getWidth()));
                        }
                        int iIntValue = numValueOf.intValue();
                        int size3 = arrayList.size();
                        final Integer[] numArr = new Integer[size3];
                        for (int i9 = 0; i9 < size3; i9++) {
                            numArr[i9] = 0;
                        }
                        List list3 = list;
                        int size4 = arrayList.size();
                        int height2 = 0;
                        for (int i10 = 0; i10 < size4; i10++) {
                            Placeable placeable = (Placeable) arrayList.get(i10);
                            if (i10 > 0) {
                                int i11 = i10 - 1;
                                height = ((Placeable) arrayList.get(i11)).getHeight() - ((Placeable) arrayList.get(i11)).mo19640g0(AlignmentLineKt.m19573b());
                            } else {
                                height = 0;
                            }
                            int iMax = Math.max(0, (measureScope.mo4391b1(((C1840Dp) list3.get(i10)).getValue()) - placeable.mo19640g0(AlignmentLineKt.m19572a())) - height);
                            numArr[i10] = Integer.valueOf(iMax + height2);
                            height2 += iMax + placeable.getHeight();
                        }
                        return AbstractC1627e.m19872b(measureScope, iIntValue, height2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.ListItemKt$BaselinesOffsetColumn$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9743b(Placeable.PlacementScope placementScope) {
                                List list4 = arrayList;
                                Integer[] numArr2 = numArr;
                                int size5 = list4.size();
                                for (int i12 = 0; i12 < size5; i12++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list4.get(i12), 0, numArr2[i12].intValue(), 0.0f, 4, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9743b((Placeable.PlacementScope) obj);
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
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            int i7 = ((i5 >> 6) & 14) | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            int i8 = ((i7 << 6) & 896) | 6;
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i8 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$BaselinesOffsetColumn$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9744b(Composer composer2, int i9) {
                    ListItemKt.m9737a(list, modifier2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9744b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0111  */
    /* JADX WARN: Code duplicated, block: B:105:0x015f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x017e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0182 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x0105  */
    /* JADX WARN: Code duplicated, block: B:99:0x0109  */
    /* JADX INFO: renamed from: b */
    public static final void m9738b(Modifier modifier, Function2 function2, Function2 function3, boolean z2, Function2 function4, Function2 function5, final Function2 function6, Composer composer, final int i3, final int i4) {
        int i5;
        Function2 function7;
        int i6;
        Function2 function8;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        Function2 function9;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        final Function2 function10;
        boolean z4;
        Function2 function2M9742f;
        Function2 function2M9742f2;
        Function2 function2M9742f3;
        Function2 function2M9742f4;
        Modifier modifierM21747c;
        Function2 function11;
        Function2 function12;
        final boolean z5;
        final Function2 function13;
        Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-450923337);
        int i15 = i4 & 1;
        if (i15 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i16 = i4 & 2;
        if (i16 == 0) {
            if ((i3 & 48) == 0) {
                function7 = function2;
                i5 |= composerMo14944y.mo14911N(function7) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    function8 = function3;
                    if (composerMo14944y.mo14911N(function8)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            function9 = function4;
                            if (composerMo14944y.mo14911N(function9)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        i12 = i4 & 32;
                        if (i12 != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function5)) {
                                i13 = 131072;
                            } else {
                                i13 = 65536;
                            }
                            i5 |= i13;
                        }
                        if ((i4 & 64) != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function6)) {
                                i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i14 = 524288;
                            }
                            i5 |= i14;
                        }
                        if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i16 != 0) {
                                function7 = null;
                            }
                            if (i6 != 0) {
                                function10 = null;
                            } else {
                                function10 = function8;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if (i10 != 0) {
                                function9 = null;
                            }
                            Function2 function14 = i12 == 0 ? function5 : null;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                            }
                            Typography typographyM9758c = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                            TextStyle subtitle1 = typographyM9758c.getSubtitle1();
                            ContentAlpha contentAlpha = ContentAlpha.f12829a;
                            function2M9742f = m9742f(subtitle1, contentAlpha.m9479c(composerMo14944y, 6), function6);
                            Intrinsics.m151741g(function2M9742f);
                            function2M9742f2 = m9742f(typographyM9758c.getBody2(), contentAlpha.m9480d(composerMo14944y, 6), function10);
                            function2M9742f3 = m9742f(typographyM9758c.getOverline(), contentAlpha.m9479c(composerMo14944y, 6), function9);
                            function2M9742f4 = m9742f(typographyM9758c.getCaption(), contentAlpha.m9479c(composerMo14944y, 6), function14);
                            modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                                /* JADX INFO: renamed from: b */
                                public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9746b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            if (function2M9742f2 == null || function2M9742f3 != null) {
                                function11 = function9;
                                if ((function2M9742f3 == null || !z4) && function2M9742f2 != null) {
                                    composerMo14944y.mo14936q(-215503719);
                                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(-215716069);
                                    TwoLine.f15394a.m10484a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                    composerMo14944y.mo14933n();
                                }
                            } else {
                                composerMo14944y.mo14936q(-215915306);
                                function11 = function9;
                                OneLine.f13612a.m9866a(modifierM21747c, function7, function2M9742f, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 24576, 0);
                                composerMo14944y.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function12 = function14;
                            z5 = z4;
                            function13 = function11;
                            modifier3 = modifier2;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier;
                            function12 = function5;
                            function10 = function8;
                            z5 = z3;
                            function13 = function9;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final Function2 function15 = function7;
                            final Function2 function16 = function12;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9745b(Composer composer2, int i17) {
                                    ListItemKt.m9738b(modifier4, function15, function10, z5, function13, function16, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9745b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    function9 = function4;
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c2 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle2 = typographyM9758c2.getSubtitle1();
                        ContentAlpha contentAlpha2 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle2, contentAlpha2.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c2.getBody2(), contentAlpha2.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c2.getOverline(), contentAlpha2.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c2.getCaption(), contentAlpha2.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c3 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle3 = typographyM9758c3.getSubtitle1();
                        ContentAlpha contentAlpha3 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle3, contentAlpha3.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c3.getBody2(), contentAlpha3.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c3.getOverline(), contentAlpha3.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c3.getCaption(), contentAlpha3.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final Function2 function17 = function7;
                        final Function2 function18 = function12;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9745b(Composer composer2, int i17) {
                                ListItemKt.m9738b(modifier5, function17, function10, z5, function13, function18, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9745b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                z3 = z2;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function9 = function4;
                        if (composerMo14944y.mo14911N(function9)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c4 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle4 = typographyM9758c4.getSubtitle1();
                        ContentAlpha contentAlpha4 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle4, contentAlpha4.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c4.getBody2(), contentAlpha4.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c4.getOverline(), contentAlpha4.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c4.getCaption(), contentAlpha4.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c5 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle5 = typographyM9758c5.getSubtitle1();
                        ContentAlpha contentAlpha5 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle5, contentAlpha5.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c5.getBody2(), contentAlpha5.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c5.getOverline(), contentAlpha5.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c5.getCaption(), contentAlpha5.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final Function2 function19 = function7;
                        final Function2 function110 = function12;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9745b(Composer composer2, int i17) {
                                ListItemKt.m9738b(modifier6, function19, function10, z5, function13, function110, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9745b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function9 = function4;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i5 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c6 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle6 = typographyM9758c6.getSubtitle1();
                    ContentAlpha contentAlpha6 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle6, contentAlpha6.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c6.getBody2(), contentAlpha6.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c6.getOverline(), contentAlpha6.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c6.getCaption(), contentAlpha6.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c7 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle7 = typographyM9758c7.getSubtitle1();
                    ContentAlpha contentAlpha7 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle7, contentAlpha7.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c7.getBody2(), contentAlpha7.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c7.getOverline(), contentAlpha7.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c7.getCaption(), contentAlpha7.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final Function2 function111 = function7;
                    final Function2 function112 = function12;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9745b(Composer composer2, int i17) {
                            ListItemKt.m9738b(modifier7, function111, function10, z5, function13, function112, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9745b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            function8 = function3;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function9 = function4;
                        if (composerMo14944y.mo14911N(function9)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c8 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle8 = typographyM9758c8.getSubtitle1();
                        ContentAlpha contentAlpha8 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle8, contentAlpha8.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c8.getBody2(), contentAlpha8.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c8.getOverline(), contentAlpha8.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c8.getCaption(), contentAlpha8.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c9 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle9 = typographyM9758c9.getSubtitle1();
                        ContentAlpha contentAlpha9 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle9, contentAlpha9.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c9.getBody2(), contentAlpha9.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c9.getOverline(), contentAlpha9.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c9.getCaption(), contentAlpha9.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final Function2 function113 = function7;
                        final Function2 function114 = function12;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9745b(Composer composer2, int i17) {
                                ListItemKt.m9738b(modifier8, function113, function10, z5, function13, function114, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9745b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function9 = function4;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i5 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c10 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle10 = typographyM9758c10.getSubtitle1();
                    ContentAlpha contentAlpha10 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle10, contentAlpha10.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c10.getBody2(), contentAlpha10.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c10.getOverline(), contentAlpha10.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c10.getCaption(), contentAlpha10.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c11 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle11 = typographyM9758c11.getSubtitle1();
                    ContentAlpha contentAlpha11 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle11, contentAlpha11.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c11.getBody2(), contentAlpha11.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c11.getOverline(), contentAlpha11.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c11.getCaption(), contentAlpha11.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final Function2 function115 = function7;
                    final Function2 function116 = function12;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9745b(Composer composer2, int i17) {
                            ListItemKt.m9738b(modifier9, function115, function10, z5, function13, function116, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9745b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function9 = function4;
                    if (composerMo14944y.mo14911N(function9)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i5 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c12 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle12 = typographyM9758c12.getSubtitle1();
                    ContentAlpha contentAlpha12 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle12, contentAlpha12.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c12.getBody2(), contentAlpha12.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c12.getOverline(), contentAlpha12.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c12.getCaption(), contentAlpha12.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c13 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle13 = typographyM9758c13.getSubtitle1();
                    ContentAlpha contentAlpha13 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle13, contentAlpha13.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c13.getBody2(), contentAlpha13.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c13.getOverline(), contentAlpha13.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c13.getCaption(), contentAlpha13.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final Function2 function117 = function7;
                    final Function2 function118 = function12;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9745b(Composer composer2, int i17) {
                            ListItemKt.m9738b(modifier10, function117, function10, z5, function13, function118, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9745b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function9 = function4;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
            if ((i5 & 599187) == 599186) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c14 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle14 = typographyM9758c14.getSubtitle1();
                ContentAlpha contentAlpha14 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle14, contentAlpha14.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c14.getBody2(), contentAlpha14.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c14.getOverline(), contentAlpha14.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c14.getCaption(), contentAlpha14.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c15 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle15 = typographyM9758c15.getSubtitle1();
                ContentAlpha contentAlpha15 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle15, contentAlpha15.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c15.getBody2(), contentAlpha15.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c15.getOverline(), contentAlpha15.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c15.getCaption(), contentAlpha15.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final Function2 function119 = function7;
                final Function2 function1110 = function12;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9745b(Composer composer2, int i17) {
                        ListItemKt.m9738b(modifier11, function119, function10, z5, function13, function1110, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9745b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        function7 = function2;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                function8 = function3;
                if (composerMo14944y.mo14911N(function8)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function9 = function4;
                        if (composerMo14944y.mo14911N(function9)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 32;
                    if (i12 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i5 |= i13;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 599187) == 599186) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c16 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle16 = typographyM9758c16.getSubtitle1();
                        ContentAlpha contentAlpha16 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle16, contentAlpha16.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c16.getBody2(), contentAlpha16.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c16.getOverline(), contentAlpha16.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c16.getCaption(), contentAlpha16.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i16 != 0) {
                            function7 = null;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function8;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i10 != 0) {
                            function9 = null;
                        }
                        if (i12 == 0) {
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                        }
                        Typography typographyM9758c17 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                        TextStyle subtitle17 = typographyM9758c17.getSubtitle1();
                        ContentAlpha contentAlpha17 = ContentAlpha.f12829a;
                        function2M9742f = m9742f(subtitle17, contentAlpha17.m9479c(composerMo14944y, 6), function6);
                        Intrinsics.m151741g(function2M9742f);
                        function2M9742f2 = m9742f(typographyM9758c17.getBody2(), contentAlpha17.m9480d(composerMo14944y, 6), function10);
                        function2M9742f3 = m9742f(typographyM9758c17.getOverline(), contentAlpha17.m9479c(composerMo14944y, 6), function9);
                        function2M9742f4 = m9742f(typographyM9758c17.getCaption(), contentAlpha17.m9479c(composerMo14944y, 6), function14);
                        modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                            /* JADX INFO: renamed from: b */
                            public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9746b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        if (function2M9742f2 == null) {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        } else {
                            function11 = function9;
                            if (function2M9742f3 == null) {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-215503719);
                                ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                                composerMo14944y.mo14933n();
                            }
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function12 = function14;
                        z5 = z4;
                        function13 = function11;
                        modifier3 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final Function2 function1111 = function7;
                        final Function2 function1112 = function12;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9745b(Composer composer2, int i17) {
                                ListItemKt.m9738b(modifier12, function1111, function10, z5, function13, function1112, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9745b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function9 = function4;
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i5 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c18 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle18 = typographyM9758c18.getSubtitle1();
                    ContentAlpha contentAlpha18 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle18, contentAlpha18.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c18.getBody2(), contentAlpha18.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c18.getOverline(), contentAlpha18.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c18.getCaption(), contentAlpha18.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c19 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle19 = typographyM9758c19.getSubtitle1();
                    ContentAlpha contentAlpha19 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle19, contentAlpha19.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c19.getBody2(), contentAlpha19.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c19.getOverline(), contentAlpha19.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c19.getCaption(), contentAlpha19.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final Function2 function1113 = function7;
                    final Function2 function1114 = function12;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9745b(Composer composer2, int i17) {
                            ListItemKt.m9738b(modifier13, function1113, function10, z5, function13, function1114, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9745b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function9 = function4;
                    if (composerMo14944y.mo14911N(function9)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i5 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c110 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle110 = typographyM9758c110.getSubtitle1();
                    ContentAlpha contentAlpha110 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle110, contentAlpha110.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c110.getBody2(), contentAlpha110.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c110.getOverline(), contentAlpha110.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c110.getCaption(), contentAlpha110.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c111 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle111 = typographyM9758c111.getSubtitle1();
                    ContentAlpha contentAlpha111 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle111, contentAlpha111.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c111.getBody2(), contentAlpha111.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c111.getOverline(), contentAlpha111.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c111.getCaption(), contentAlpha111.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final Function2 function1115 = function7;
                    final Function2 function1116 = function12;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9745b(Composer composer2, int i17) {
                            ListItemKt.m9738b(modifier14, function1115, function10, z5, function13, function1116, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9745b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function9 = function4;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
            if ((i5 & 599187) == 599186) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c112 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle112 = typographyM9758c112.getSubtitle1();
                ContentAlpha contentAlpha112 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle112, contentAlpha112.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c112.getBody2(), contentAlpha112.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c112.getOverline(), contentAlpha112.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c112.getCaption(), contentAlpha112.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c113 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle113 = typographyM9758c113.getSubtitle1();
                ContentAlpha contentAlpha113 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle113, contentAlpha113.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c113.getBody2(), contentAlpha113.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c113.getOverline(), contentAlpha113.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c113.getCaption(), contentAlpha113.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final Function2 function1117 = function7;
                final Function2 function1118 = function12;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9745b(Composer composer2, int i17) {
                        ListItemKt.m9738b(modifier15, function1117, function10, z5, function13, function1118, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9745b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        function8 = function3;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function9 = function4;
                    if (composerMo14944y.mo14911N(function9)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 32;
                if (i12 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i5 |= i13;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
                if ((i5 & 599187) == 599186) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c114 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle114 = typographyM9758c114.getSubtitle1();
                    ContentAlpha contentAlpha114 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle114, contentAlpha114.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c114.getBody2(), contentAlpha114.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c114.getOverline(), contentAlpha114.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c114.getCaption(), contentAlpha114.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i16 != 0) {
                        function7 = null;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function8;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i10 != 0) {
                        function9 = null;
                    }
                    if (i12 == 0) {
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                    }
                    Typography typographyM9758c115 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                    TextStyle subtitle115 = typographyM9758c115.getSubtitle1();
                    ContentAlpha contentAlpha115 = ContentAlpha.f12829a;
                    function2M9742f = m9742f(subtitle115, contentAlpha115.m9479c(composerMo14944y, 6), function6);
                    Intrinsics.m151741g(function2M9742f);
                    function2M9742f2 = m9742f(typographyM9758c115.getBody2(), contentAlpha115.m9480d(composerMo14944y, 6), function10);
                    function2M9742f3 = m9742f(typographyM9758c115.getOverline(), contentAlpha115.m9479c(composerMo14944y, 6), function9);
                    function2M9742f4 = m9742f(typographyM9758c115.getCaption(), contentAlpha115.m9479c(composerMo14944y, 6), function14);
                    modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                        /* JADX INFO: renamed from: b */
                        public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9746b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (function2M9742f2 == null) {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    } else {
                        function11 = function9;
                        if (function2M9742f3 == null) {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-215503719);
                            ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                            composerMo14944y.mo14933n();
                        }
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function12 = function14;
                    z5 = z4;
                    function13 = function11;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final Function2 function1119 = function7;
                    final Function2 function11110 = function12;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9745b(Composer composer2, int i17) {
                            ListItemKt.m9738b(modifier16, function1119, function10, z5, function13, function11110, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9745b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function9 = function4;
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
            if ((i5 & 599187) == 599186) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c116 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle116 = typographyM9758c116.getSubtitle1();
                ContentAlpha contentAlpha116 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle116, contentAlpha116.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c116.getBody2(), contentAlpha116.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c116.getOverline(), contentAlpha116.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c116.getCaption(), contentAlpha116.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c117 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle117 = typographyM9758c117.getSubtitle1();
                ContentAlpha contentAlpha117 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle117, contentAlpha117.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c117.getBody2(), contentAlpha117.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c117.getOverline(), contentAlpha117.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c117.getCaption(), contentAlpha117.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final Function2 function11111 = function7;
                final Function2 function11112 = function12;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9745b(Composer composer2, int i17) {
                        ListItemKt.m9738b(modifier17, function11111, function10, z5, function13, function11112, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9745b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                function9 = function4;
                if (composerMo14944y.mo14911N(function9)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            i12 = i4 & 32;
            if (i12 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i5 |= i13;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
            if ((i5 & 599187) == 599186) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c118 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle118 = typographyM9758c118.getSubtitle1();
                ContentAlpha contentAlpha118 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle118, contentAlpha118.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c118.getBody2(), contentAlpha118.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c118.getOverline(), contentAlpha118.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c118.getCaption(), contentAlpha118.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i16 != 0) {
                    function7 = null;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function8;
                }
                if (i8 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i10 != 0) {
                    function9 = null;
                }
                if (i12 == 0) {
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
                }
                Typography typographyM9758c119 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
                TextStyle subtitle119 = typographyM9758c119.getSubtitle1();
                ContentAlpha contentAlpha119 = ContentAlpha.f12829a;
                function2M9742f = m9742f(subtitle119, contentAlpha119.m9479c(composerMo14944y, 6), function6);
                Intrinsics.m151741g(function2M9742f);
                function2M9742f2 = m9742f(typographyM9758c119.getBody2(), contentAlpha119.m9480d(composerMo14944y, 6), function10);
                function2M9742f3 = m9742f(typographyM9758c119.getOverline(), contentAlpha119.m9479c(composerMo14944y, 6), function9);
                function2M9742f4 = m9742f(typographyM9758c119.getCaption(), contentAlpha119.m9479c(composerMo14944y, 6), function14);
                modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                    /* JADX INFO: renamed from: b */
                    public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9746b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (function2M9742f2 == null) {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                } else {
                    function11 = function9;
                    if (function2M9742f3 == null) {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-215503719);
                        ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                        composerMo14944y.mo14933n();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function12 = function14;
                z5 = z4;
                function13 = function11;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final Function2 function11113 = function7;
                final Function2 function11114 = function12;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9745b(Composer composer2, int i17) {
                        ListItemKt.m9738b(modifier18, function11113, function10, z5, function13, function11114, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9745b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        function9 = function4;
        i12 = i4 & 32;
        if (i12 != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i5 |= i13;
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i14 = 524288;
            }
            i5 |= i14;
        }
        if ((i5 & 599187) == 599186) {
            if (i15 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i16 != 0) {
                function7 = null;
            }
            if (i6 != 0) {
                function10 = null;
            } else {
                function10 = function8;
            }
            if (i8 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i10 != 0) {
                function9 = null;
            }
            if (i12 == 0) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
            }
            Typography typographyM9758c1110 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
            TextStyle subtitle1110 = typographyM9758c1110.getSubtitle1();
            ContentAlpha contentAlpha1110 = ContentAlpha.f12829a;
            function2M9742f = m9742f(subtitle1110, contentAlpha1110.m9479c(composerMo14944y, 6), function6);
            Intrinsics.m151741g(function2M9742f);
            function2M9742f2 = m9742f(typographyM9758c1110.getBody2(), contentAlpha1110.m9480d(composerMo14944y, 6), function10);
            function2M9742f3 = m9742f(typographyM9758c1110.getOverline(), contentAlpha1110.m9479c(composerMo14944y, 6), function9);
            function2M9742f4 = m9742f(typographyM9758c1110.getCaption(), contentAlpha1110.m9479c(composerMo14944y, 6), function14);
            modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                /* JADX INFO: renamed from: b */
                public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9746b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            });
            if (function2M9742f2 == null) {
                function11 = function9;
                if (function2M9742f3 == null) {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                }
            } else {
                function11 = function9;
                if (function2M9742f3 == null) {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function12 = function14;
            z5 = z4;
            function13 = function11;
            modifier3 = modifier2;
        } else {
            if (i15 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (i16 != 0) {
                function7 = null;
            }
            if (i6 != 0) {
                function10 = null;
            } else {
                function10 = function8;
            }
            if (i8 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i10 != 0) {
                function9 = null;
            }
            if (i12 == 0) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-450923337, i5, -1, "androidx.compose.material.ListItem (ListItem.kt:83)");
            }
            Typography typographyM9758c1111 = MaterialTheme.f13391a.m9758c(composerMo14944y, 6);
            TextStyle subtitle1111 = typographyM9758c1111.getSubtitle1();
            ContentAlpha contentAlpha1111 = ContentAlpha.f12829a;
            function2M9742f = m9742f(subtitle1111, contentAlpha1111.m9479c(composerMo14944y, 6), function6);
            Intrinsics.m151741g(function2M9742f);
            function2M9742f2 = m9742f(typographyM9758c1111.getBody2(), contentAlpha1111.m9480d(composerMo14944y, 6), function10);
            function2M9742f3 = m9742f(typographyM9758c1111.getOverline(), contentAlpha1111.m9479c(composerMo14944y, 6), function9);
            function2M9742f4 = m9742f(typographyM9758c1111.getCaption(), contentAlpha1111.m9479c(composerMo14944y, 6), function14);
            modifierM21747c = SemanticsModifierKt.m21747c(modifier2, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$semanticsModifier$1
                /* JADX INFO: renamed from: b */
                public final void m9746b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m9746b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            });
            if (function2M9742f2 == null) {
                function11 = function9;
                if (function2M9742f3 == null) {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                }
            } else {
                function11 = function9;
                if (function2M9742f3 == null) {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-215503719);
                    ThreeLine.f15370a.m10480a(modifierM21747c, function7, function2M9742f, function2M9742f2, function2M9742f3, function2M9742f4, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864, 0);
                    composerMo14944y.mo14933n();
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function12 = function14;
            z5 = z4;
            function13 = function11;
            modifier3 = modifier2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final Function2 function11115 = function7;
            final Function2 function11116 = function12;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$ListItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9745b(Composer composer2, int i17) {
                    ListItemKt.m9738b(modifier19, function11115, function10, z5, function13, function11116, function6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9745b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m9739c(final float f3, Modifier modifier, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1062692685);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1062692685, i5, -1, "androidx.compose.material.OffsetToBaselineOrCenter (ListItem.kt:396)");
            }
            boolean z2 = (i5 & 14) == 4;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material.ListItemKt$OffsetToBaselineOrCenter$1$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        int iMax;
                        final int iM23602i;
                        final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null));
                        int iMo19640g0 = placeableMo19637f0.mo19640g0(AlignmentLineKt.m19572a());
                        if (iMo19640g0 != Integer.MIN_VALUE) {
                            iM23602i = measureScope.mo4391b1(f3) - iMo19640g0;
                            iMax = Math.max(Constraints.m23519m(j3), placeableMo19637f0.getHeight() + iM23602i);
                        } else {
                            iMax = Math.max(Constraints.m23519m(j3), placeableMo19637f0.getHeight());
                            iM23602i = IntOffset.m23602i(Alignment.INSTANCE.m16913e().mo16908a(IntSize.INSTANCE.m23641a(), IntSizeKt.m23642a(0, iMax - placeableMo19637f0.getHeight()), measureScope.getLayoutDirection()));
                        }
                        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), iMax, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.ListItemKt$OffsetToBaselineOrCenter$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9747b(Placeable.PlacementScope placementScope) {
                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, iM23602i, 0.0f, 4, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9747b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i7);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            int i7 = ((i5 >> 6) & 14) | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            int i8 = ((i7 << 6) & 896) | 6;
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i8 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$OffsetToBaselineOrCenter$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9748b(Composer composer2, int i9) {
                    ListItemKt.m9739c(f3, modifier2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9748b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    private static final Function2 m9742f(final TextStyle textStyle, final float f3, final Function2 function2) {
        if (function2 == null) {
            return null;
        }
        final LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m23392b(), LineHeightStyle.Trim.INSTANCE.m23404a(), null);
        return ComposableLambdaKt.m16514c(-830176860, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$applyTextStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m9749b(Composer composer, int i3) {
                if ((i3 & 3) == 2 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-830176860, i3, -1, "androidx.compose.material.applyTextStyle.<anonymous> (ListItem.kt:430)");
                }
                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(f3));
                final TextStyle textStyle2 = textStyle;
                final LineHeightStyle lineHeightStyle2 = lineHeightStyle;
                final Function2 function3 = function2;
                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1665877604, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ListItemKt$applyTextStyle$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9750b(Composer composer2, int i4) {
                        if ((i4 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1665877604, i4, -1, "androidx.compose.material.applyTextStyle.<anonymous>.<anonymous> (ListItem.kt:431)");
                        }
                        TextStyle textStyle3 = textStyle2;
                        TextKt.m10465a(textStyle3.m22422b((15695871 & 1) != 0 ? textStyle3.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyle3.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyle3.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyle3.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyle3.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyle3.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyle3.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyle3.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyle3.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyle3.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyle3.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyle3.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyle3.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyle3.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyle3.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyle3.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyle3.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyle3.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyle3.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyle3.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyle3.paragraphStyle.getLineHeightStyle() : lineHeightStyle2, (15695871 & 2097152) != 0 ? textStyle3.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyle3.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyle3.paragraphStyle.getTextMotion() : null), function3, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9750b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composer, 54), composer, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m9749b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        });
    }
}
