package androidx.compose.material;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpOffset;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJW\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/material/ExposedDropdownMenuBoxScope;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "", "matchTextFieldWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", MRAIDCommunicatorUtil.STATES_EXPANDED, "Lkotlin/Function0;", "", "onDismissRequest", "modifier", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalMaterialApi
@SourceDebugExtension
public abstract class ExposedDropdownMenuBoxScope {
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Modifier m9641c(ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope, Modifier modifier, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposedDropdownSize");
        }
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return exposedDropdownMenuBoxScope.mo9643b(modifier, z2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014d  */
    /* JADX WARN: Code duplicated, block: B:103:0x015d  */
    /* JADX WARN: Code duplicated, block: B:106:0x018e  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:114:0x01df  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:97:0x0135  */
    /* JADX INFO: renamed from: a */
    public final void m9642a(final boolean z2, final Function0 function0, Modifier modifier, ScrollState scrollState, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        final ScrollState scrollState2;
        int i6;
        int i7;
        Modifier modifier3;
        Modifier modifier4;
        ScrollState scrollStateM4209c;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableTransitionState mutableTransitionState;
        Object objMo14909L2;
        final MutableState mutableState;
        Object objMo14909L3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(63962088);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i8 = i4 & 4;
        if (i8 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    scrollState2 = scrollState;
                    int i9 = composerMo14944y.mo14935p(scrollState2) ? C13781a.f101803n : 1024;
                    i5 |= i9;
                } else {
                    scrollState2 = scrollState;
                }
                i5 |= i9;
            } else {
                scrollState2 = scrollState;
            }
            if ((i4 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i6 = Segment.SIZE;
                    }
                    i5 |= i6;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i5 |= i7;
                }
                if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i8 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            modifier4 = modifier3;
                            scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                        } else {
                            modifier4 = modifier3;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = new MutableTransitionState(Boolean.FALSE);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableTransitionState = (MutableTransitionState) objMo14909L;
                        mutableTransitionState.m3432h(Boolean.valueOf(z2));
                        if (!((Boolean) mutableTransitionState.mo3427a()).booleanValue() || ((Boolean) mutableTransitionState.mo3428b()).booleanValue()) {
                            composerMo14944y.mo14936q(-667706424);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            long jM23576a = DpOffset.INSTANCE.m23576a();
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9646b(IntRect intRect, IntRect intRect2) {
                                        mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9646b((IntRect) obj, (IntRect) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            final ScrollState scrollState3 = scrollStateM4209c;
                            final Modifier modifier5 = modifier4;
                            ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a, density, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9644b(Composer composer2, int i10) {
                                    if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                                    }
                                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState3, ExposedDropdownMenuBoxScope.m9641c(this, modifier5, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9644b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-666809811);
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier4;
                        scrollState2 = scrollStateM4209c;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        modifier4 = modifier2;
                    }
                    scrollStateM4209c = scrollState2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new MutableTransitionState(Boolean.FALSE);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableTransitionState = (MutableTransitionState) objMo14909L;
                    mutableTransitionState.m3432h(Boolean.valueOf(z2));
                    if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                        composerMo14944y.mo14936q(-667706424);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density2 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        long jM23576a2 = DpOffset.INSTANCE.m23576a();
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9646b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9646b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        final ScrollState scrollState4 = scrollStateM4209c;
                        final Modifier modifier6 = modifier4;
                        ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a2, density2, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9644b(Composer composer2, int i10) {
                                if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState4, ExposedDropdownMenuBoxScope.m9641c(this, modifier6, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-667706424);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        Density density3 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        long jM23576a3 = DpOffset.INSTANCE.m23576a();
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9646b(IntRect intRect, IntRect intRect2) {
                                    mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9646b((IntRect) obj, (IntRect) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        final ScrollState scrollState5 = scrollStateM4209c;
                        final Modifier modifier7 = modifier4;
                        ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a3, density3, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9644b(Composer composer2, int i10) {
                                if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                                }
                                MenuKt.m9766a(mutableTransitionState, mutableState, scrollState5, ExposedDropdownMenuBoxScope.m9641c(this, modifier7, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    scrollState2 = scrollStateM4209c;
                } else {
                    composerMo14944y.mo14930k();
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9645b(Composer composer2, int i10) {
                            this.f13180g.m9642a(z2, function0, modifier2, scrollState2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9645b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density4 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a4 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState6 = scrollStateM4209c;
                    final Modifier modifier8 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a4, density4, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState6, ExposedDropdownMenuBoxScope.m9641c(this, modifier8, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density5 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a5 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState7 = scrollStateM4209c;
                    final Modifier modifier9 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a5, density5, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState7, ExposedDropdownMenuBoxScope.m9641c(this, modifier9, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                scrollState2 = scrollStateM4209c;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density6 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a6 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState8 = scrollStateM4209c;
                    final Modifier modifier10 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a6, density6, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState8, ExposedDropdownMenuBoxScope.m9641c(this, modifier10, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density7 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a7 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState9 = scrollStateM4209c;
                    final Modifier modifier11 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a7, density7, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState9, ExposedDropdownMenuBoxScope.m9641c(this, modifier11, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                scrollState2 = scrollStateM4209c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9645b(Composer composer2, int i10) {
                        this.f13180g.m9642a(z2, function0, modifier2, scrollState2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9645b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                scrollState2 = scrollState;
                if (composerMo14944y.mo14935p(scrollState2)) {
                }
                i5 |= i9;
            } else {
                scrollState2 = scrollState;
            }
            i5 |= i9;
        } else {
            scrollState2 = scrollState;
        }
        if ((i4 & 16) != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i6 = Segment.SIZE;
                }
                i5 |= i6;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density8 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a8 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState10 = scrollStateM4209c;
                    final Modifier modifier12 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a8, density8, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState10, ExposedDropdownMenuBoxScope.m9641c(this, modifier12, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density9 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a9 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState11 = scrollStateM4209c;
                    final Modifier modifier13 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a9, density9, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState11, ExposedDropdownMenuBoxScope.m9641c(this, modifier13, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                scrollState2 = scrollStateM4209c;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                } else {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        modifier4 = modifier3;
                        scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                    } else {
                        modifier4 = modifier3;
                        scrollStateM4209c = scrollState2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new MutableTransitionState(Boolean.FALSE);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableTransitionState = (MutableTransitionState) objMo14909L;
                mutableTransitionState.m3432h(Boolean.valueOf(z2));
                if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density10 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a10 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState12 = scrollStateM4209c;
                    final Modifier modifier14 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a10, density10, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState12, ExposedDropdownMenuBoxScope.m9641c(this, modifier14, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-667706424);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    Density density11 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    long jM23576a11 = DpOffset.INSTANCE.m23576a();
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9646b(IntRect intRect, IntRect intRect2) {
                                mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9646b((IntRect) obj, (IntRect) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final ScrollState scrollState13 = scrollStateM4209c;
                    final Modifier modifier15 = modifier4;
                    ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a11, density11, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9644b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                            }
                            MenuKt.m9766a(mutableTransitionState, mutableState, scrollState13, ExposedDropdownMenuBoxScope.m9641c(this, modifier15, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                scrollState2 = scrollStateM4209c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9645b(Composer composer2, int i10) {
                        this.f13180g.m9642a(z2, function0, modifier2, scrollState2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9645b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i5 |= i7;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                } else {
                    modifier4 = modifier3;
                    scrollStateM4209c = scrollState2;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                } else {
                    modifier4 = modifier3;
                    scrollStateM4209c = scrollState2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new MutableTransitionState(Boolean.FALSE);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableTransitionState = (MutableTransitionState) objMo14909L;
            mutableTransitionState.m3432h(Boolean.valueOf(z2));
            if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                composerMo14944y.mo14936q(-667706424);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density12 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                long jM23576a12 = DpOffset.INSTANCE.m23576a();
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9646b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9646b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final ScrollState scrollState14 = scrollStateM4209c;
                final Modifier modifier16 = modifier4;
                ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a12, density12, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9644b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState14, ExposedDropdownMenuBoxScope.m9641c(this, modifier16, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9644b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-667706424);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density13 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                long jM23576a13 = DpOffset.INSTANCE.m23576a();
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9646b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9646b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final ScrollState scrollState15 = scrollStateM4209c;
                final Modifier modifier17 = modifier4;
                ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a13, density13, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9644b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState15, ExposedDropdownMenuBoxScope.m9641c(this, modifier17, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9644b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            scrollState2 = scrollStateM4209c;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                } else {
                    modifier4 = modifier3;
                    scrollStateM4209c = scrollState2;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    modifier4 = modifier3;
                    scrollStateM4209c = ScrollKt.m4209c(0, composerMo14944y, 0, 1);
                } else {
                    modifier4 = modifier3;
                    scrollStateM4209c = scrollState2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(63962088, i5, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:236)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new MutableTransitionState(Boolean.FALSE);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableTransitionState = (MutableTransitionState) objMo14909L;
            mutableTransitionState.m3432h(Boolean.valueOf(z2));
            if (((Boolean) mutableTransitionState.mo3427a()).booleanValue()) {
                composerMo14944y.mo14936q(-667706424);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density14 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                long jM23576a14 = DpOffset.INSTANCE.m23576a();
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9646b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9646b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final ScrollState scrollState16 = scrollStateM4209c;
                final Modifier modifier18 = modifier4;
                ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a14, density14, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9644b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState16, ExposedDropdownMenuBoxScope.m9641c(this, modifier18, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9644b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-667706424);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(TransformOrigin.m18209b(TransformOrigin.INSTANCE.m18218a()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                Density density15 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                long jM23576a15 = DpOffset.INSTANCE.m23576a();
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9646b(IntRect intRect, IntRect intRect2) {
                            mutableState.setValue(TransformOrigin.m18209b(MenuKt.m9773h(intRect, intRect2)));
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9646b((IntRect) obj, (IntRect) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final ScrollState scrollState17 = scrollStateM4209c;
                final Modifier modifier19 = modifier4;
                ExposedDropdownMenuPopup_androidKt.m10513a(function0, new DropdownMenuPositionProvider(jM23576a15, density15, (Function2) objMo14909L3, null), ComposableLambdaKt.m16516e(1001349006, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9644b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1001349006, i10, -1, "androidx.compose.material.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:263)");
                        }
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState17, ExposedDropdownMenuBoxScope.m9641c(this, modifier19, false, 1, null), function3, composer2, MutableTransitionState.f5030d | 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9644b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & 14) | 384, 0);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            scrollState2 = scrollStateM4209c;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9645b(Composer composer2, int i10) {
                    this.f13180g.m9642a(z2, function0, modifier2, scrollState2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9645b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract Modifier mo9643b(Modifier modifier, boolean z2);
}
