package androidx.compose.material;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.unit.C1840Dp;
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
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aP\u0010\u000b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a^\u0010\u0010\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "checked", "Lkotlin/Function1;", "onCheckedChange", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "RippleRadius", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IconButtonKt {

    /* JADX INFO: renamed from: a */
    private static final float f13302a = C1840Dp.m23553h(24);

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0129  */
    /* JADX WARN: Code duplicated, block: B:81:0x012d  */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x015a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0173  */
    /* JADX WARN: Code duplicated, block: B:91:0x018b  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c4  */
    /* JADX INFO: renamed from: a */
    public static final void m9715a(final Function0 function0, Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        int i10;
        int i11;
        Modifier modifier3;
        boolean z4;
        MutableInteractionSource mutableInteractionSource3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        float fM9478b;
        final boolean z5;
        final MutableInteractionSource mutableInteractionSource4;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-111063634);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 16) != 0) {
                        i5 |= 24576;
                    } else if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    i11 = i5;
                    if ((i11 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                        }
                        Modifier modifierM3945a = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        function0M19969a = companion.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        function2M19970b = companion.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        if (z4) {
                            composerMo14944y.mo14936q(1885392311);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(1885393144);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier4 = modifier2;
                        z5 = z3;
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9717b(Composer composer2, int i13) {
                                IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9717b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                i11 = i5;
                if ((i11 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                    }
                    Modifier modifierM3945a2 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion2.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                    function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    if (z4) {
                        composerMo14944y.mo14936q(1885392311);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(1885393144);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                    }
                    Modifier modifierM3945a3 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a3);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion3.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                    function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                    if (z4) {
                        composerMo14944y.mo14936q(1885392311);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(1885393144);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9717b(Composer composer2, int i13) {
                            IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9717b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                i11 = i5;
                if ((i11 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                    }
                    Modifier modifierM3945a4 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a4);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion4.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                    function2M19970b = companion4.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                    if (z4) {
                        composerMo14944y.mo14936q(1885392311);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(1885393144);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                    }
                    Modifier modifierM3945a5 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a5);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion5.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion5.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                    function2M19970b = companion5.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                    if (z4) {
                        composerMo14944y.mo14936q(1885392311);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(1885393144);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9717b(Composer composer2, int i13) {
                            IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9717b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            i11 = i5;
            if ((i11 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                }
                Modifier modifierM3945a6 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a6);
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                function0M19969a = companion6.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion6.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                function2M19970b = companion6.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                if (z4) {
                    composerMo14944y.mo14936q(1885392311);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(1885393144);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                modifier4 = modifier3;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                }
                Modifier modifierM3945a7 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a7);
                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                function0M19969a = companion7.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion7.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                function2M19970b = companion7.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                if (z4) {
                    composerMo14944y.mo14936q(1885392311);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(1885393144);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9717b(Composer composer2, int i13) {
                        IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9717b((Composer) obj, ((Number) obj2).intValue());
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
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                i11 = i5;
                if ((i11 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                    }
                    Modifier modifierM3945a8 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                    MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a8);
                    ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion8.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion8.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
                    function2M19970b = companion8.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                    if (z4) {
                        composerMo14944y.mo14936q(1885392311);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(1885393144);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                    }
                    Modifier modifierM3945a9 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a9);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion9.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion9.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                    function2M19970b = companion9.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    if (z4) {
                        composerMo14944y.mo14936q(1885392311);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(1885393144);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9717b(Composer composer2, int i13) {
                            IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9717b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            i11 = i5;
            if ((i11 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                }
                Modifier modifierM3945a10 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a10);
                ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                function0M19969a = companion10.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion10.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                function2M19970b = companion10.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                if (z4) {
                    composerMo14944y.mo14936q(1885392311);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(1885393144);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                modifier4 = modifier3;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                }
                Modifier modifierM3945a11 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a11);
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion11.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                function2M19970b = companion11.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                if (z4) {
                    composerMo14944y.mo14936q(1885392311);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(1885393144);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9717b(Composer composer2, int i13) {
                        IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9717b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            i11 = i5;
            if ((i11 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                }
                Modifier modifierM3945a12 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a12);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                function0M19969a = companion12.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                if (z4) {
                    composerMo14944y.mo14936q(1885392311);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(1885393144);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                modifier4 = modifier3;
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
                }
                Modifier modifierM3945a13 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a13);
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                function0M19969a = companion13.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion13.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                function2M19970b = companion13.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                if (z4) {
                    composerMo14944y.mo14936q(1885392311);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(1885393144);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9717b(Composer composer2, int i13) {
                        IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9717b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i10 = Segment.SIZE;
            }
            i5 |= i10;
        }
        i11 = i5;
        if ((i11 & 9363) == 9362) {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
            }
            Modifier modifierM3945a14 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
            MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a14);
            ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
            function0M19969a = companion14.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion14.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
            function2M19970b = companion14.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
            if (z4) {
                composerMo14944y.mo14936q(1885392311);
                fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
            } else {
                composerMo14944y.mo14936q(1885393144);
                fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
            }
            composerMo14944y.mo14933n();
            CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z4;
            mutableInteractionSource4 = mutableInteractionSource3;
            modifier4 = modifier3;
        } else {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-111063634, i11, -1, "androidx.compose.material.IconButton (IconButton.kt:62)");
            }
            Modifier modifierM3945a15 = ClickableKt.m3945a(InteractiveComponentSizeKt.m9728c(modifier3), mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : Role.m21687h(Role.INSTANCE.m21694a()), function0);
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM3945a15);
            ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
            function0M19969a = companion15.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion15.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
            function2M19970b = companion15.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
            if (z4) {
                composerMo14944y.mo14936q(1885392311);
                fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
            } else {
                composerMo14944y.mo14936q(1885393144);
                fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
            }
            composerMo14944y.mo14933n();
            CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i11 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z4;
            mutableInteractionSource4 = mutableInteractionSource3;
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9717b(Composer composer2, int i13) {
                    IconButtonKt.m9715a(function0, modifier4, z5, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9717b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0193  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0149  */
    /* JADX WARN: Code duplicated, block: B:92:0x014d  */
    /* JADX WARN: Code duplicated, block: B:95:0x016c  */
    /* JADX WARN: Code duplicated, block: B:97:0x017a  */
    /* JADX INFO: renamed from: b */
    public static final void m9716b(final boolean z2, final Function1 function1, Modifier modifier, boolean z3, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        MutableInteractionSource mutableInteractionSource2;
        int i11;
        int i12;
        int i13;
        final Modifier modifier3;
        boolean z5;
        MutableInteractionSource mutableInteractionSource3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        float fM9478b;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-54657793);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        z4 = z3;
                        if (composerMo14944y.mo14938s(z4)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            mutableInteractionSource2 = mutableInteractionSource;
                            if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function2)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i5 |= i12;
                        }
                        i13 = i5;
                        if ((74899 & i13) == 74898 || !composerMo14944y.mo14921b()) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                            }
                            Modifier modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            function0M19969a = companion.m19969a();
                            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M19969a);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            composerM15873a = Updater.m15873a(composerMo14944y);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            if (z5) {
                                composerMo14944y.mo14936q(-2034925461);
                                fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                            } else {
                                composerMo14944y.mo14936q(-2034924628);
                                fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                            }
                            composerMo14944y.mo14933n();
                            CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                            composerMo14944y.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            mutableInteractionSource4 = mutableInteractionSource3;
                            z6 = z5;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            z6 = z4;
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9718b(Composer composer2, int i14) {
                                    IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9718b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    mutableInteractionSource2 = mutableInteractionSource;
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    i13 = i5;
                    if ((74899 & i13) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a2 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a2);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion2.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                        function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a3 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a3);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion3.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                        function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9718b(Composer composer2, int i14) {
                                IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9718b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                z4 = z3;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    i13 = i5;
                    if ((74899 & i13) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a4 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a4);
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion4.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion4.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                        function2M19970b = companion4.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a5 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a5);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion5.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion5.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                        function2M19970b = companion5.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9718b(Composer composer2, int i14) {
                                IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9718b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i5;
                if ((74899 & i13) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a6 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a6);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion6.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion6.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                    function2M19970b = companion6.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a7 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a7);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion7.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion7.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                    function2M19970b = companion7.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9718b(Composer composer2, int i14) {
                            IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9718b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            modifier2 = modifier;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    i13 = i5;
                    if ((74899 & i13) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a8 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a8);
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion8.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion8.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
                        function2M19970b = companion8.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a9 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a9);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion9.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion9.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                        function2M19970b = companion9.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9718b(Composer composer2, int i14) {
                                IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9718b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i5;
                if ((74899 & i13) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a10 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a10);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion10.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion10.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                    function2M19970b = companion10.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a11 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a11);
                    ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion11.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                    function2M19970b = companion11.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9718b(Composer composer2, int i14) {
                            IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9718b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i5;
                if ((74899 & i13) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a12 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a12);
                    ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion12.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion12.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                    function2M19970b = companion12.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a13 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a13);
                    ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion13.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion13.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                    function2M19970b = companion13.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9718b(Composer composer2, int i14) {
                            IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9718b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            i13 = i5;
            if ((74899 & i13) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a14 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a14);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a15 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a15);
                ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                function0M19969a = companion15.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion15.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
                function2M19970b = companion15.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9718b(Composer composer2, int i14) {
                        IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9718b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    i13 = i5;
                    if ((74899 & i13) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a16 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h16 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a16);
                        ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion16.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h16, companion16.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion16.m19973e());
                        function2M19970b = companion16.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e16, companion16.m19972d());
                        BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                        }
                        Modifier modifierM6843a17 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                        MeasurePolicy measurePolicyM5080h17 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a17);
                        ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion17.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h17, companion17.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d17, companion17.m19973e());
                        function2M19970b = companion17.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e17, companion17.m19972d());
                        BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.f7298a;
                        if (z5) {
                            composerMo14944y.mo14936q(-2034925461);
                            fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                        } else {
                            composerMo14944y.mo14936q(-2034924628);
                            fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                        }
                        composerMo14944y.mo14933n();
                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource3;
                        z6 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9718b(Composer composer2, int i14) {
                                IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9718b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i5;
                if ((74899 & i13) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a18 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h18 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a18);
                    ComposeUiNode.Companion companion18 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion18.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h18, companion18.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d18, companion18.m19973e());
                    function2M19970b = companion18.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e18, companion18.m19972d());
                    BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a19 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h19 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a19);
                    ComposeUiNode.Companion companion19 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion19.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h19, companion19.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion19.m19973e());
                    function2M19970b = companion19.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e19, companion19.m19972d());
                    BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9718b(Composer composer2, int i14) {
                            IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9718b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i5;
                if ((74899 & i13) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a110 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h110 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a110);
                    ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion110.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h110, companion110.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d110, companion110.m19973e());
                    function2M19970b = companion110.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e110, companion110.m19972d());
                    BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a111 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h111 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a111);
                    ComposeUiNode.Companion companion111 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion111.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h111, companion111.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d111, companion111.m19973e());
                    function2M19970b = companion111.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e111, companion111.m19972d());
                    BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9718b(Composer composer2, int i14) {
                            IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9718b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            i13 = i5;
            if ((74899 & i13) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a112 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h112 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a112);
                ComposeUiNode.Companion companion112 = ComposeUiNode.INSTANCE;
                function0M19969a = companion112.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h112, companion112.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d112, companion112.m19973e());
                function2M19970b = companion112.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e112, companion112.m19972d());
                BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a113 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h113 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a113);
                ComposeUiNode.Companion companion113 = ComposeUiNode.INSTANCE;
                function0M19969a = companion113.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h113, companion113.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d113, companion113.m19973e());
                function2M19970b = companion113.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e113, companion113.m19972d());
                BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9718b(Composer composer2, int i14) {
                        IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9718b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i5;
                if ((74899 & i13) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a114 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h114 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a114);
                    ComposeUiNode.Companion companion114 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion114.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h114, companion114.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d114, companion114.m19973e());
                    function2M19970b = companion114.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e114, companion114.m19972d());
                    BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                    }
                    Modifier modifierM6843a115 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                    MeasurePolicy measurePolicyM5080h115 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a115);
                    ComposeUiNode.Companion companion115 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion115.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h115, companion115.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion115.m19973e());
                    function2M19970b = companion115.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e115, companion115.m19972d());
                    BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.f7298a;
                    if (z5) {
                        composerMo14944y.mo14936q(-2034925461);
                        fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                    } else {
                        composerMo14944y.mo14936q(-2034924628);
                        fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource3;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9718b(Composer composer2, int i14) {
                            IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9718b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            i13 = i5;
            if ((74899 & i13) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a116 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h116 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a116);
                ComposeUiNode.Companion companion116 = ComposeUiNode.INSTANCE;
                function0M19969a = companion116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h116, companion116.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d116, companion116.m19973e());
                function2M19970b = companion116.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e116, companion116.m19972d());
                BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a117 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h117 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a117);
                ComposeUiNode.Companion companion117 = ComposeUiNode.INSTANCE;
                function0M19969a = companion117.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h117, companion117.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d117, companion117.m19973e());
                function2M19970b = companion117.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e117, companion117.m19972d());
                BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9718b(Composer composer2, int i14) {
                        IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9718b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z3;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            i13 = i5;
            if ((74899 & i13) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a118 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h118 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a118);
                ComposeUiNode.Companion companion118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h118, companion118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d118, companion118.m19973e());
                function2M19970b = companion118.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e118, companion118.m19972d());
                BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
                }
                Modifier modifierM6843a119 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
                MeasurePolicy measurePolicyM5080h119 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a119);
                ComposeUiNode.Companion companion119 = ComposeUiNode.INSTANCE;
                function0M19969a = companion119.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h119, companion119.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d119, companion119.m19973e());
                function2M19970b = companion119.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e119, companion119.m19972d());
                BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.f7298a;
                if (z5) {
                    composerMo14944y.mo14936q(-2034925461);
                    fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
                } else {
                    composerMo14944y.mo14936q(-2034924628);
                    fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource3;
                z6 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9718b(Composer composer2, int i14) {
                        IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9718b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        i13 = i5;
        if ((74899 & i13) == 74898) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i8 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i10 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
            }
            Modifier modifierM6843a1110 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
            MeasurePolicy measurePolicyM5080h1110 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a1110);
            ComposeUiNode.Companion companion1110 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1110.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h1110, companion1110.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1110, companion1110.m19973e());
            function2M19970b = companion1110.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1110, companion1110.m19972d());
            BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.f7298a;
            if (z5) {
                composerMo14944y.mo14936q(-2034925461);
                fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
            } else {
                composerMo14944y.mo14936q(-2034924628);
                fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
            }
            composerMo14944y.mo14933n();
            CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource3;
            z6 = z5;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i8 != 0) {
                z5 = true;
            } else {
                z5 = z4;
            }
            if (i10 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-54657793, i13, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:106)");
            }
            Modifier modifierM6843a1111 = ToggleableKt.m6843a(InteractiveComponentSizeKt.m9728c(modifier3), z2, mutableInteractionSource3, RippleKt.m9987f(false, f13302a, 0L, composerMo14944y, 54, 4), z5, Role.m21687h(Role.INSTANCE.m21695b()), function1);
            MeasurePolicy measurePolicyM5080h1111 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM6843a1111);
            ComposeUiNode.Companion companion1111 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h1111, companion1111.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion1111.m19973e());
            function2M19970b = companion1111.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1111, companion1111.m19972d());
            BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.f7298a;
            if (z5) {
                composerMo14944y.mo14936q(-2034925461);
                fM9478b = ((Number) composerMo14944y.mo14900C(ContentAlphaKt.m9481a())).floatValue();
            } else {
                composerMo14944y.mo14936q(-2034924628);
                fM9478b = ContentAlpha.f12829a.m9478b(composerMo14944y, 6);
            }
            composerMo14944y.mo14933n();
            CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b)), function2, composerMo14944y, ((i13 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource3;
            z6 = z5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.IconButtonKt$IconToggleButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9718b(Composer composer2, int i14) {
                    IconButtonKt.m9716b(z2, function1, modifier3, z6, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9718b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
