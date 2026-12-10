package androidx.compose.animation;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aZ\u0010\r\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aP\u0010\u000f\u001a\u00020\n\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0088\u0001\u0010\u0016\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00140\t2&\u0010\f\u001a\"\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\u0012\u0010\u0018\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00008\nX\u008a\u0084\u0002"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "targetState", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "animationSpec", "", "label", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "c", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/animation/core/Transition;", "Lkotlin/ParameterName;", "name", "", "contentKey", "a", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "alpha", "animation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CrossfadeKt {
    /* JADX WARN: Code duplicated, block: B:102:0x016d  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0196 A[LOOP:0: B:103:0x0178->B:108:0x0196, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x019c  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b5 A[LOOP:1: B:114:0x01b3->B:115:0x01b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:123:0x020b  */
    /* JADX WARN: Code duplicated, block: B:124:0x020f  */
    /* JADX WARN: Code duplicated, block: B:127:0x022e  */
    /* JADX WARN: Code duplicated, block: B:129:0x023c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0260  */
    /* JADX WARN: Code duplicated, block: B:134:0x0276  */
    /* JADX WARN: Code duplicated, block: B:135:0x0281  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:145:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0134  */
    /* JADX WARN: Code duplicated, block: B:91:0x0136  */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x015a  */
    /* JADX INFO: renamed from: a */
    public static final void m2823a(final Transition transition, Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Function1 function1, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        FiniteAnimationSpec finiteAnimationSpecM3258n;
        int i7;
        int i8;
        Function1 function2;
        int i9;
        int i10;
        Modifier modifier3;
        Object objMo14909L;
        Composer.Companion companion;
        Object obj;
        SnapshotStateList snapshotStateList;
        Object objMo14909L2;
        MutableScatterMap mutableScatterMap;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int size;
        int i11;
        final Modifier modifier4;
        Function2 function4;
        Iterator<T> it;
        int i12;
        int i13;
        int size2;
        int i14;
        boolean z2;
        Object objMo14909L3;
        final FiniteAnimationSpec finiteAnimationSpec2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(679005231);
        if ((i4 & Integer.MIN_VALUE) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(transition) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 1;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 2;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    finiteAnimationSpecM3258n = finiteAnimationSpec;
                    if (composerMo14944y.mo14911N(finiteAnimationSpecM3258n)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 4;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        function2 = function1;
                        if (composerMo14944y.mo14911N(function2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 8) != 0) {
                        i5 |= 24576;
                    } else if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                        if (i15 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                        }
                        if (i8 != 0) {
                            function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return obj2;
                                }
                            };
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        obj = objMo14909L;
                        if (objMo14909L == companion.m14946a()) {
                            SnapshotStateList snapshotStateListM15823f = SnapshotStateKt.m15823f();
                            snapshotStateListM15823f.add(transition.m3604i());
                            composerMo14944y.mo14902E(snapshotStateListM15823f);
                            obj = snapshotStateListM15823f;
                        }
                        snapshotStateList = (SnapshotStateList) obj;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = ScatterMapKt.m2608d();
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableScatterMap = (MutableScatterMap) objMo14909L2;
                        if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                            composerMo14944y.mo14936q(860660313);
                            if (snapshotStateList.size() == 1 || !Intrinsics.m151739e(snapshotStateList.get(0), transition.m3612q())) {
                                composerMo14944y.mo14936q(860794667);
                                if ((i5 & 14) == 4) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objMo14909L3 = composerMo14944y.mo14909L();
                                if (z2 || objMo14909L3 == companion.m14946a()) {
                                    objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(Object obj2) {
                                            return Boolean.valueOf(!Intrinsics.m151739e(obj2, transition.m3612q()));
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L3);
                                }
                                CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                                mutableScatterMap.m2511j();
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(860984945);
                                composerMo14944y.mo14933n();
                            }
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(860990897);
                            composerMo14944y.mo14933n();
                        }
                        if (mutableScatterMap.m2592a(transition.m3612q())) {
                            composerMo14944y.mo14936q(861812273);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(861052122);
                            it = snapshotStateList.iterator();
                            i12 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    i13 = -1;
                                    i12 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                        i13 = -1;
                                        break;
                                    }
                                    i12++;
                                }
                            }
                            if (i12 == i13) {
                                snapshotStateList.add(transition.m3612q());
                            } else {
                                snapshotStateList.set(i12, transition.m3612q());
                            }
                            mutableScatterMap.m2511j();
                            size2 = snapshotStateList.size();
                            for (i14 = 0; i14 < size2; i14++) {
                                Object obj2 = snapshotStateList.get(i14);
                                mutableScatterMap.m2516u(obj2, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj2, function3), composerMo14944y, 54));
                            }
                            composerMo14944y.mo14933n();
                        }
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion2.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        composerMo14944y.mo14936q(-187482432);
                        size = snapshotStateList.size();
                        for (i11 = 0; i11 < size; i11++) {
                            Object obj3 = snapshotStateList.get(i11);
                            composerMo14944y.mo14913P(-1081873445, function2.invoke(obj3));
                            function4 = (Function2) mutableScatterMap.m2595d(obj3);
                            if (function4 == null) {
                                composerMo14944y.mo14936q(821713034);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-1081871785);
                                function4.invoke(composerMo14944y, 0);
                                composerMo14944y.mo14933n();
                            }
                            composerMo14944y.mo14918U();
                        }
                        composerMo14944y.mo14933n();
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier4 = modifier2;
                    }
                    finiteAnimationSpec2 = finiteAnimationSpecM3258n;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Function1 function5 = function2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2834b(Composer composer2, int i16) {
                                CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                                m2834b((Composer) obj4, ((Number) obj5).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                function2 = function1;
                if ((i4 & 8) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    }
                    if (i8 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                return obj4;
                            }
                        };
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    obj = objMo14909L;
                    if (objMo14909L == companion.m14946a()) {
                        SnapshotStateList snapshotStateListM15823f2 = SnapshotStateKt.m15823f();
                        snapshotStateListM15823f2.add(transition.m3604i());
                        composerMo14944y.mo14902E(snapshotStateListM15823f2);
                        obj = snapshotStateListM15823f2;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = ScatterMapKt.m2608d();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableScatterMap = (MutableScatterMap) objMo14909L2;
                    if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                        composerMo14944y.mo14936q(860660313);
                        if (snapshotStateList.size() == 1) {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj4) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj4, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj4) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj4, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj4) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj4, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj4) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj4, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860990897);
                        composerMo14944y.mo14933n();
                    }
                    if (mutableScatterMap.m2592a(transition.m3612q())) {
                        composerMo14944y.mo14936q(861052122);
                        it = snapshotStateList.iterator();
                        i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i13 = -1;
                                i12 = -1;
                                break;
                            } else {
                                if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                    i13 = -1;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if (i12 == i13) {
                            snapshotStateList.add(transition.m3612q());
                        } else {
                            snapshotStateList.set(i12, transition.m3612q());
                        }
                        mutableScatterMap.m2511j();
                        size2 = snapshotStateList.size();
                        while (i14 < size2) {
                            Object obj4 = snapshotStateList.get(i14);
                            mutableScatterMap.m2516u(obj4, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj4, function3), composerMo14944y, 54));
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(861812273);
                        composerMo14944y.mo14933n();
                    }
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion3.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion3.m19973e());
                    function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e2, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    composerMo14944y.mo14936q(-187482432);
                    size = snapshotStateList.size();
                    while (i11 < size) {
                        Object obj5 = snapshotStateList.get(i11);
                        composerMo14944y.mo14913P(-1081873445, function2.invoke(obj5));
                        function4 = (Function2) mutableScatterMap.m2595d(obj5);
                        if (function4 == null) {
                            composerMo14944y.mo14936q(821713034);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-1081871785);
                            function4.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14918U();
                    }
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    }
                    if (i8 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                return obj6;
                            }
                        };
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    obj = objMo14909L;
                    if (objMo14909L == companion.m14946a()) {
                        SnapshotStateList snapshotStateListM15823f3 = SnapshotStateKt.m15823f();
                        snapshotStateListM15823f3.add(transition.m3604i());
                        composerMo14944y.mo14902E(snapshotStateListM15823f3);
                        obj = snapshotStateListM15823f3;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = ScatterMapKt.m2608d();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableScatterMap = (MutableScatterMap) objMo14909L2;
                    if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                        composerMo14944y.mo14936q(860660313);
                        if (snapshotStateList.size() == 1) {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj6) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj6, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj6) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj6, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj6) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj6, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj6) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj6, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860990897);
                        composerMo14944y.mo14933n();
                    }
                    if (mutableScatterMap.m2592a(transition.m3612q())) {
                        composerMo14944y.mo14936q(861052122);
                        it = snapshotStateList.iterator();
                        i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i13 = -1;
                                i12 = -1;
                                break;
                            } else {
                                if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                    i13 = -1;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if (i12 == i13) {
                            snapshotStateList.add(transition.m3612q());
                        } else {
                            snapshotStateList.set(i12, transition.m3612q());
                        }
                        mutableScatterMap.m2511j();
                        size2 = snapshotStateList.size();
                        while (i14 < size2) {
                            Object obj6 = snapshotStateList.get(i14);
                            mutableScatterMap.m2516u(obj6, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj6, function3), composerMo14944y, 54));
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(861812273);
                        composerMo14944y.mo14933n();
                    }
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion4.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion4.m19973e());
                    function2M19970b = companion4.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e3, companion4.m19972d());
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                    composerMo14944y.mo14936q(-187482432);
                    size = snapshotStateList.size();
                    while (i11 < size) {
                        Object obj7 = snapshotStateList.get(i11);
                        composerMo14944y.mo14913P(-1081873445, function2.invoke(obj7));
                        function4 = (Function2) mutableScatterMap.m2595d(obj7);
                        if (function4 == null) {
                            composerMo14944y.mo14936q(821713034);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-1081871785);
                            function4.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14918U();
                    }
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                finiteAnimationSpec2 = finiteAnimationSpecM3258n;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function1 function6 = function2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2834b(Composer composer2, int i16) {
                            CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function6, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9) {
                            m2834b((Composer) obj8, ((Number) obj9).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            finiteAnimationSpecM3258n = finiteAnimationSpec;
            i8 = i4 & 4;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function2 = function1;
                    if (composerMo14944y.mo14911N(function2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 8) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    }
                    if (i8 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj8) {
                                return obj8;
                            }
                        };
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    obj = objMo14909L;
                    if (objMo14909L == companion.m14946a()) {
                        SnapshotStateList snapshotStateListM15823f4 = SnapshotStateKt.m15823f();
                        snapshotStateListM15823f4.add(transition.m3604i());
                        composerMo14944y.mo14902E(snapshotStateListM15823f4);
                        obj = snapshotStateListM15823f4;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = ScatterMapKt.m2608d();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableScatterMap = (MutableScatterMap) objMo14909L2;
                    if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                        composerMo14944y.mo14936q(860660313);
                        if (snapshotStateList.size() == 1) {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj8) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj8, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj8) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj8, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj8) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj8, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj8) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj8, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860990897);
                        composerMo14944y.mo14933n();
                    }
                    if (mutableScatterMap.m2592a(transition.m3612q())) {
                        composerMo14944y.mo14936q(861052122);
                        it = snapshotStateList.iterator();
                        i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i13 = -1;
                                i12 = -1;
                                break;
                            } else {
                                if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                    i13 = -1;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if (i12 == i13) {
                            snapshotStateList.add(transition.m3612q());
                        } else {
                            snapshotStateList.set(i12, transition.m3612q());
                        }
                        mutableScatterMap.m2511j();
                        size2 = snapshotStateList.size();
                        while (i14 < size2) {
                            Object obj8 = snapshotStateList.get(i14);
                            mutableScatterMap.m2516u(obj8, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj8, function3), composerMo14944y, 54));
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(861812273);
                        composerMo14944y.mo14933n();
                    }
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion5.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion5.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion5.m19973e());
                    function2M19970b = companion5.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e4, companion5.m19972d());
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                    composerMo14944y.mo14936q(-187482432);
                    size = snapshotStateList.size();
                    while (i11 < size) {
                        Object obj9 = snapshotStateList.get(i11);
                        composerMo14944y.mo14913P(-1081873445, function2.invoke(obj9));
                        function4 = (Function2) mutableScatterMap.m2595d(obj9);
                        if (function4 == null) {
                            composerMo14944y.mo14936q(821713034);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-1081871785);
                            function4.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14918U();
                    }
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    }
                    if (i8 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                return obj10;
                            }
                        };
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    obj = objMo14909L;
                    if (objMo14909L == companion.m14946a()) {
                        SnapshotStateList snapshotStateListM15823f5 = SnapshotStateKt.m15823f();
                        snapshotStateListM15823f5.add(transition.m3604i());
                        composerMo14944y.mo14902E(snapshotStateListM15823f5);
                        obj = snapshotStateListM15823f5;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = ScatterMapKt.m2608d();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableScatterMap = (MutableScatterMap) objMo14909L2;
                    if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                        composerMo14944y.mo14936q(860660313);
                        if (snapshotStateList.size() == 1) {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj10) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj10, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj10) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj10, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj10) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj10, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj10) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj10, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860990897);
                        composerMo14944y.mo14933n();
                    }
                    if (mutableScatterMap.m2592a(transition.m3612q())) {
                        composerMo14944y.mo14936q(861052122);
                        it = snapshotStateList.iterator();
                        i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i13 = -1;
                                i12 = -1;
                                break;
                            } else {
                                if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                    i13 = -1;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if (i12 == i13) {
                            snapshotStateList.add(transition.m3612q());
                        } else {
                            snapshotStateList.set(i12, transition.m3612q());
                        }
                        mutableScatterMap.m2511j();
                        size2 = snapshotStateList.size();
                        while (i14 < size2) {
                            Object obj10 = snapshotStateList.get(i14);
                            mutableScatterMap.m2516u(obj10, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj10, function3), composerMo14944y, 54));
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(861812273);
                        composerMo14944y.mo14933n();
                    }
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion6.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion6.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion6.m19973e());
                    function2M19970b = companion6.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e5, companion6.m19972d());
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                    composerMo14944y.mo14936q(-187482432);
                    size = snapshotStateList.size();
                    while (i11 < size) {
                        Object obj11 = snapshotStateList.get(i11);
                        composerMo14944y.mo14913P(-1081873445, function2.invoke(obj11));
                        function4 = (Function2) mutableScatterMap.m2595d(obj11);
                        if (function4 == null) {
                            composerMo14944y.mo14936q(821713034);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-1081871785);
                            function4.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14918U();
                    }
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                finiteAnimationSpec2 = finiteAnimationSpecM3258n;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function1 function7 = function2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2834b(Composer composer2, int i16) {
                            CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function7, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj12, Object obj13) {
                            m2834b((Composer) obj12, ((Number) obj13).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function2 = function1;
            if ((i4 & 8) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                }
                if (i8 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj12) {
                            return obj12;
                        }
                    };
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                obj = objMo14909L;
                if (objMo14909L == companion.m14946a()) {
                    SnapshotStateList snapshotStateListM15823f6 = SnapshotStateKt.m15823f();
                    snapshotStateListM15823f6.add(transition.m3604i());
                    composerMo14944y.mo14902E(snapshotStateListM15823f6);
                    obj = snapshotStateListM15823f6;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = ScatterMapKt.m2608d();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableScatterMap = (MutableScatterMap) objMo14909L2;
                if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                    composerMo14944y.mo14936q(860660313);
                    if (snapshotStateList.size() == 1) {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj12) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj12, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj12) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj12, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj12) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj12, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj12) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj12, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860990897);
                    composerMo14944y.mo14933n();
                }
                if (mutableScatterMap.m2592a(transition.m3612q())) {
                    composerMo14944y.mo14936q(861052122);
                    it = snapshotStateList.iterator();
                    i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i13 = -1;
                            i12 = -1;
                            break;
                        } else {
                            if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                i13 = -1;
                                break;
                            }
                            i12++;
                        }
                    }
                    if (i12 == i13) {
                        snapshotStateList.add(transition.m3612q());
                    } else {
                        snapshotStateList.set(i12, transition.m3612q());
                    }
                    mutableScatterMap.m2511j();
                    size2 = snapshotStateList.size();
                    while (i14 < size2) {
                        Object obj12 = snapshotStateList.get(i14);
                        mutableScatterMap.m2516u(obj12, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj12, function3), composerMo14944y, 54));
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(861812273);
                    composerMo14944y.mo14933n();
                }
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                function0M19969a = companion7.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion7.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion7.m19973e());
                function2M19970b = companion7.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e6, companion7.m19972d());
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                composerMo14944y.mo14936q(-187482432);
                size = snapshotStateList.size();
                while (i11 < size) {
                    Object obj13 = snapshotStateList.get(i11);
                    composerMo14944y.mo14913P(-1081873445, function2.invoke(obj13));
                    function4 = (Function2) mutableScatterMap.m2595d(obj13);
                    if (function4 == null) {
                        composerMo14944y.mo14936q(821713034);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1081871785);
                        function4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14918U();
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                }
                if (i8 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj14) {
                            return obj14;
                        }
                    };
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                obj = objMo14909L;
                if (objMo14909L == companion.m14946a()) {
                    SnapshotStateList snapshotStateListM15823f7 = SnapshotStateKt.m15823f();
                    snapshotStateListM15823f7.add(transition.m3604i());
                    composerMo14944y.mo14902E(snapshotStateListM15823f7);
                    obj = snapshotStateListM15823f7;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = ScatterMapKt.m2608d();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableScatterMap = (MutableScatterMap) objMo14909L2;
                if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                    composerMo14944y.mo14936q(860660313);
                    if (snapshotStateList.size() == 1) {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj14) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj14, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj14) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj14, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj14) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj14, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj14) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj14, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860990897);
                    composerMo14944y.mo14933n();
                }
                if (mutableScatterMap.m2592a(transition.m3612q())) {
                    composerMo14944y.mo14936q(861052122);
                    it = snapshotStateList.iterator();
                    i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i13 = -1;
                            i12 = -1;
                            break;
                        } else {
                            if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                i13 = -1;
                                break;
                            }
                            i12++;
                        }
                    }
                    if (i12 == i13) {
                        snapshotStateList.add(transition.m3612q());
                    } else {
                        snapshotStateList.set(i12, transition.m3612q());
                    }
                    mutableScatterMap.m2511j();
                    size2 = snapshotStateList.size();
                    while (i14 < size2) {
                        Object obj14 = snapshotStateList.get(i14);
                        mutableScatterMap.m2516u(obj14, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj14, function3), composerMo14944y, 54));
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(861812273);
                    composerMo14944y.mo14933n();
                }
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                function0M19969a = companion8.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion8.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion8.m19973e());
                function2M19970b = companion8.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion8.m19972d());
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                composerMo14944y.mo14936q(-187482432);
                size = snapshotStateList.size();
                while (i11 < size) {
                    Object obj15 = snapshotStateList.get(i11);
                    composerMo14944y.mo14913P(-1081873445, function2.invoke(obj15));
                    function4 = (Function2) mutableScatterMap.m2595d(obj15);
                    if (function4 == null) {
                        composerMo14944y.mo14936q(821713034);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1081871785);
                        function4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14918U();
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            finiteAnimationSpec2 = finiteAnimationSpecM3258n;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function1 function8 = function2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2834b(Composer composer2, int i16) {
                        CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function8, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj16, Object obj17) {
                        m2834b((Composer) obj16, ((Number) obj17).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 2;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                finiteAnimationSpecM3258n = finiteAnimationSpec;
                if (composerMo14944y.mo14911N(finiteAnimationSpecM3258n)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 4;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function2 = function1;
                    if (composerMo14944y.mo14911N(function2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 8) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    }
                    if (i8 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj16) {
                                return obj16;
                            }
                        };
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    obj = objMo14909L;
                    if (objMo14909L == companion.m14946a()) {
                        SnapshotStateList snapshotStateListM15823f8 = SnapshotStateKt.m15823f();
                        snapshotStateListM15823f8.add(transition.m3604i());
                        composerMo14944y.mo14902E(snapshotStateListM15823f8);
                        obj = snapshotStateListM15823f8;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = ScatterMapKt.m2608d();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableScatterMap = (MutableScatterMap) objMo14909L2;
                    if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                        composerMo14944y.mo14936q(860660313);
                        if (snapshotStateList.size() == 1) {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj16) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj16, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj16) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj16, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj16) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj16, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj16) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj16, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860990897);
                        composerMo14944y.mo14933n();
                    }
                    if (mutableScatterMap.m2592a(transition.m3612q())) {
                        composerMo14944y.mo14936q(861052122);
                        it = snapshotStateList.iterator();
                        i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i13 = -1;
                                i12 = -1;
                                break;
                            } else {
                                if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                    i13 = -1;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if (i12 == i13) {
                            snapshotStateList.add(transition.m3612q());
                        } else {
                            snapshotStateList.set(i12, transition.m3612q());
                        }
                        mutableScatterMap.m2511j();
                        size2 = snapshotStateList.size();
                        while (i14 < size2) {
                            Object obj16 = snapshotStateList.get(i14);
                            mutableScatterMap.m2516u(obj16, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj16, function3), composerMo14944y, 54));
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(861812273);
                        composerMo14944y.mo14933n();
                    }
                    MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion9.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion9.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion9.m19973e());
                    function2M19970b = companion9.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e8, companion9.m19972d());
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                    composerMo14944y.mo14936q(-187482432);
                    size = snapshotStateList.size();
                    while (i11 < size) {
                        Object obj17 = snapshotStateList.get(i11);
                        composerMo14944y.mo14913P(-1081873445, function2.invoke(obj17));
                        function4 = (Function2) mutableScatterMap.m2595d(obj17);
                        if (function4 == null) {
                            composerMo14944y.mo14936q(821713034);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-1081871785);
                            function4.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14918U();
                    }
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    }
                    if (i8 != 0) {
                        function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj18) {
                                return obj18;
                            }
                        };
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    obj = objMo14909L;
                    if (objMo14909L == companion.m14946a()) {
                        SnapshotStateList snapshotStateListM15823f9 = SnapshotStateKt.m15823f();
                        snapshotStateListM15823f9.add(transition.m3604i());
                        composerMo14944y.mo14902E(snapshotStateListM15823f9);
                        obj = snapshotStateListM15823f9;
                    }
                    snapshotStateList = (SnapshotStateList) obj;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = ScatterMapKt.m2608d();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableScatterMap = (MutableScatterMap) objMo14909L2;
                    if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                        composerMo14944y.mo14936q(860660313);
                        if (snapshotStateList.size() == 1) {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj18) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj18, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj18) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj18, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(860794667);
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (z2) {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj18) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj18, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            } else {
                                objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(Object obj18) {
                                        return Boolean.valueOf(!Intrinsics.m151739e(obj18, transition.m3612q()));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                            mutableScatterMap.m2511j();
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860990897);
                        composerMo14944y.mo14933n();
                    }
                    if (mutableScatterMap.m2592a(transition.m3612q())) {
                        composerMo14944y.mo14936q(861052122);
                        it = snapshotStateList.iterator();
                        i12 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i13 = -1;
                                i12 = -1;
                                break;
                            } else {
                                if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                    i13 = -1;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if (i12 == i13) {
                            snapshotStateList.add(transition.m3612q());
                        } else {
                            snapshotStateList.set(i12, transition.m3612q());
                        }
                        mutableScatterMap.m2511j();
                        size2 = snapshotStateList.size();
                        while (i14 < size2) {
                            Object obj18 = snapshotStateList.get(i14);
                            mutableScatterMap.m2516u(obj18, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj18, function3), composerMo14944y, 54));
                        }
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(861812273);
                        composerMo14944y.mo14933n();
                    }
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion10.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion10.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion10.m19973e());
                    function2M19970b = companion10.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e9, companion10.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    composerMo14944y.mo14936q(-187482432);
                    size = snapshotStateList.size();
                    while (i11 < size) {
                        Object obj19 = snapshotStateList.get(i11);
                        composerMo14944y.mo14913P(-1081873445, function2.invoke(obj19));
                        function4 = (Function2) mutableScatterMap.m2595d(obj19);
                        if (function4 == null) {
                            composerMo14944y.mo14936q(821713034);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-1081871785);
                            function4.invoke(composerMo14944y, 0);
                            composerMo14944y.mo14933n();
                        }
                        composerMo14944y.mo14918U();
                    }
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                finiteAnimationSpec2 = finiteAnimationSpecM3258n;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function1 function9 = function2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2834b(Composer composer2, int i16) {
                            CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj110, Object obj111) {
                            m2834b((Composer) obj110, ((Number) obj111).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function2 = function1;
            if ((i4 & 8) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                }
                if (i8 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj110) {
                            return obj110;
                        }
                    };
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                obj = objMo14909L;
                if (objMo14909L == companion.m14946a()) {
                    SnapshotStateList snapshotStateListM15823f10 = SnapshotStateKt.m15823f();
                    snapshotStateListM15823f10.add(transition.m3604i());
                    composerMo14944y.mo14902E(snapshotStateListM15823f10);
                    obj = snapshotStateListM15823f10;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = ScatterMapKt.m2608d();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableScatterMap = (MutableScatterMap) objMo14909L2;
                if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                    composerMo14944y.mo14936q(860660313);
                    if (snapshotStateList.size() == 1) {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj110) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj110, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj110) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj110, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj110) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj110, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj110) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj110, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860990897);
                    composerMo14944y.mo14933n();
                }
                if (mutableScatterMap.m2592a(transition.m3612q())) {
                    composerMo14944y.mo14936q(861052122);
                    it = snapshotStateList.iterator();
                    i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i13 = -1;
                            i12 = -1;
                            break;
                        } else {
                            if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                i13 = -1;
                                break;
                            }
                            i12++;
                        }
                    }
                    if (i12 == i13) {
                        snapshotStateList.add(transition.m3612q());
                    } else {
                        snapshotStateList.set(i12, transition.m3612q());
                    }
                    mutableScatterMap.m2511j();
                    size2 = snapshotStateList.size();
                    while (i14 < size2) {
                        Object obj110 = snapshotStateList.get(i14);
                        mutableScatterMap.m2516u(obj110, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj110, function3), composerMo14944y, 54));
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(861812273);
                    composerMo14944y.mo14933n();
                }
                MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion11.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion11.m19973e());
                function2M19970b = companion11.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e10, companion11.m19972d());
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                composerMo14944y.mo14936q(-187482432);
                size = snapshotStateList.size();
                while (i11 < size) {
                    Object obj111 = snapshotStateList.get(i11);
                    composerMo14944y.mo14913P(-1081873445, function2.invoke(obj111));
                    function4 = (Function2) mutableScatterMap.m2595d(obj111);
                    if (function4 == null) {
                        composerMo14944y.mo14936q(821713034);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1081871785);
                        function4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14918U();
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                }
                if (i8 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj112) {
                            return obj112;
                        }
                    };
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                obj = objMo14909L;
                if (objMo14909L == companion.m14946a()) {
                    SnapshotStateList snapshotStateListM15823f11 = SnapshotStateKt.m15823f();
                    snapshotStateListM15823f11.add(transition.m3604i());
                    composerMo14944y.mo14902E(snapshotStateListM15823f11);
                    obj = snapshotStateListM15823f11;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = ScatterMapKt.m2608d();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableScatterMap = (MutableScatterMap) objMo14909L2;
                if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                    composerMo14944y.mo14936q(860660313);
                    if (snapshotStateList.size() == 1) {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj112) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj112, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj112) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj112, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj112) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj112, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj112) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj112, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860990897);
                    composerMo14944y.mo14933n();
                }
                if (mutableScatterMap.m2592a(transition.m3612q())) {
                    composerMo14944y.mo14936q(861052122);
                    it = snapshotStateList.iterator();
                    i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i13 = -1;
                            i12 = -1;
                            break;
                        } else {
                            if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                i13 = -1;
                                break;
                            }
                            i12++;
                        }
                    }
                    if (i12 == i13) {
                        snapshotStateList.add(transition.m3612q());
                    } else {
                        snapshotStateList.set(i12, transition.m3612q());
                    }
                    mutableScatterMap.m2511j();
                    size2 = snapshotStateList.size();
                    while (i14 < size2) {
                        Object obj112 = snapshotStateList.get(i14);
                        mutableScatterMap.m2516u(obj112, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj112, function3), composerMo14944y, 54));
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(861812273);
                    composerMo14944y.mo14933n();
                }
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                function0M19969a = companion12.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e11, companion12.m19972d());
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                composerMo14944y.mo14936q(-187482432);
                size = snapshotStateList.size();
                while (i11 < size) {
                    Object obj113 = snapshotStateList.get(i11);
                    composerMo14944y.mo14913P(-1081873445, function2.invoke(obj113));
                    function4 = (Function2) mutableScatterMap.m2595d(obj113);
                    if (function4 == null) {
                        composerMo14944y.mo14936q(821713034);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1081871785);
                        function4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14918U();
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            finiteAnimationSpec2 = finiteAnimationSpecM3258n;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function1 function10 = function2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2834b(Composer composer2, int i16) {
                        CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function10, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj114, Object obj115) {
                        m2834b((Composer) obj114, ((Number) obj115).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        finiteAnimationSpecM3258n = finiteAnimationSpec;
        i8 = i4 & 4;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                function2 = function1;
                if (composerMo14944y.mo14911N(function2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i4 & 8) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                }
                if (i8 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj114) {
                            return obj114;
                        }
                    };
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                obj = objMo14909L;
                if (objMo14909L == companion.m14946a()) {
                    SnapshotStateList snapshotStateListM15823f12 = SnapshotStateKt.m15823f();
                    snapshotStateListM15823f12.add(transition.m3604i());
                    composerMo14944y.mo14902E(snapshotStateListM15823f12);
                    obj = snapshotStateListM15823f12;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = ScatterMapKt.m2608d();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableScatterMap = (MutableScatterMap) objMo14909L2;
                if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                    composerMo14944y.mo14936q(860660313);
                    if (snapshotStateList.size() == 1) {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj114) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj114, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj114) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj114, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj114) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj114, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj114) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj114, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860990897);
                    composerMo14944y.mo14933n();
                }
                if (mutableScatterMap.m2592a(transition.m3612q())) {
                    composerMo14944y.mo14936q(861052122);
                    it = snapshotStateList.iterator();
                    i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i13 = -1;
                            i12 = -1;
                            break;
                        } else {
                            if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                i13 = -1;
                                break;
                            }
                            i12++;
                        }
                    }
                    if (i12 == i13) {
                        snapshotStateList.add(transition.m3612q());
                    } else {
                        snapshotStateList.set(i12, transition.m3612q());
                    }
                    mutableScatterMap.m2511j();
                    size2 = snapshotStateList.size();
                    while (i14 < size2) {
                        Object obj114 = snapshotStateList.get(i14);
                        mutableScatterMap.m2516u(obj114, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj114, function3), composerMo14944y, 54));
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(861812273);
                    composerMo14944y.mo14933n();
                }
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                function0M19969a = companion13.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion13.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion13.m19973e());
                function2M19970b = companion13.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e12, companion13.m19972d());
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                composerMo14944y.mo14936q(-187482432);
                size = snapshotStateList.size();
                while (i11 < size) {
                    Object obj115 = snapshotStateList.get(i11);
                    composerMo14944y.mo14913P(-1081873445, function2.invoke(obj115));
                    function4 = (Function2) mutableScatterMap.m2595d(obj115);
                    if (function4 == null) {
                        composerMo14944y.mo14936q(821713034);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1081871785);
                        function4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14918U();
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                }
                if (i8 != 0) {
                    function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj116) {
                            return obj116;
                        }
                    };
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                obj = objMo14909L;
                if (objMo14909L == companion.m14946a()) {
                    SnapshotStateList snapshotStateListM15823f13 = SnapshotStateKt.m15823f();
                    snapshotStateListM15823f13.add(transition.m3604i());
                    composerMo14944y.mo14902E(snapshotStateListM15823f13);
                    obj = snapshotStateListM15823f13;
                }
                snapshotStateList = (SnapshotStateList) obj;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = ScatterMapKt.m2608d();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableScatterMap = (MutableScatterMap) objMo14909L2;
                if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                    composerMo14944y.mo14936q(860660313);
                    if (snapshotStateList.size() == 1) {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj116) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj116, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj116) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj116, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(860794667);
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (z2) {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj116) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj116, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(Object obj116) {
                                    return Boolean.valueOf(!Intrinsics.m151739e(obj116, transition.m3612q()));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                        mutableScatterMap.m2511j();
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860990897);
                    composerMo14944y.mo14933n();
                }
                if (mutableScatterMap.m2592a(transition.m3612q())) {
                    composerMo14944y.mo14936q(861052122);
                    it = snapshotStateList.iterator();
                    i12 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i13 = -1;
                            i12 = -1;
                            break;
                        } else {
                            if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                                i13 = -1;
                                break;
                            }
                            i12++;
                        }
                    }
                    if (i12 == i13) {
                        snapshotStateList.add(transition.m3612q());
                    } else {
                        snapshotStateList.set(i12, transition.m3612q());
                    }
                    mutableScatterMap.m2511j();
                    size2 = snapshotStateList.size();
                    while (i14 < size2) {
                        Object obj116 = snapshotStateList.get(i14);
                        mutableScatterMap.m2516u(obj116, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj116, function3), composerMo14944y, 54));
                    }
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(861812273);
                    composerMo14944y.mo14933n();
                }
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion14.m19972d());
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                composerMo14944y.mo14936q(-187482432);
                size = snapshotStateList.size();
                while (i11 < size) {
                    Object obj117 = snapshotStateList.get(i11);
                    composerMo14944y.mo14913P(-1081873445, function2.invoke(obj117));
                    function4 = (Function2) mutableScatterMap.m2595d(obj117);
                    if (function4 == null) {
                        composerMo14944y.mo14936q(821713034);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1081871785);
                        function4.invoke(composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    }
                    composerMo14944y.mo14918U();
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            finiteAnimationSpec2 = finiteAnimationSpecM3258n;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function1 function11 = function2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2834b(Composer composer2, int i16) {
                        CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function11, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj118, Object obj119) {
                        m2834b((Composer) obj118, ((Number) obj119).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function2 = function1;
        if ((i4 & 8) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i10 = Segment.SIZE;
            }
            i5 |= i10;
        }
        if ((i5 & 9363) == 9362) {
            if (i15 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
            }
            if (i8 != 0) {
                function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj118) {
                        return obj118;
                    }
                };
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            obj = objMo14909L;
            if (objMo14909L == companion.m14946a()) {
                SnapshotStateList snapshotStateListM15823f14 = SnapshotStateKt.m15823f();
                snapshotStateListM15823f14.add(transition.m3604i());
                composerMo14944y.mo14902E(snapshotStateListM15823f14);
                obj = snapshotStateListM15823f14;
            }
            snapshotStateList = (SnapshotStateList) obj;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = ScatterMapKt.m2608d();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableScatterMap = (MutableScatterMap) objMo14909L2;
            if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                composerMo14944y.mo14936q(860660313);
                if (snapshotStateList.size() == 1) {
                    composerMo14944y.mo14936q(860794667);
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj118) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj118, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj118) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj118, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                    mutableScatterMap.m2511j();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860794667);
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj118) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj118, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj118) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj118, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                    mutableScatterMap.m2511j();
                    composerMo14944y.mo14933n();
                }
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(860990897);
                composerMo14944y.mo14933n();
            }
            if (mutableScatterMap.m2592a(transition.m3612q())) {
                composerMo14944y.mo14936q(861052122);
                it = snapshotStateList.iterator();
                i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i13 = -1;
                        i12 = -1;
                        break;
                    } else {
                        if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                            i13 = -1;
                            break;
                        }
                        i12++;
                    }
                }
                if (i12 == i13) {
                    snapshotStateList.add(transition.m3612q());
                } else {
                    snapshotStateList.set(i12, transition.m3612q());
                }
                mutableScatterMap.m2511j();
                size2 = snapshotStateList.size();
                while (i14 < size2) {
                    Object obj118 = snapshotStateList.get(i14);
                    mutableScatterMap.m2516u(obj118, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj118, function3), composerMo14944y, 54));
                }
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(861812273);
                composerMo14944y.mo14933n();
            }
            MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
            ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
            function0M19969a = companion15.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion15.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion15.m19973e());
            function2M19970b = companion15.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e14, companion15.m19972d());
            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
            composerMo14944y.mo14936q(-187482432);
            size = snapshotStateList.size();
            while (i11 < size) {
                Object obj119 = snapshotStateList.get(i11);
                composerMo14944y.mo14913P(-1081873445, function2.invoke(obj119));
                function4 = (Function2) mutableScatterMap.m2595d(obj119);
                if (function4 == null) {
                    composerMo14944y.mo14936q(821713034);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1081871785);
                    function4.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                }
                composerMo14944y.mo14918U();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i15 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
            }
            if (i8 != 0) {
                function2 = new Function1<Object, Object>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj1110) {
                        return obj1110;
                    }
                };
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(679005231, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:103)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            obj = objMo14909L;
            if (objMo14909L == companion.m14946a()) {
                SnapshotStateList snapshotStateListM15823f15 = SnapshotStateKt.m15823f();
                snapshotStateListM15823f15.add(transition.m3604i());
                composerMo14944y.mo14902E(snapshotStateListM15823f15);
                obj = snapshotStateListM15823f15;
            }
            snapshotStateList = (SnapshotStateList) obj;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = ScatterMapKt.m2608d();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableScatterMap = (MutableScatterMap) objMo14909L2;
            if (Intrinsics.m151739e(transition.m3604i(), transition.m3612q())) {
                composerMo14944y.mo14936q(860660313);
                if (snapshotStateList.size() == 1) {
                    composerMo14944y.mo14936q(860794667);
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj1110) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj1110, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj1110) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj1110, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                    mutableScatterMap.m2511j();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(860794667);
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (z2) {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj1110) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj1110, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<Object, Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(Object obj1110) {
                                return Boolean.valueOf(!Intrinsics.m151739e(obj1110, transition.m3612q()));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    CollectionsKt.m151068M(snapshotStateList, (Function1) objMo14909L3);
                    mutableScatterMap.m2511j();
                    composerMo14944y.mo14933n();
                }
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(860990897);
                composerMo14944y.mo14933n();
            }
            if (mutableScatterMap.m2592a(transition.m3612q())) {
                composerMo14944y.mo14936q(861052122);
                it = snapshotStateList.iterator();
                i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i13 = -1;
                        i12 = -1;
                        break;
                    } else {
                        if (Intrinsics.m151739e(function2.invoke(it.next()), function2.invoke(transition.m3612q()))) {
                            i13 = -1;
                            break;
                        }
                        i12++;
                    }
                }
                if (i12 == i13) {
                    snapshotStateList.add(transition.m3612q());
                } else {
                    snapshotStateList.set(i12, transition.m3612q());
                }
                mutableScatterMap.m2511j();
                size2 = snapshotStateList.size();
                while (i14 < size2) {
                    Object obj1110 = snapshotStateList.get(i14);
                    mutableScatterMap.m2516u(obj1110, ComposableLambdaKt.m16516e(-1426421288, true, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpecM3258n, obj1110, function3), composerMo14944y, 54));
                }
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(861812273);
                composerMo14944y.mo14933n();
            }
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
            ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
            function0M19969a = companion16.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion16.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion16.m19973e());
            function2M19970b = companion16.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e15, companion16.m19972d());
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
            composerMo14944y.mo14936q(-187482432);
            size = snapshotStateList.size();
            while (i11 < size) {
                Object obj1111 = snapshotStateList.get(i11);
                composerMo14944y.mo14913P(-1081873445, function2.invoke(obj1111));
                function4 = (Function2) mutableScatterMap.m2595d(obj1111);
                if (function4 == null) {
                    composerMo14944y.mo14936q(821713034);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1081871785);
                    function4.invoke(composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                }
                composerMo14944y.mo14918U();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        finiteAnimationSpec2 = finiteAnimationSpecM3258n;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Function1 function12 = function2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2834b(Composer composer2, int i16) {
                    CrossfadeKt.m2823a(transition, modifier4, finiteAnimationSpec2, function12, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj1112, Object obj1113) {
                    m2834b((Composer) obj1112, ((Number) obj1113).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m2824b(final Object obj, Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, String str, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        FiniteAnimationSpec finiteAnimationSpec2;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        Modifier modifier3;
        FiniteAnimationSpec finiteAnimationSpecM3258n;
        String str3;
        final FiniteAnimationSpec finiteAnimationSpec3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-310686752);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(obj) : composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i11 = i4 & 2;
        if (i11 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    finiteAnimationSpec2 = finiteAnimationSpec;
                    if (composerMo14944y.mo14911N(finiteAnimationSpec2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 16) != 0) {
                        i5 |= 24576;
                    } else if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                        } else {
                            finiteAnimationSpecM3258n = finiteAnimationSpec2;
                        }
                        if (i8 != 0) {
                            str3 = "Crossfade";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                        }
                        int i12 = i5 & 58352;
                        String str4 = str3;
                        m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i12, 4);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        str2 = str4;
                        finiteAnimationSpec3 = finiteAnimationSpecM3258n;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier2;
                        finiteAnimationSpec3 = finiteAnimationSpec2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier3;
                        final String str5 = str2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2826b(Composer composer2, int i13) {
                                CrossfadeKt.m2824b(obj, modifier4, finiteAnimationSpec3, str5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m2826b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                str2 = str;
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    } else {
                        finiteAnimationSpecM3258n = finiteAnimationSpec2;
                    }
                    if (i8 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i13 = i5 & 58352;
                    String str6 = str3;
                    m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i13, 4);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    str2 = str6;
                    finiteAnimationSpec3 = finiteAnimationSpecM3258n;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    } else {
                        finiteAnimationSpecM3258n = finiteAnimationSpec2;
                    }
                    if (i8 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i14 = i5 & 58352;
                    String str7 = str3;
                    m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i14, 4);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    str2 = str7;
                    finiteAnimationSpec3 = finiteAnimationSpecM3258n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier3;
                    final String str8 = str2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2826b(Composer composer2, int i15) {
                            CrossfadeKt.m2824b(obj, modifier5, finiteAnimationSpec3, str8, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m2826b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            finiteAnimationSpec2 = finiteAnimationSpec;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    } else {
                        finiteAnimationSpecM3258n = finiteAnimationSpec2;
                    }
                    if (i8 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i15 = i5 & 58352;
                    String str9 = str3;
                    m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i15, 4);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    str2 = str9;
                    finiteAnimationSpec3 = finiteAnimationSpecM3258n;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    } else {
                        finiteAnimationSpecM3258n = finiteAnimationSpec2;
                    }
                    if (i8 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i16 = i5 & 58352;
                    String str10 = str3;
                    m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i16, 4);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    str2 = str10;
                    finiteAnimationSpec3 = finiteAnimationSpecM3258n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier3;
                    final String str11 = str2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2826b(Composer composer2, int i17) {
                            CrossfadeKt.m2824b(obj, modifier6, finiteAnimationSpec3, str11, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m2826b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            str2 = str;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecM3258n = finiteAnimationSpec2;
                }
                if (i8 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i17 = i5 & 58352;
                String str12 = str3;
                m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i17, 4);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str2 = str12;
                finiteAnimationSpec3 = finiteAnimationSpecM3258n;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecM3258n = finiteAnimationSpec2;
                }
                if (i8 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i18 = i5 & 58352;
                String str13 = str3;
                m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i18, 4);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str2 = str13;
                finiteAnimationSpec3 = finiteAnimationSpecM3258n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier3;
                final String str14 = str2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2826b(Composer composer2, int i19) {
                        CrossfadeKt.m2824b(obj, modifier7, finiteAnimationSpec3, str14, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m2826b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                finiteAnimationSpec2 = finiteAnimationSpec;
                if (composerMo14944y.mo14911N(finiteAnimationSpec2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    } else {
                        finiteAnimationSpecM3258n = finiteAnimationSpec2;
                    }
                    if (i8 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i19 = i5 & 58352;
                    String str15 = str3;
                    m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i19, 4);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    str2 = str15;
                    finiteAnimationSpec3 = finiteAnimationSpecM3258n;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                    } else {
                        finiteAnimationSpecM3258n = finiteAnimationSpec2;
                    }
                    if (i8 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                    }
                    int i110 = i5 & 58352;
                    String str16 = str3;
                    m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i110, 4);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    str2 = str16;
                    finiteAnimationSpec3 = finiteAnimationSpecM3258n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier3;
                    final String str17 = str2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2826b(Composer composer2, int i111) {
                            CrossfadeKt.m2824b(obj, modifier8, finiteAnimationSpec3, str17, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m2826b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            str2 = str;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecM3258n = finiteAnimationSpec2;
                }
                if (i8 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i111 = i5 & 58352;
                String str18 = str3;
                m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i111, 4);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str2 = str18;
                finiteAnimationSpec3 = finiteAnimationSpecM3258n;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecM3258n = finiteAnimationSpec2;
                }
                if (i8 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i112 = i5 & 58352;
                String str19 = str3;
                m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i112, 4);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str2 = str19;
                finiteAnimationSpec3 = finiteAnimationSpecM3258n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier3;
                final String str110 = str2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2826b(Composer composer2, int i113) {
                        CrossfadeKt.m2824b(obj, modifier9, finiteAnimationSpec3, str110, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m2826b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        finiteAnimationSpec2 = finiteAnimationSpec;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecM3258n = finiteAnimationSpec2;
                }
                if (i8 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i113 = i5 & 58352;
                String str111 = str3;
                m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i113, 4);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str2 = str111;
                finiteAnimationSpec3 = finiteAnimationSpecM3258n;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecM3258n = finiteAnimationSpec2;
                }
                if (i8 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
                }
                int i114 = i5 & 58352;
                String str112 = str3;
                m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i114, 4);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                str2 = str112;
                finiteAnimationSpec3 = finiteAnimationSpecM3258n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier3;
                final String str113 = str2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2826b(Composer composer2, int i115) {
                        CrossfadeKt.m2824b(obj, modifier10, finiteAnimationSpec3, str113, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m2826b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        str2 = str;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i10 = Segment.SIZE;
            }
            i5 |= i10;
        }
        if ((i5 & 9363) == 9362) {
            if (i11 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
            } else {
                finiteAnimationSpecM3258n = finiteAnimationSpec2;
            }
            if (i8 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
            }
            int i115 = i5 & 58352;
            String str114 = str3;
            m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i115, 4);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            str2 = str114;
            finiteAnimationSpec3 = finiteAnimationSpecM3258n;
        } else {
            if (i11 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                finiteAnimationSpecM3258n = AnimationSpecKt.m3258n(0, 0, null, 7, null);
            } else {
                finiteAnimationSpecM3258n = finiteAnimationSpec2;
            }
            if (i8 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-310686752, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
            }
            int i116 = i5 & 58352;
            String str115 = str3;
            m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, str3, composerMo14944y, (i5 & 14) | ((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), modifier3, finiteAnimationSpecM3258n, null, function3, composerMo14944y, i116, 4);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            str2 = str115;
            finiteAnimationSpec3 = finiteAnimationSpecM3258n;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier3;
            final String str116 = str2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2826b(Composer composer2, int i117) {
                    CrossfadeKt.m2824b(obj, modifier11, finiteAnimationSpec3, str116, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m2826b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m2825c(final Object obj, Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(523603005);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(obj) : composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(finiteAnimationSpec) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i7 != 0) {
                finiteAnimationSpec = AnimationSpecKt.m3258n(0, 0, null, 7, null);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(523603005, i5, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:71)");
            }
            m2823a(androidx.compose.animation.core.TransitionKt.m3665h(obj, null, composerMo14944y, i5 & 14, 2), modifier, finiteAnimationSpec, null, function3, composerMo14944y, (i5 & 1008) | ((i5 << 3) & 57344), 4);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2827b(Composer composer2, int i8) {
                    CrossfadeKt.m2825c(obj, modifier2, finiteAnimationSpec2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m2827b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
