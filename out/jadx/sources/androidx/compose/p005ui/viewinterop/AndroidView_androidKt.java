package androidx.compose.p005ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.Owner;
import androidx.compose.p005ui.node.UiApplier;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.p505compose.LocalLifecycleOwnerKt;
import androidx.p509savedstate.SavedStateRegistryOwner;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aM\u0010\t\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a{\u0010\r\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00022\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a^\u0010 \u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a#\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$\"(\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0002\b%8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m150671d2 = {"Landroid/view/View;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "Landroid/content/Context;", "factory", "Landroidx/compose/ui/Modifier;", "modifier", "", "update", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "onReset", "onRelease", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/Updater;", "", "compositeKeyHash", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "savedStateRegistryOwner", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/runtime/CompositionLocalMap;", "compositionLocalMap", "g", "(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;ILandroidx/compose/ui/unit/Density;Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/runtime/CompositionLocalMap;)V", "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "f", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "NoOpUpdate", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidView_androidKt {

    /* JADX INFO: renamed from: a */
    private static final Function1 f30742a = new Function1<View, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$NoOpUpdate$1
        /* JADX INFO: renamed from: b */
        public final void m23783b(View view) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m23783b((View) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: a */
    public static final void m23769a(final Function1 function1, Modifier modifier, Function1 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1783766393);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function1) ? 4 : 2) | i3;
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
            i5 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i7 != 0) {
                function2 = f30742a;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1783766393, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:107)");
            }
            m23770b(function1, modifier, null, f30742a, function2, composerMo14944y, (i5 & 14) | 3072 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 << 6) & 57344), 4);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final Function1 function3 = function2;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m23776b(Composer composer2, int i8) {
                    AndroidView_androidKt.m23769a(function1, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m23776b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x0108  */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c  */
    /* JADX WARN: Code duplicated, block: B:86:0x014d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0161  */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x0192  */
    /* JADX WARN: Code duplicated, block: B:99:0x019d  */
    /* JADX INFO: renamed from: b */
    public static final void m23770b(final Function1 function1, Modifier modifier, Function1 function2, Function1 function3, Function1 function4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Function1 function5;
        int i7;
        int i8;
        Function1 function6;
        int i9;
        int i10;
        Function1 function7;
        int i11;
        Modifier modifier3;
        int iM14891a;
        Modifier modifierM16934e;
        Density density;
        LayoutDirection layoutDirection;
        CompositionLocalMap compositionLocalMapMo14923d;
        LifecycleOwner lifecycleOwner;
        SavedStateRegistryOwner savedStateRegistryOwner;
        Function0 function0M23772d;
        Function0 function0M23772d2;
        final Function1 function8;
        final Function1 function9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-180024211);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function1) ? 4 : 2) | i3;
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
                    function5 = function2;
                    if (composerMo14944y.mo14911N(function5)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        function6 = function3;
                        if (composerMo14944y.mo14911N(function6)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            function7 = function4;
                            if (composerMo14944y.mo14911N(function7)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 != 0) {
                                function6 = f30742a;
                            }
                            if (i10 != 0) {
                                function7 = f30742a;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                            }
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                            compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                            savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                            if (function5 != null) {
                                composerMo14944y.mo14936q(607871394);
                                function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                                if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                    ComposablesKt.m14893c();
                                }
                                composerMo14944y.mo14928i();
                                if (composerMo14944y.mo14943x()) {
                                    composerMo14944y.mo14915R(function0M23772d2);
                                } else {
                                    composerMo14944y.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composerMo14944y);
                                m23775g(composerM15873a, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                                Updater.m15877e(composerM15873a, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                    /* JADX INFO: renamed from: b */
                                    public final void m23777b(LayoutNode layoutNode, Function1 function10) {
                                        AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function10);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m23777b((LayoutNode) obj, (Function1) obj2);
                                        return Unit.f175455a;
                                    }
                                });
                                Updater.m15877e(composerM15873a, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                    /* JADX INFO: renamed from: b */
                                    public final void m23778b(LayoutNode layoutNode, Function1 function10) {
                                        AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function10);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m23778b((LayoutNode) obj, (Function1) obj2);
                                        return Unit.f175455a;
                                    }
                                });
                                Updater.m15877e(composerM15873a, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                    /* JADX INFO: renamed from: b */
                                    public final void m23779b(LayoutNode layoutNode, Function1 function10) {
                                        AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function10);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m23779b((LayoutNode) obj, (Function1) obj2);
                                        return Unit.f175455a;
                                    }
                                });
                                composerMo14944y.mo14926g();
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(608726777);
                                function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                                if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                    ComposablesKt.m14893c();
                                }
                                composerMo14944y.mo14899B();
                                if (composerMo14944y.mo14943x()) {
                                    composerMo14944y.mo14915R(function0M23772d);
                                } else {
                                    composerMo14944y.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
                                m23775g(composerM15873a2, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                                Updater.m15877e(composerM15873a2, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                    /* JADX INFO: renamed from: b */
                                    public final void m23780b(LayoutNode layoutNode, Function1 function10) {
                                        AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function10);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m23780b((LayoutNode) obj, (Function1) obj2);
                                        return Unit.f175455a;
                                    }
                                });
                                Updater.m15877e(composerM15873a2, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                    /* JADX INFO: renamed from: b */
                                    public final void m23781b(LayoutNode layoutNode, Function1 function10) {
                                        AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function10);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m23781b((LayoutNode) obj, (Function1) obj2);
                                        return Unit.f175455a;
                                    }
                                });
                                composerMo14944y.mo14926g();
                                composerMo14944y.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                        }
                        function8 = function5;
                        function9 = function7;
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final Function1 function10 = function6;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23782b(Composer composer2, int i13) {
                                    AndroidView_androidKt.m23770b(function1, modifier4, function8, function10, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    function7 = function4;
                    if ((i5 & 9363) == 9362) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a3, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a3, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a3, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a3, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a4 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a4, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a4, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a4, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a5 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a5, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a5, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a5, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a5, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a6 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a6, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a6, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a6, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function11) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function11);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final Function1 function11 = function6;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23782b(Composer composer2, int i13) {
                                AndroidView_androidKt.m23770b(function1, modifier5, function8, function11, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                function6 = function3;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function7 = function4;
                        if (composerMo14944y.mo14911N(function7)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 9363) == 9362) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a7 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a7, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a7, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a7, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a7, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a8 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a8, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a8, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a8, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a9 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a9, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a9, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a9, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a9, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a10 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a10, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a10, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a10, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function12) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function12);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final Function1 function12 = function6;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23782b(Composer composer2, int i13) {
                                AndroidView_androidKt.m23770b(function1, modifier6, function8, function12, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function7 = function4;
                if ((i5 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a11 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a11, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a11, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a12 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a12, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a12, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a12, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a13 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a13, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a13, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a13, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a13, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a14 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a14, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a14, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a14, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function13) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function13);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final Function1 function13 = function6;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23782b(Composer composer2, int i13) {
                            AndroidView_androidKt.m23770b(function1, modifier7, function8, function13, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            function5 = function2;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function6 = function3;
                    if (composerMo14944y.mo14911N(function6)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function7 = function4;
                        if (composerMo14944y.mo14911N(function7)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 9363) == 9362) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a15 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a15, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a15, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a15, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a15, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a16 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a16, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a16, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a16, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a17 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a17, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a17, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a17, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a17, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a18 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a18, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a18, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a18, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function14) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function14);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final Function1 function14 = function6;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23782b(Composer composer2, int i13) {
                                AndroidView_androidKt.m23770b(function1, modifier8, function8, function14, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function7 = function4;
                if ((i5 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a19 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a19, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a19, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a19, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a19, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a110 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a110, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a110, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a110, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a111 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a111, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a111, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a111, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a111, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a112 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a112, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a112, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a112, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function15) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function15);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final Function1 function15 = function6;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23782b(Composer composer2, int i13) {
                            AndroidView_androidKt.m23770b(function1, modifier9, function8, function15, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function6 = function3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function7 = function4;
                    if (composerMo14944y.mo14911N(function7)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i5 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a113 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a113, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a113, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a113, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a113, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a114 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a114, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a114, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a114, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a115 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a115, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a115, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a115, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a115, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a116 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a116, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a116, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a116, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function16) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function16);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final Function1 function16 = function6;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23782b(Composer composer2, int i13) {
                            AndroidView_androidKt.m23770b(function1, modifier10, function8, function16, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function7 = function4;
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a117 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a117, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a117, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a117, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a117, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a118 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a118, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a118, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a118, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a119 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a119, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a119, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a119, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a119, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a1110 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a1110, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a1110, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a1110, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function17) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function17);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final Function1 function17 = function6;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23782b(Composer composer2, int i13) {
                        AndroidView_androidKt.m23770b(function1, modifier11, function8, function17, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23782b((Composer) obj, ((Number) obj2).intValue());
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
                function5 = function2;
                if (composerMo14944y.mo14911N(function5)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function6 = function3;
                    if (composerMo14944y.mo14911N(function6)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        function7 = function4;
                        if (composerMo14944y.mo14911N(function7)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 9363) == 9362) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a1111 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a1111, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a1111, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a1111, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a1111, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a1112 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a1112, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a1112, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a1112, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 != 0) {
                            function6 = f30742a;
                        }
                        if (i10 != 0) {
                            function7 = f30742a;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                        density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                        compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                        savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                        if (function5 != null) {
                            composerMo14944y.mo14936q(607871394);
                            function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d2);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a1113 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a1113, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a1113, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                /* JADX INFO: renamed from: b */
                                public final void m23777b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23777b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a1113, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                /* JADX INFO: renamed from: b */
                                public final void m23778b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23778b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a1113, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                /* JADX INFO: renamed from: b */
                                public final void m23779b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23779b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(608726777);
                            function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                            if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14899B();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M23772d);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            Composer composerM15873a1114 = Updater.m15873a(composerMo14944y);
                            m23775g(composerM15873a1114, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                            Updater.m15877e(composerM15873a1114, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                /* JADX INFO: renamed from: b */
                                public final void m23780b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23780b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            Updater.m15877e(composerM15873a1114, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                /* JADX INFO: renamed from: b */
                                public final void m23781b(LayoutNode layoutNode, Function1 function18) {
                                    AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function18);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23781b((LayoutNode) obj, (Function1) obj2);
                                    return Unit.f175455a;
                                }
                            });
                            composerMo14944y.mo14926g();
                            composerMo14944y.mo14933n();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final Function1 function18 = function6;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23782b(Composer composer2, int i13) {
                                AndroidView_androidKt.m23770b(function1, modifier12, function8, function18, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function7 = function4;
                if ((i5 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a1115 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a1115, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a1115, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1115, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1115, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a1116 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a1116, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a1116, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1116, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a1117 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a1117, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a1117, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1117, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1117, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a1118 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a1118, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a1118, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1118, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function19) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function19);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final Function1 function19 = function6;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23782b(Composer composer2, int i13) {
                            AndroidView_androidKt.m23770b(function1, modifier13, function8, function19, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function6 = function3;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function7 = function4;
                    if (composerMo14944y.mo14911N(function7)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i5 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a1119 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a1119, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a1119, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1119, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a1119, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a11110 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a11110, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a11110, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11110, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a11111 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a11111, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a11111, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11111, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11111, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a11112 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a11112, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a11112, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11112, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function110) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function110);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final Function1 function110 = function6;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23782b(Composer composer2, int i13) {
                            AndroidView_androidKt.m23770b(function1, modifier14, function8, function110, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function7 = function4;
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a11113 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a11113, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a11113, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a11113, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a11113, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a11114 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a11114, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a11114, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a11114, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a11115 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a11115, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a11115, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a11115, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a11115, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a11116 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a11116, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a11116, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a11116, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function111) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function111);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final Function1 function111 = function6;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23782b(Composer composer2, int i13) {
                        AndroidView_androidKt.m23770b(function1, modifier15, function8, function111, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23782b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        function5 = function2;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                function6 = function3;
                if (composerMo14944y.mo14911N(function6)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    function7 = function4;
                    if (composerMo14944y.mo14911N(function7)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i5 & 9363) == 9362) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a11117 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a11117, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a11117, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11117, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11117, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a11118 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a11118, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a11118, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11118, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 != 0) {
                        function6 = f30742a;
                    }
                    if (i10 != 0) {
                        function7 = f30742a;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                    savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                    if (function5 != null) {
                        composerMo14944y.mo14936q(607871394);
                        function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a11119 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a11119, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a11119, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            /* JADX INFO: renamed from: b */
                            public final void m23777b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23777b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11119, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            /* JADX INFO: renamed from: b */
                            public final void m23778b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23778b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a11119, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            /* JADX INFO: renamed from: b */
                            public final void m23779b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23779b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(608726777);
                        function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                        if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14899B();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M23772d);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        Composer composerM15873a111110 = Updater.m15873a(composerMo14944y);
                        m23775g(composerM15873a111110, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                        Updater.m15877e(composerM15873a111110, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            /* JADX INFO: renamed from: b */
                            public final void m23780b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23780b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        Updater.m15877e(composerM15873a111110, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            /* JADX INFO: renamed from: b */
                            public final void m23781b(LayoutNode layoutNode, Function1 function112) {
                                AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function112);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23781b((LayoutNode) obj, (Function1) obj2);
                                return Unit.f175455a;
                            }
                        });
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final Function1 function112 = function6;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23782b(Composer composer2, int i13) {
                            AndroidView_androidKt.m23770b(function1, modifier16, function8, function112, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function7 = function4;
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111111 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111111, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111111, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111111, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111111, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111112 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111112, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111112, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111112, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111113 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111113, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111113, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111113, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111113, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111114 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111114, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111114, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111114, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function113) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function113);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final Function1 function113 = function6;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23782b(Composer composer2, int i13) {
                        AndroidView_androidKt.m23770b(function1, modifier17, function8, function113, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23782b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function6 = function3;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                function7 = function4;
                if (composerMo14944y.mo14911N(function7)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((i5 & 9363) == 9362) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111115 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111115, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111115, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111115, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111115, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111116 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111116, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111116, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111116, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 != 0) {
                    function6 = f30742a;
                }
                if (i10 != 0) {
                    function7 = f30742a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
                savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
                if (function5 != null) {
                    composerMo14944y.mo14936q(607871394);
                    function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111117 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111117, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111117, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        /* JADX INFO: renamed from: b */
                        public final void m23777b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23777b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111117, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        /* JADX INFO: renamed from: b */
                        public final void m23778b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23778b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111117, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        /* JADX INFO: renamed from: b */
                        public final void m23779b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23779b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(608726777);
                    function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                    if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14899B();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M23772d);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    Composer composerM15873a111118 = Updater.m15873a(composerMo14944y);
                    m23775g(composerM15873a111118, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                    Updater.m15877e(composerM15873a111118, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        /* JADX INFO: renamed from: b */
                        public final void m23780b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23780b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    Updater.m15877e(composerM15873a111118, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        /* JADX INFO: renamed from: b */
                        public final void m23781b(LayoutNode layoutNode, Function1 function114) {
                            AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function114);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23781b((LayoutNode) obj, (Function1) obj2);
                            return Unit.f175455a;
                        }
                    });
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final Function1 function114 = function6;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23782b(Composer composer2, int i13) {
                        AndroidView_androidKt.m23770b(function1, modifier18, function8, function114, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23782b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        function7 = function4;
        if ((i5 & 9363) == 9362) {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                function5 = null;
            }
            if (i8 != 0) {
                function6 = f30742a;
            }
            if (i10 != 0) {
                function7 = f30742a;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
            }
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
            savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
            if (function5 != null) {
                composerMo14944y.mo14936q(607871394);
                function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M23772d2);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a111119 = Updater.m15873a(composerMo14944y);
                m23775g(composerM15873a111119, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                Updater.m15877e(composerM15873a111119, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    /* JADX INFO: renamed from: b */
                    public final void m23777b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23777b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                Updater.m15877e(composerM15873a111119, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    /* JADX INFO: renamed from: b */
                    public final void m23778b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23778b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                Updater.m15877e(composerM15873a111119, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    /* JADX INFO: renamed from: b */
                    public final void m23779b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23779b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(608726777);
                function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14899B();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M23772d);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a1111110 = Updater.m15873a(composerMo14944y);
                m23775g(composerM15873a1111110, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                Updater.m15877e(composerM15873a1111110, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                    /* JADX INFO: renamed from: b */
                    public final void m23780b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23780b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                Updater.m15877e(composerM15873a1111110, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                    /* JADX INFO: renamed from: b */
                    public final void m23781b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23781b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i12 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                function5 = null;
            }
            if (i8 != 0) {
                function6 = f30742a;
            }
            if (i10 != 0) {
                function7 = f30742a;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-180024211, i5, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
            }
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, FocusGroupNode_androidKt.m23794e(modifier3));
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            lifecycleOwner = (LifecycleOwner) composerMo14944y.mo14900C(LocalLifecycleOwnerKt.m31547a());
            savedStateRegistryOwner = (SavedStateRegistryOwner) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21079j());
            if (function5 != null) {
                composerMo14944y.mo14936q(607871394);
                function0M23772d2 = m23772d(function1, composerMo14944y, i5 & 14);
                if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M23772d2);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a1111111 = Updater.m15873a(composerMo14944y);
                m23775g(composerM15873a1111111, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                Updater.m15877e(composerM15873a1111111, function5, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    /* JADX INFO: renamed from: b */
                    public final void m23777b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setResetBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23777b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                Updater.m15877e(composerM15873a1111111, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    /* JADX INFO: renamed from: b */
                    public final void m23778b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23778b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                Updater.m15877e(composerM15873a1111111, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    /* JADX INFO: renamed from: b */
                    public final void m23779b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23779b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(608726777);
                function0M23772d = m23772d(function1, composerMo14944y, i5 & 14);
                if (!(composerMo14944y.mo14945z() instanceof UiApplier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14899B();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M23772d);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a1111112 = Updater.m15873a(composerMo14944y);
                m23775g(composerM15873a1111112, modifierM16934e, iM14891a, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, compositionLocalMapMo14923d);
                Updater.m15877e(composerM15873a1111112, function7, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                    /* JADX INFO: renamed from: b */
                    public final void m23780b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setUpdateBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23780b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                Updater.m15877e(composerM15873a1111112, function6, new Function2<LayoutNode, Function1<View, ? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                    /* JADX INFO: renamed from: b */
                    public final void m23781b(LayoutNode layoutNode, Function1 function115) {
                        AndroidView_androidKt.m23774f(layoutNode).setReleaseBlock(function115);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23781b((LayoutNode) obj, (Function1) obj2);
                        return Unit.f175455a;
                    }
                });
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        function8 = function5;
        function9 = function7;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final Function1 function115 = function6;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m23782b(Composer composer2, int i13) {
                    AndroidView_androidKt.m23770b(function1, modifier19, function8, function115, function9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m23782b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    private static final Function0 m23772d(final Function1 function1, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2030558801, i3, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:266)");
        }
        final int iM14891a = ComposablesKt.m14891a(composer, 0);
        final Context context = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
        final CompositionContext compositionContextM14894d = ComposablesKt.m14894d(composer, 0);
        final SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) composer.mo14900C(SaveableStateRegistryKt.m16588d());
        final View view = (View) composer.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
        boolean zMo14911N = composer.mo14911N(context) | ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(function1)) || (i3 & 6) == 4) | composer.mo14911N(compositionContextM14894d) | composer.mo14911N(saveableStateRegistry) | composer.mo14940u(iM14891a) | composer.mo14911N(view);
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$createAndroidViewNodeFactory$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final LayoutNode invoke() {
                    Context context2 = context;
                    Function1 function2 = function1;
                    CompositionContext compositionContext = compositionContextM14894d;
                    SaveableStateRegistry saveableStateRegistry2 = saveableStateRegistry;
                    int i4 = iM14891a;
                    KeyEvent.Callback callback = view;
                    Intrinsics.m151742h(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
                    return new ViewFactoryHolder(context2, function2, compositionContext, saveableStateRegistry2, i4, (Owner) callback).getLayoutNode();
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Function0 function0 = (Function0) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return function0;
    }

    /* JADX INFO: renamed from: e */
    public static final Function1 m23773e() {
        return f30742a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final ViewFactoryHolder m23774f(LayoutNode layoutNode) {
        AndroidViewHolder interopViewFactoryHolder = layoutNode.getInteropViewFactoryHolder();
        if (interopViewFactoryHolder != null) {
            return (ViewFactoryHolder) interopViewFactoryHolder;
        }
        InlineClassHelperKt.m19570c("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: g */
    private static final void m23775g(Composer composer, Modifier modifier, int i3, Density density, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, LayoutDirection layoutDirection, CompositionLocalMap compositionLocalMap) {
        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
        Updater.m15877e(composer, compositionLocalMap, companion.m19973e());
        Updater.m15877e(composer, modifier, new Function2<LayoutNode, Modifier, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$1
            /* JADX INFO: renamed from: b */
            public final void m23785b(LayoutNode layoutNode, Modifier modifier2) {
                AndroidView_androidKt.m23774f(layoutNode).setModifier(modifier2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m23785b((LayoutNode) obj, (Modifier) obj2);
                return Unit.f175455a;
            }
        });
        Updater.m15877e(composer, density, new Function2<LayoutNode, Density, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$2
            /* JADX INFO: renamed from: b */
            public final void m23786b(LayoutNode layoutNode, Density density2) {
                AndroidView_androidKt.m23774f(layoutNode).setDensity(density2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m23786b((LayoutNode) obj, (Density) obj2);
                return Unit.f175455a;
            }
        });
        Updater.m15877e(composer, lifecycleOwner, new Function2<LayoutNode, LifecycleOwner, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$3
            /* JADX INFO: renamed from: b */
            public final void m23787b(LayoutNode layoutNode, LifecycleOwner lifecycleOwner2) {
                AndroidView_androidKt.m23774f(layoutNode).setLifecycleOwner(lifecycleOwner2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m23787b((LayoutNode) obj, (LifecycleOwner) obj2);
                return Unit.f175455a;
            }
        });
        Updater.m15877e(composer, savedStateRegistryOwner, new Function2<LayoutNode, SavedStateRegistryOwner, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$4
            /* JADX INFO: renamed from: b */
            public final void m23788b(LayoutNode layoutNode, SavedStateRegistryOwner savedStateRegistryOwner2) {
                AndroidView_androidKt.m23774f(layoutNode).setSavedStateRegistryOwner(savedStateRegistryOwner2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m23788b((LayoutNode) obj, (SavedStateRegistryOwner) obj2);
                return Unit.f175455a;
            }
        });
        Updater.m15877e(composer, layoutDirection, new Function2<LayoutNode, LayoutDirection, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$5

            /* JADX INFO: loaded from: classes10.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f30772a;

                static {
                    int[] iArr = new int[LayoutDirection.values().length];
                    try {
                        iArr[LayoutDirection.Ltr.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LayoutDirection.Rtl.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f30772a = iArr;
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m23789b(LayoutNode layoutNode, LayoutDirection layoutDirection2) {
                ViewFactoryHolder viewFactoryHolderM23774f = AndroidView_androidKt.m23774f(layoutNode);
                int i4 = WhenMappings.f30772a[layoutDirection2.ordinal()];
                int i5 = 1;
                if (i4 == 1) {
                    i5 = 0;
                } else if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                viewFactoryHolderM23774f.setLayoutDirection(i5);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m23789b((LayoutNode) obj, (LayoutDirection) obj2);
                return Unit.f175455a;
            }
        });
        Function2 function2M19970b = companion.m19970b();
        if (composer.mo14943x() || !Intrinsics.m151739e(composer.mo14909L(), Integer.valueOf(i3))) {
            composer.mo14902E(Integer.valueOf(i3));
            composer.mo14922c(Integer.valueOf(i3), function2M19970b);
        }
    }
}
