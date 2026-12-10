package com.kursx.smartbook.onboarding.view;

import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.AbstractC0722c;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxDefaults;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.entities.CheckableItem;
import com.kursx.smartbook.onboarding.OnboardingStore;
import com.kursx.smartbook.p225ui.ButtonsKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.DropDownKt;
import com.kursx.smartbook.p225ui.HorizontalPageIndicatorKt;
import com.kursx.smartbook.p225ui.LinesKt;
import com.kursx.smartbook.p225ui.PageIndicatorState;
import com.kursx.smartbook.p225ui.PageModeKt;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.LanguageString;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u009d\u0001\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aA\u0010\u0018\u001a\u00020\u0005*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001d\u001a\u00020\u0005*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aS\u0010\"\u001a\u00020\u0005*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u001f2\u0006\u0010!\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\nH\u0003¢\u0006\u0004\b\"\u0010#\u001a!\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b%\u0010&\u001ai\u00101\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020)2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\nH\u0003¢\u0006\u0004\b1\u00102¨\u00066²\u0006\u000e\u00103\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\f\u00105\u001a\u0002048\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/onboarding/OnboardingStore$State;", "state", "Lcom/kursx/smartbook/strings/LanguageString;", "languageString", "Lkotlin/Function0;", "", "onClickContinue", "onClickSkip", "onClickAdd", "onClickLanguage", "Lkotlin/Function1;", "", "onCheckChanged", "onClickPage", "", "onPageModeChanged", "Landroidx/compose/ui/Modifier;", "modifier", "w", "(Lcom/kursx/smartbook/onboarding/OnboardingStore$State;Lcom/kursx/smartbook/strings/LanguageString;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/RowScope;", "Lcom/kursx/smartbook/entities/CheckableItem;", "item", "onCheckedChange", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/layout/RowScope;Lcom/kursx/smartbook/strings/LanguageString;Lcom/kursx/smartbook/entities/CheckableItem;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/ColumnScope;", "", "language", "s", "(Landroidx/compose/foundation/layout/ColumnScope;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "", "languages", "error", "y", "(Landroidx/compose/foundation/layout/ColumnScope;Lcom/kursx/smartbook/strings/LanguageString;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "text", "B", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "currentPage", "pageCount", "Landroidx/compose/ui/graphics/Color;", "activeColor", "maxNumberOfIndicators", "inactiveColor", "Landroidx/compose/ui/unit/Dp;", "indicatorSize", "spacing", "onClick", "m", "(IILandroidx/compose/ui/Modifier;JIJFFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "finalValue", "", "animatedSelectedPage", "onboarding_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OnboardingScreenContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Unit m104612A(ColumnScope columnScope, LanguageString languageString, List list, boolean z2, Function0 function0, Function1 function1, int i3, Composer composer, int i4) {
        m104643y(columnScope, languageString, list, z2, function0, function1, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: B */
    public static final void m104613B(final String str, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        int i6;
        Modifier modifier3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-353290978);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i5;
            if ((i6 & 19) == 18 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-353290978, i6, -1, "com.kursx.smartbook.onboarding.view.Title (OnboardingScreenContent.kt:318)");
                }
                Modifier modifier4 = modifier3;
                composer2 = composerMo14944y;
                TextKt.m13179c(str, PaddingKt.m5393k(modifier3, C1840Dp.m23553h(16), 0.0f, 2, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22887f(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i6 & 14) | 199680, 0, 131024);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
            } else {
                composerMo14944y.mo14930k();
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104614C(str, modifier2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i5;
        if ((i6 & 19) == 18) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-353290978, i6, -1, "com.kursx.smartbook.onboarding.view.Title (OnboardingScreenContent.kt:318)");
            }
            Modifier modifier5 = modifier3;
            composer2 = composerMo14944y;
            TextKt.m13179c(str, PaddingKt.m5393k(modifier3, C1840Dp.m23553h(16), 0.0f, 2, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22887f(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i6 & 14) | 199680, 0, 131024);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier5;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-353290978, i6, -1, "com.kursx.smartbook.onboarding.view.Title (OnboardingScreenContent.kt:318)");
            }
            Modifier modifier6 = modifier3;
            composer2 = composerMo14944y;
            TextKt.m13179c(str, PaddingKt.m5393k(modifier3, C1840Dp.m23553h(16), 0.0f, 2, null), ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22887f(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i6 & 14) | 199680, 0, 131024);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier6;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenContentKt.m104614C(str, modifier2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Unit m104614C(String str, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m104613B(str, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128  */
    /* JADX WARN: Code duplicated, block: B:73:0x0134  */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:77:0x0157  */
    /* JADX WARN: Code duplicated, block: B:79:0x0165  */
    /* JADX WARN: Code duplicated, block: B:82:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0218  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public static final void m104629k(final RowScope rowScope, final LanguageString languageString, final CheckableItem checkableItem, final Function1 function1, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        Modifier modifier3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(448737895);
        if ((i4 & Integer.MIN_VALUE) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(rowScope) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 1) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(languageString) ? 32 : 16;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14911N(checkableItem) ? 256 : 128;
            }
            if ((i4 & 4) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i6 = C13781a.f101803n;
                    } else {
                        i6 = 1024;
                    }
                    i5 |= i6;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    if ((i3 & 24576) == 0) {
                        modifier2 = modifier;
                        if (composerMo14944y.mo14935p(modifier2)) {
                            i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i8 = Segment.SIZE;
                        }
                        i5 |= i8;
                    }
                    if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                        }
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Modifier modifierM5683a = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        composer2 = composerMo14944y;
                        CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                        SpacersKt.m111131c(8, composer2, 6);
                        TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier4 = modifier2;
                        composer2 = composerMo14944y;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                modifier2 = modifier;
                if ((i5 & 9363) == 9362) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                    }
                    Alignment.Vertical verticalM16917i2 = Alignment.INSTANCE.m16917i();
                    Modifier modifierM5683a2 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i2, composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a2);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b2, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                    function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                    composer2 = composerMo14944y;
                    CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                    SpacersKt.m111131c(8, composer2, 6);
                    TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                    }
                    Alignment.Vertical verticalM16917i3 = Alignment.INSTANCE.m16917i();
                    Modifier modifierM5683a3 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                    MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i3, composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a3);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                    function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
                    composer2 = composerMo14944y;
                    CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                    SpacersKt.m111131c(8, composer2, 6);
                    TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            i7 = i4 & 8;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) == 9362) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                    }
                    Alignment.Vertical verticalM16917i4 = Alignment.INSTANCE.m16917i();
                    Modifier modifierM5683a4 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                    MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i4, composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a4);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b4, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                    function2M19970b = companion4.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.f7721a;
                    composer2 = composerMo14944y;
                    CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                    SpacersKt.m111131c(8, composer2, 6);
                    TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                    }
                    Alignment.Vertical verticalM16917i5 = Alignment.INSTANCE.m16917i();
                    Modifier modifierM5683a5 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                    MeasurePolicy measurePolicyM5432b5 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i5, composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a5);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b5, companion5.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                    function2M19970b = companion5.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.f7721a;
                    composer2 = composerMo14944y;
                    CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                    SpacersKt.m111131c(8, composer2, 6);
                    TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            modifier2 = modifier;
            if ((i5 & 9363) == 9362) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                }
                Alignment.Vertical verticalM16917i6 = Alignment.INSTANCE.m16917i();
                Modifier modifierM5683a6 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5432b6 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i6, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a6);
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b6, companion6.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                function2M19970b = companion6.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.f7721a;
                composer2 = composerMo14944y;
                CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                SpacersKt.m111131c(8, composer2, 6);
                TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                }
                Alignment.Vertical verticalM16917i7 = Alignment.INSTANCE.m16917i();
                Modifier modifierM5683a7 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5432b7 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i7, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a7);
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b7, companion7.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                function2M19970b = companion7.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.f7721a;
                composer2 = composerMo14944y;
                CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                SpacersKt.m111131c(8, composer2, 6);
                TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        if ((i4 & 4) != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            i7 = i4 & 8;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i5 & 9363) == 9362) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                    }
                    Alignment.Vertical verticalM16917i8 = Alignment.INSTANCE.m16917i();
                    Modifier modifierM5683a8 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                    MeasurePolicy measurePolicyM5432b8 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i8, composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a8);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b8, companion8.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
                    function2M19970b = companion8.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
                    RowScopeInstance rowScopeInstance8 = RowScopeInstance.f7721a;
                    composer2 = composerMo14944y;
                    CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                    SpacersKt.m111131c(8, composer2, 6);
                    TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                    }
                    Alignment.Vertical verticalM16917i9 = Alignment.INSTANCE.m16917i();
                    Modifier modifierM5683a9 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                    MeasurePolicy measurePolicyM5432b9 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i9, composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a9);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b9, companion9.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                    function2M19970b = companion9.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                    RowScopeInstance rowScopeInstance9 = RowScopeInstance.f7721a;
                    composer2 = composerMo14944y;
                    CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                    SpacersKt.m111131c(8, composer2, 6);
                    TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            modifier2 = modifier;
            if ((i5 & 9363) == 9362) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                }
                Alignment.Vertical verticalM16917i10 = Alignment.INSTANCE.m16917i();
                Modifier modifierM5683a10 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5432b10 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i10, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a10);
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b10, companion10.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                function2M19970b = companion10.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                RowScopeInstance rowScopeInstance10 = RowScopeInstance.f7721a;
                composer2 = composerMo14944y;
                CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                SpacersKt.m111131c(8, composer2, 6);
                TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                }
                Alignment.Vertical verticalM16917i11 = Alignment.INSTANCE.m16917i();
                Modifier modifierM5683a11 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5432b11 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i11, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a11);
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b11, companion11.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                function2M19970b = companion11.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                RowScopeInstance rowScopeInstance11 = RowScopeInstance.f7721a;
                composer2 = composerMo14944y;
                CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                SpacersKt.m111131c(8, composer2, 6);
                TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i7 = i4 & 8;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                }
                Alignment.Vertical verticalM16917i12 = Alignment.INSTANCE.m16917i();
                Modifier modifierM5683a12 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5432b12 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i12, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a12);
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b12, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                RowScopeInstance rowScopeInstance12 = RowScopeInstance.f7721a;
                composer2 = composerMo14944y;
                CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                SpacersKt.m111131c(8, composer2, 6);
                TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
                }
                Alignment.Vertical verticalM16917i13 = Alignment.INSTANCE.m16917i();
                Modifier modifierM5683a13 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5432b13 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i13, composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a13);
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b13, companion13.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                function2M19970b = companion13.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                RowScopeInstance rowScopeInstance13 = RowScopeInstance.f7721a;
                composer2 = composerMo14944y;
                CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
                SpacersKt.m111131c(8, composer2, 6);
                TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((i5 & 9363) == 9362) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
            }
            Alignment.Vertical verticalM16917i14 = Alignment.INSTANCE.m16917i();
            Modifier modifierM5683a14 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyM5432b14 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i14, composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a14);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b14, companion14.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
            function2M19970b = companion14.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
            RowScopeInstance rowScopeInstance14 = RowScopeInstance.f7721a;
            composer2 = composerMo14944y;
            CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
            SpacersKt.m111131c(8, composer2, 6);
            TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(448737895, i5, -1, "com.kursx.smartbook.onboarding.view.CheckableItem (OnboardingScreenContent.kt:158)");
            }
            Alignment.Vertical verticalM16917i15 = Alignment.INSTANCE.m16917i();
            Modifier modifierM5683a15 = AbstractC0724e.m5683a(rowScope, PaddingKt.m5392j(ToggleableKt.m6846d(modifier3, checkableItem.getChecked(), false, Role.m21687h(Role.INSTANCE.m21695b()), function1, 2, null), C1840Dp.m23553h(12), C1840Dp.m23553h(8)), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyM5432b15 = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i15, composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a15);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b15, companion15.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
            function2M19970b = companion15.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
            RowScopeInstance rowScopeInstance15 = RowScopeInstance.f7721a;
            composer2 = composerMo14944y;
            CheckboxKt.m11040a(checkableItem.getChecked(), null, null, false, CheckboxDefaults.f16555a.m11038b(((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, composer2, CheckboxDefaults.f16556b << 18, 62), null, composer2, 48, 44);
            SpacersKt.m111131c(8, composer2, 6);
            TextKt.m13179c(languageString.mo104507a(checkableItem.getValue()), null, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composer2, 199680, 6, 130002);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenContentKt.m104630l(rowScope, languageString, checkableItem, function1, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m104630l(RowScope rowScope, LanguageString languageString, CheckableItem checkableItem, Function1 function1, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m104629k(rowScope, languageString, checkableItem, function1, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010e  */
    /* JADX WARN: Code duplicated, block: B:104:0x011e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0128  */
    /* JADX WARN: Code duplicated, block: B:114:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0141  */
    /* JADX WARN: Code duplicated, block: B:116:0x0144  */
    /* JADX WARN: Code duplicated, block: B:118:0x0148  */
    /* JADX WARN: Code duplicated, block: B:119:0x014b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0150  */
    /* JADX WARN: Code duplicated, block: B:123:0x016a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0176  */
    /* JADX WARN: Code duplicated, block: B:129:0x0191  */
    /* JADX WARN: Code duplicated, block: B:132:0x01af  */
    /* JADX WARN: Code duplicated, block: B:135:0x020e  */
    /* JADX WARN: Code duplicated, block: B:139:0x021c  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX INFO: renamed from: m */
    private static final void m104631m(final int i3, final int i4, Modifier modifier, final long j3, int i5, long j4, final float f3, final float f4, final Function1 function1, Composer composer, final int i6, final int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        long j5;
        int i13;
        int i14;
        int i15;
        Modifier modifier2;
        int i16;
        int i17;
        int i18;
        long jM17826l;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableIntState mutableIntState;
        Object objMo14909L2;
        final Modifier modifier3;
        final int i19;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i20;
        Composer composerMo14944y = composer.mo14944y(-186615534);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerMo14944y.mo14940u(i3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerMo14944y.mo14940u(i4) ? 32 : 16;
        }
        int i21 = i7 & 4;
        if (i21 == 0) {
            if ((i6 & 384) == 0) {
                i8 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            i10 = i7 & 16;
            if (i10 != 0) {
                if ((i6 & 24576) == 0) {
                    i11 = i5;
                    if (composerMo14944y.mo14940u(i11)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    j5 = j4;
                    if ((i7 & 32) == 0 || !composerMo14944y.mo14941v(j5)) {
                        i20 = 65536;
                    } else {
                        i20 = 131072;
                    }
                    i8 |= i20;
                } else {
                    j5 = j4;
                }
                if ((i7 & 64) != 0) {
                    if ((i6 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i8 |= i13;
                    }
                    if ((i7 & 128) != 0) {
                        if ((i6 & 12582912) == 0) {
                            if (composerMo14944y.mo14939t(f4)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i8 |= i14;
                        }
                        if ((i7 & 256) != 0) {
                            if ((i6 & 100663296) == 0) {
                                if (composerMo14944y.mo14911N(function1)) {
                                    i15 = 67108864;
                                } else {
                                    i15 = 33554432;
                                }
                                i8 |= i15;
                            }
                            if ((i8 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14912O();
                                if ((i6 & 1) != 0 || composerMo14944y.mo14931l()) {
                                    if (i21 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    } else {
                                        modifier2 = modifier;
                                    }
                                    if (i10 != 0) {
                                        i16 = 10;
                                    } else {
                                        i16 = i11;
                                    }
                                    if ((i7 & 32) != 0) {
                                        i18 = i8 & (-458753);
                                        i17 = i16;
                                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                    } else {
                                        i17 = i16;
                                    }
                                    composerMo14944y.mo14903F();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                                    }
                                    composerMo14944y.mo14936q(87199760);
                                    objMo14909L = composerMo14944y.mo14909L();
                                    companion = Composer.INSTANCE;
                                    if (objMo14909L == companion.m14946a()) {
                                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                        composerMo14944y.mo14902E(objMo14909L);
                                    }
                                    mutableIntState = (MutableIntState) objMo14909L;
                                    composerMo14944y.mo14933n();
                                    float f5 = i3;
                                    composerMo14944y.mo14936q(87203596);
                                    objMo14909L2 = composerMo14944y.mo14909L();
                                    if (objMo14909L2 == companion.m14946a()) {
                                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                            }
                                        };
                                        composerMo14944y.mo14902E(objMo14909L2);
                                    }
                                    composerMo14944y.mo14933n();
                                    final State stateM3212d = AnimateAsStateKt.m3212d(f5, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                                    int i22 = i18 >> 3;
                                    int i23 = i18 >> 6;
                                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                        /* JADX INFO: renamed from: a, reason: from getter */
                                        public int getF112130c() {
                                            return i4;
                                        }

                                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                        /* JADX INFO: renamed from: b */
                                        public float mo104646b() {
                                            return OnboardingScreenContentKt.m104635q(stateM3212d) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                        }

                                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                        /* JADX INFO: renamed from: c */
                                        public int mo104647c() {
                                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                                        }
                                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i22 & 3670016) | (i22 & 1008) | (i23 & 7168) | (i23 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                    modifier3 = modifier2;
                                    i19 = i17;
                                    j6 = jM17826l;
                                } else {
                                    composerMo14944y.mo14930k();
                                    if ((i7 & 32) != 0) {
                                        i8 &= -458753;
                                    }
                                    modifier2 = modifier;
                                    i17 = i11;
                                }
                                jM17826l = j5;
                                i18 = i8;
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                                }
                                composerMo14944y.mo14936q(87199760);
                                objMo14909L = composerMo14944y.mo14909L();
                                companion = Composer.INSTANCE;
                                if (objMo14909L == companion.m14946a()) {
                                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                mutableIntState = (MutableIntState) objMo14909L;
                                composerMo14944y.mo14933n();
                                float f6 = i3;
                                composerMo14944y.mo14936q(87203596);
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (objMo14909L2 == companion.m14946a()) {
                                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                composerMo14944y.mo14933n();
                                final State stateM3212d2 = AnimateAsStateKt.m3212d(f6, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                                int i24 = i18 >> 3;
                                int i25 = i18 >> 6;
                                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                    /* JADX INFO: renamed from: a, reason: from getter */
                                    public int getF112130c() {
                                        return i4;
                                    }

                                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                    /* JADX INFO: renamed from: b */
                                    public float mo104646b() {
                                        return OnboardingScreenContentKt.m104635q(stateM3212d2) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                    }

                                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                    /* JADX INFO: renamed from: c */
                                    public int mo104647c() {
                                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                                    }
                                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i24 & 3670016) | (i24 & 1008) | (i25 & 7168) | (i25 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                modifier3 = modifier2;
                                i19 = i17;
                                j6 = jM17826l;
                            } else {
                                composerMo14944y.mo14930k();
                                modifier3 = modifier;
                                i19 = i11;
                                j6 = j5;
                            }
                            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i8 |= 100663296;
                        if ((i8 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f7 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d3 = AnimateAsStateKt.m3212d(f7, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i26 = i18 >> 3;
                            int i27 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d3) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i26 & 3670016) | (i26 & 1008) | (i27 & 7168) | (i27 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f8 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d4 = AnimateAsStateKt.m3212d(f8, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i28 = i18 >> 3;
                            int i29 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d4) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i28 & 3670016) | (i28 & 1008) | (i29 & 7168) | (i29 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 12582912;
                    if ((i7 & 256) != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i15 = 67108864;
                            } else {
                                i15 = 33554432;
                            }
                            i8 |= i15;
                        }
                        if ((i8 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f9 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d5 = AnimateAsStateKt.m3212d(f9, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i210 = i18 >> 3;
                            int i211 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d5) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i210 & 3670016) | (i210 & 1008) | (i211 & 7168) | (i211 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f10 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d6 = AnimateAsStateKt.m3212d(f10, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i212 = i18 >> 3;
                            int i213 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d6) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i212 & 3670016) | (i212 & 1008) | (i213 & 7168) | (i213 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f11 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d7 = AnimateAsStateKt.m3212d(f11, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i214 = i18 >> 3;
                        int i215 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d7) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i214 & 3670016) | (i214 & 1008) | (i215 & 7168) | (i215 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f12 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d8 = AnimateAsStateKt.m3212d(f12, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i216 = i18 >> 3;
                        int i217 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d8) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i216 & 3670016) | (i216 & 1008) | (i217 & 7168) | (i217 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 256) != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i15 = 67108864;
                            } else {
                                i15 = 33554432;
                            }
                            i8 |= i15;
                        }
                        if ((i8 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f13 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d9 = AnimateAsStateKt.m3212d(f13, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i218 = i18 >> 3;
                            int i219 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d9) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i218 & 3670016) | (i218 & 1008) | (i219 & 7168) | (i219 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f14 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d10 = AnimateAsStateKt.m3212d(f14, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i2110 = i18 >> 3;
                            int i2111 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d10) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2110 & 3670016) | (i2110 & 1008) | (i2111 & 7168) | (i2111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f15 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d11 = AnimateAsStateKt.m3212d(f15, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2112 = i18 >> 3;
                        int i2113 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d11) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2112 & 3670016) | (i2112 & 1008) | (i2113 & 7168) | (i2113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f16 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d12 = AnimateAsStateKt.m3212d(f16, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2114 = i18 >> 3;
                        int i2115 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d12) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2114 & 3670016) | (i2114 & 1008) | (i2115 & 7168) | (i2115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f17 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d13 = AnimateAsStateKt.m3212d(f17, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2116 = i18 >> 3;
                        int i2117 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d13) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2116 & 3670016) | (i2116 & 1008) | (i2117 & 7168) | (i2117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f18 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d14 = AnimateAsStateKt.m3212d(f18, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2118 = i18 >> 3;
                        int i2119 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d14) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2118 & 3670016) | (i2118 & 1008) | (i2119 & 7168) | (i2119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f19 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d15 = AnimateAsStateKt.m3212d(f19, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i21110 = i18 >> 3;
                    int i21111 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d15) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21110 & 3670016) | (i21110 & 1008) | (i21111 & 7168) | (i21111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f110 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d16 = AnimateAsStateKt.m3212d(f110, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i21112 = i18 >> 3;
                    int i21113 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d16) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21112 & 3670016) | (i21112 & 1008) | (i21113 & 7168) | (i21113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            i11 = i5;
            if ((196608 & i6) == 0) {
                j5 = j4;
                if ((i7 & 32) == 0) {
                    i20 = 65536;
                } else {
                    i20 = 65536;
                }
                i8 |= i20;
            } else {
                j5 = j4;
            }
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 256) != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i15 = 67108864;
                            } else {
                                i15 = 33554432;
                            }
                            i8 |= i15;
                        }
                        if ((i8 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f111 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d17 = AnimateAsStateKt.m3212d(f111, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i21114 = i18 >> 3;
                            int i21115 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d17) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21114 & 3670016) | (i21114 & 1008) | (i21115 & 7168) | (i21115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f112 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d18 = AnimateAsStateKt.m3212d(f112, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i21116 = i18 >> 3;
                            int i21117 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d18) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21116 & 3670016) | (i21116 & 1008) | (i21117 & 7168) | (i21117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f113 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d19 = AnimateAsStateKt.m3212d(f113, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i21118 = i18 >> 3;
                        int i21119 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d19) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21118 & 3670016) | (i21118 & 1008) | (i21119 & 7168) | (i21119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f114 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d110 = AnimateAsStateKt.m3212d(f114, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211110 = i18 >> 3;
                        int i211111 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d110) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211110 & 3670016) | (i211110 & 1008) | (i211111 & 7168) | (i211111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f115 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d111 = AnimateAsStateKt.m3212d(f115, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211112 = i18 >> 3;
                        int i211113 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d111) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211112 & 3670016) | (i211112 & 1008) | (i211113 & 7168) | (i211113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f116 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d112 = AnimateAsStateKt.m3212d(f116, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211114 = i18 >> 3;
                        int i211115 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d112) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211114 & 3670016) | (i211114 & 1008) | (i211115 & 7168) | (i211115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f117 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d113 = AnimateAsStateKt.m3212d(f117, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i211116 = i18 >> 3;
                    int i211117 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d113) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211116 & 3670016) | (i211116 & 1008) | (i211117 & 7168) | (i211117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f118 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d114 = AnimateAsStateKt.m3212d(f118, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i211118 = i18 >> 3;
                    int i211119 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d114) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211118 & 3670016) | (i211118 & 1008) | (i211119 & 7168) | (i211119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f119 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d115 = AnimateAsStateKt.m3212d(f119, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2111110 = i18 >> 3;
                        int i2111111 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d115) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111110 & 3670016) | (i2111110 & 1008) | (i2111111 & 7168) | (i2111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f1110 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d116 = AnimateAsStateKt.m3212d(f1110, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2111112 = i18 >> 3;
                        int i2111113 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d116) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111112 & 3670016) | (i2111112 & 1008) | (i2111113 & 7168) | (i2111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f1111 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d117 = AnimateAsStateKt.m3212d(f1111, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111114 = i18 >> 3;
                    int i2111115 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d117) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111114 & 3670016) | (i2111114 & 1008) | (i2111115 & 7168) | (i2111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f1112 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d118 = AnimateAsStateKt.m3212d(f1112, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111116 = i18 >> 3;
                    int i2111117 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d118) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111116 & 3670016) | (i2111116 & 1008) | (i2111117 & 7168) | (i2111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f1113 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d119 = AnimateAsStateKt.m3212d(f1113, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111118 = i18 >> 3;
                    int i2111119 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d119) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111118 & 3670016) | (i2111118 & 1008) | (i2111119 & 7168) | (i2111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f1114 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d1110 = AnimateAsStateKt.m3212d(f1114, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i21111110 = i18 >> 3;
                    int i21111111 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d1110) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111110 & 3670016) | (i21111110 & 1008) | (i21111111 & 7168) | (i21111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i8 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f1115 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d1111 = AnimateAsStateKt.m3212d(f1115, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i21111112 = i18 >> 3;
                int i21111113 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d1111) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111112 & 3670016) | (i21111112 & 1008) | (i21111113 & 7168) | (i21111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            } else {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f1116 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d1112 = AnimateAsStateKt.m3212d(f1116, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i21111114 = i18 >> 3;
                int i21111115 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d1112) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111114 & 3670016) | (i21111114 & 1008) | (i21111115 & 7168) | (i21111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerMo14944y.mo14941v(j3)) {
                i9 = C13781a.f101803n;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        i10 = i7 & 16;
        if (i10 != 0) {
            if ((i6 & 24576) == 0) {
                i11 = i5;
                if (composerMo14944y.mo14940u(i11)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i12 = Segment.SIZE;
                }
                i8 |= i12;
            }
            if ((196608 & i6) == 0) {
                j5 = j4;
                if ((i7 & 32) == 0) {
                    i20 = 65536;
                } else {
                    i20 = 65536;
                }
                i8 |= i20;
            } else {
                j5 = j4;
            }
            if ((i7 & 64) != 0) {
                if ((i6 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i8 |= i13;
                }
                if ((i7 & 128) != 0) {
                    if ((i6 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 256) != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i15 = 67108864;
                            } else {
                                i15 = 33554432;
                            }
                            i8 |= i15;
                        }
                        if ((i8 & 38347923) == 38347922) {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f1117 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d1113 = AnimateAsStateKt.m3212d(f1117, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i21111116 = i18 >> 3;
                            int i21111117 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d1113) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111116 & 3670016) | (i21111116 & 1008) | (i21111117 & 7168) | (i21111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i6 & 1) != 0) {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            } else {
                                if (i21 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i10 != 0) {
                                    i16 = 10;
                                } else {
                                    i16 = i11;
                                }
                                if ((i7 & 32) != 0) {
                                    i18 = i8 & (-458753);
                                    i17 = i16;
                                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                                } else {
                                    i17 = i16;
                                    jM17826l = j5;
                                    i18 = i8;
                                }
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                            }
                            composerMo14944y.mo14936q(87199760);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            composerMo14944y.mo14933n();
                            float f1118 = i3;
                            composerMo14944y.mo14936q(87203596);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            composerMo14944y.mo14933n();
                            final State stateM3212d1114 = AnimateAsStateKt.m3212d(f1118, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                            int i21111118 = i18 >> 3;
                            int i21111119 = i18 >> 6;
                            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: a, reason: from getter */
                                public int getF112130c() {
                                    return i4;
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: b */
                                public float mo104646b() {
                                    return OnboardingScreenContentKt.m104635q(stateM3212d1114) - OnboardingScreenContentKt.m104632n(mutableIntState);
                                }

                                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                                /* JADX INFO: renamed from: c */
                                public int mo104647c() {
                                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                                }
                            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111118 & 3670016) | (i21111118 & 1008) | (i21111119 & 7168) | (i21111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            i19 = i17;
                            j6 = jM17826l;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f1119 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d1115 = AnimateAsStateKt.m3212d(f1119, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211111110 = i18 >> 3;
                        int i211111111 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d1115) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111110 & 3670016) | (i211111110 & 1008) | (i211111111 & 7168) | (i211111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f11110 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d1116 = AnimateAsStateKt.m3212d(f11110, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211111112 = i18 >> 3;
                        int i211111113 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d1116) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111112 & 3670016) | (i211111112 & 1008) | (i211111113 & 7168) | (i211111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 12582912;
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f11111 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d1117 = AnimateAsStateKt.m3212d(f11111, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211111114 = i18 >> 3;
                        int i211111115 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d1117) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111114 & 3670016) | (i211111114 & 1008) | (i211111115 & 7168) | (i211111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f11112 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d1118 = AnimateAsStateKt.m3212d(f11112, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211111116 = i18 >> 3;
                        int i211111117 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d1118) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111116 & 3670016) | (i211111116 & 1008) | (i211111117 & 7168) | (i211111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f11113 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d1119 = AnimateAsStateKt.m3212d(f11113, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i211111118 = i18 >> 3;
                    int i211111119 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d1119) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111118 & 3670016) | (i211111118 & 1008) | (i211111119 & 7168) | (i211111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f11114 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d11110 = AnimateAsStateKt.m3212d(f11114, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111111110 = i18 >> 3;
                    int i2111111111 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d11110) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111110 & 3670016) | (i2111111110 & 1008) | (i2111111111 & 7168) | (i2111111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f11115 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d11111 = AnimateAsStateKt.m3212d(f11115, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2111111112 = i18 >> 3;
                        int i2111111113 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d11111) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111112 & 3670016) | (i2111111112 & 1008) | (i2111111113 & 7168) | (i2111111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f11116 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d11112 = AnimateAsStateKt.m3212d(f11116, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i2111111114 = i18 >> 3;
                        int i2111111115 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d11112) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111114 & 3670016) | (i2111111114 & 1008) | (i2111111115 & 7168) | (i2111111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f11117 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d11113 = AnimateAsStateKt.m3212d(f11117, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111111116 = i18 >> 3;
                    int i2111111117 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d11113) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111116 & 3670016) | (i2111111116 & 1008) | (i2111111117 & 7168) | (i2111111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f11118 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d11114 = AnimateAsStateKt.m3212d(f11118, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111111118 = i18 >> 3;
                    int i2111111119 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d11114) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111118 & 3670016) | (i2111111118 & 1008) | (i2111111119 & 7168) | (i2111111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f11119 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d11115 = AnimateAsStateKt.m3212d(f11119, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i21111111110 = i18 >> 3;
                    int i21111111111 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d11115) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111110 & 3670016) | (i21111111110 & 1008) | (i21111111111 & 7168) | (i21111111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f111110 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d11116 = AnimateAsStateKt.m3212d(f111110, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i21111111112 = i18 >> 3;
                    int i21111111113 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d11116) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111112 & 3670016) | (i21111111112 & 1008) | (i21111111113 & 7168) | (i21111111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i8 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f111111 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d11117 = AnimateAsStateKt.m3212d(f111111, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i21111111114 = i18 >> 3;
                int i21111111115 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d11117) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111114 & 3670016) | (i21111111114 & 1008) | (i21111111115 & 7168) | (i21111111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            } else {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f111112 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d11118 = AnimateAsStateKt.m3212d(f111112, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i21111111116 = i18 >> 3;
                int i21111111117 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d11118) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111116 & 3670016) | (i21111111116 & 1008) | (i21111111117 & 7168) | (i21111111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        i11 = i5;
        if ((196608 & i6) == 0) {
            j5 = j4;
            if ((i7 & 32) == 0) {
                i20 = 65536;
            } else {
                i20 = 65536;
            }
            i8 |= i20;
        } else {
            j5 = j4;
        }
        if ((i7 & 64) != 0) {
            if ((i6 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i8 |= i13;
            }
            if ((i7 & 128) != 0) {
                if ((i6 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    if ((i8 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f111113 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d11119 = AnimateAsStateKt.m3212d(f111113, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i21111111118 = i18 >> 3;
                        int i21111111119 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d11119) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111118 & 3670016) | (i21111111118 & 1008) | (i21111111119 & 7168) | (i21111111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i6 & 1) != 0) {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        } else {
                            if (i21 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i10 != 0) {
                                i16 = 10;
                            } else {
                                i16 = i11;
                            }
                            if ((i7 & 32) != 0) {
                                i18 = i8 & (-458753);
                                i17 = i16;
                                jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                            } else {
                                i17 = i16;
                                jM17826l = j5;
                                i18 = i8;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                        }
                        composerMo14944y.mo14936q(87199760);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(i3);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        composerMo14944y.mo14933n();
                        float f111114 = i3;
                        composerMo14944y.mo14936q(87203596);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        composerMo14944y.mo14933n();
                        final State stateM3212d111110 = AnimateAsStateKt.m3212d(f111114, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                        int i211111111110 = i18 >> 3;
                        int i211111111111 = i18 >> 6;
                        HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: a, reason: from getter */
                            public int getF112130c() {
                                return i4;
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: b */
                            public float mo104646b() {
                                return OnboardingScreenContentKt.m104635q(stateM3212d111110) - OnboardingScreenContentKt.m104632n(mutableIntState);
                            }

                            @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                            /* JADX INFO: renamed from: c */
                            public int mo104647c() {
                                return OnboardingScreenContentKt.m104632n(mutableIntState);
                            }
                        }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111111110 & 3670016) | (i211111111110 & 1008) | (i211111111111 & 7168) | (i211111111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        i19 = i17;
                        j6 = jM17826l;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f111115 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d111111 = AnimateAsStateKt.m3212d(f111115, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i211111111112 = i18 >> 3;
                    int i211111111113 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d111111) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111111112 & 3670016) | (i211111111112 & 1008) | (i211111111113 & 7168) | (i211111111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f111116 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d111112 = AnimateAsStateKt.m3212d(f111116, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i211111111114 = i18 >> 3;
                    int i211111111115 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d111112) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111111114 & 3670016) | (i211111111114 & 1008) | (i211111111115 & 7168) | (i211111111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 12582912;
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f111117 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d111113 = AnimateAsStateKt.m3212d(f111117, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i211111111116 = i18 >> 3;
                    int i211111111117 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d111113) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111111116 & 3670016) | (i211111111116 & 1008) | (i211111111117 & 7168) | (i211111111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f111118 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d111114 = AnimateAsStateKt.m3212d(f111118, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i211111111118 = i18 >> 3;
                    int i211111111119 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d111114) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i211111111118 & 3670016) | (i211111111118 & 1008) | (i211111111119 & 7168) | (i211111111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i8 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f111119 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d111115 = AnimateAsStateKt.m3212d(f111119, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i2111111111110 = i18 >> 3;
                int i2111111111111 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d111115) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111111110 & 3670016) | (i2111111111110 & 1008) | (i2111111111111 & 7168) | (i2111111111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            } else {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f1111110 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d111116 = AnimateAsStateKt.m3212d(f1111110, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i2111111111112 = i18 >> 3;
                int i2111111111113 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d111116) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111111112 & 3670016) | (i2111111111112 & 1008) | (i2111111111113 & 7168) | (i2111111111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 1572864;
        if ((i7 & 128) != 0) {
            if ((i6 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                if ((i8 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f1111111 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d111117 = AnimateAsStateKt.m3212d(f1111111, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111111111114 = i18 >> 3;
                    int i2111111111115 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d111117) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111111114 & 3670016) | (i2111111111114 & 1008) | (i2111111111115 & 7168) | (i2111111111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i6 & 1) != 0) {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    } else {
                        if (i21 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            i16 = 10;
                        } else {
                            i16 = i11;
                        }
                        if ((i7 & 32) != 0) {
                            i18 = i8 & (-458753);
                            i17 = i16;
                            jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                        } else {
                            i17 = i16;
                            jM17826l = j5;
                            i18 = i8;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                    }
                    composerMo14944y.mo14936q(87199760);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(i3);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    composerMo14944y.mo14933n();
                    float f1111112 = i3;
                    composerMo14944y.mo14936q(87203596);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    final State stateM3212d111118 = AnimateAsStateKt.m3212d(f1111112, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                    int i2111111111116 = i18 >> 3;
                    int i2111111111117 = i18 >> 6;
                    HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: a, reason: from getter */
                        public int getF112130c() {
                            return i4;
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: b */
                        public float mo104646b() {
                            return OnboardingScreenContentKt.m104635q(stateM3212d111118) - OnboardingScreenContentKt.m104632n(mutableIntState);
                        }

                        @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                        /* JADX INFO: renamed from: c */
                        public int mo104647c() {
                            return OnboardingScreenContentKt.m104632n(mutableIntState);
                        }
                    }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111111116 & 3670016) | (i2111111111116 & 1008) | (i2111111111117 & 7168) | (i2111111111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    i19 = i17;
                    j6 = jM17826l;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            if ((i8 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f1111113 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d111119 = AnimateAsStateKt.m3212d(f1111113, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i2111111111118 = i18 >> 3;
                int i2111111111119 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d111119) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i2111111111118 & 3670016) | (i2111111111118 & 1008) | (i2111111111119 & 7168) | (i2111111111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            } else {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f1111114 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d1111110 = AnimateAsStateKt.m3212d(f1111114, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i21111111111110 = i18 >> 3;
                int i21111111111111 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d1111110) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111111110 & 3670016) | (i21111111111110 & 1008) | (i21111111111111 & 7168) | (i21111111111111 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 12582912;
        if ((i7 & 256) != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i8 |= i15;
            }
            if ((i8 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f1111115 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d1111111 = AnimateAsStateKt.m3212d(f1111115, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i21111111111112 = i18 >> 3;
                int i21111111111113 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d1111111) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111111112 & 3670016) | (i21111111111112 & 1008) | (i21111111111113 & 7168) | (i21111111111113 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            } else {
                composerMo14944y.mo14912O();
                if ((i6 & 1) != 0) {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                } else {
                    if (i21 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        i16 = 10;
                    } else {
                        i16 = i11;
                    }
                    if ((i7 & 32) != 0) {
                        i18 = i8 & (-458753);
                        i17 = i16;
                        jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        i17 = i16;
                        jM17826l = j5;
                        i18 = i8;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
                }
                composerMo14944y.mo14936q(87199760);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(i3);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                composerMo14944y.mo14933n();
                float f1111116 = i3;
                composerMo14944y.mo14936q(87203596);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                final State stateM3212d1111112 = AnimateAsStateKt.m3212d(f1111116, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
                int i21111111111114 = i18 >> 3;
                int i21111111111115 = i18 >> 6;
                HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: a, reason: from getter */
                    public int getF112130c() {
                        return i4;
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: b */
                    public float mo104646b() {
                        return OnboardingScreenContentKt.m104635q(stateM3212d1111112) - OnboardingScreenContentKt.m104632n(mutableIntState);
                    }

                    @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                    /* JADX INFO: renamed from: c */
                    public int mo104647c() {
                        return OnboardingScreenContentKt.m104632n(mutableIntState);
                    }
                }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111111114 & 3670016) | (i21111111111114 & 1008) | (i21111111111115 & 7168) | (i21111111111115 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                i19 = i17;
                j6 = jM17826l;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        if ((i8 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i6 & 1) != 0) {
                if (i21 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    i16 = 10;
                } else {
                    i16 = i11;
                }
                if ((i7 & 32) != 0) {
                    i18 = i8 & (-458753);
                    i17 = i16;
                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    i17 = i16;
                    jM17826l = j5;
                    i18 = i8;
                }
            } else {
                if (i21 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    i16 = 10;
                } else {
                    i16 = i11;
                }
                if ((i7 & 32) != 0) {
                    i18 = i8 & (-458753);
                    i17 = i16;
                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    i17 = i16;
                    jM17826l = j5;
                    i18 = i8;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
            }
            composerMo14944y.mo14936q(87199760);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            composerMo14944y.mo14933n();
            float f1111117 = i3;
            composerMo14944y.mo14936q(87203596);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            final State stateM3212d1111113 = AnimateAsStateKt.m3212d(f1111117, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
            int i21111111111116 = i18 >> 3;
            int i21111111111117 = i18 >> 6;
            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                /* JADX INFO: renamed from: a, reason: from getter */
                public int getF112130c() {
                    return i4;
                }

                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                /* JADX INFO: renamed from: b */
                public float mo104646b() {
                    return OnboardingScreenContentKt.m104635q(stateM3212d1111113) - OnboardingScreenContentKt.m104632n(mutableIntState);
                }

                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                /* JADX INFO: renamed from: c */
                public int mo104647c() {
                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                }
            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111111116 & 3670016) | (i21111111111116 & 1008) | (i21111111111117 & 7168) | (i21111111111117 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            i19 = i17;
            j6 = jM17826l;
        } else {
            composerMo14944y.mo14912O();
            if ((i6 & 1) != 0) {
                if (i21 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    i16 = 10;
                } else {
                    i16 = i11;
                }
                if ((i7 & 32) != 0) {
                    i18 = i8 & (-458753);
                    i17 = i16;
                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    i17 = i16;
                    jM17826l = j5;
                    i18 = i8;
                }
            } else {
                if (i21 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    i16 = 10;
                } else {
                    i16 = i11;
                }
                if ((i7 & 32) != 0) {
                    i18 = i8 & (-458753);
                    i17 = i16;
                    jM17826l = Color.m17826l(j3, 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    i17 = i16;
                    jM17826l = j5;
                    i18 = i8;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-186615534, i18, -1, "com.kursx.smartbook.onboarding.view.DotsIndicator (OnboardingScreenContent.kt:340)");
            }
            composerMo14944y.mo14936q(87199760);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(i3);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            composerMo14944y.mo14933n();
            float f1111118 = i3;
            composerMo14944y.mo14936q(87203596);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenContentKt.m104634p(mutableIntState, ((Float) obj).floatValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            final State stateM3212d1111114 = AnimateAsStateKt.m3212d(f1111118, null, 0.0f, null, (Function1) objMo14909L2, composerMo14944y, 24576, 14);
            int i21111111111118 = i18 >> 3;
            int i21111111111119 = i18 >> 6;
            HorizontalPageIndicatorKt.m111077d(new PageIndicatorState() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$DotsIndicator$pageIndicatorState$1
                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                /* JADX INFO: renamed from: a, reason: from getter */
                public int getF112130c() {
                    return i4;
                }

                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                /* JADX INFO: renamed from: b */
                public float mo104646b() {
                    return OnboardingScreenContentKt.m104635q(stateM3212d1111114) - OnboardingScreenContentKt.m104632n(mutableIntState);
                }

                @Override // com.kursx.smartbook.p225ui.PageIndicatorState
                /* JADX INFO: renamed from: c */
                public int mo104647c() {
                    return OnboardingScreenContentKt.m104632n(mutableIntState);
                }
            }, modifier2, j3, jM17826l, f3, i17, f4, RoundedCornerShapeKt.m6881f(), function1, composerMo14944y, (i21111111111118 & 3670016) | (i21111111111118 & 1008) | (i21111111111119 & 7168) | (i21111111111119 & 57344) | (458752 & (i18 << 3)) | (234881024 & i18), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            i19 = i17;
            j6 = jM17826l;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenContentKt.m104636r(i3, i4, modifier3, j3, i19, j6, f3, f4, function1, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final int m104632n(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: renamed from: o */
    private static final void m104633o(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m104634p(MutableIntState mutableIntState, float f3) {
        m104633o(mutableIntState, (int) f3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final float m104635q(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m104636r(int i3, int i4, Modifier modifier, long j3, int i5, long j4, float f3, float f4, Function1 function1, int i6, int i7, Composer composer, int i8) {
        m104631m(i3, i4, modifier, j3, i5, j4, f3, f4, function1, composer, RecomposeScopeImplKt.m15433a(i6 | 1), i7);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: s */
    private static final void m104637s(final ColumnScope columnScope, final String str, final Function0 function0, Composer composer, int i3) {
        int i4;
        Composer composer2;
        final int i5;
        final Function0 function1;
        final String str2;
        Composer composerMo14944y = composer.mo14944y(-2063020882);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(columnScope) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
        }
        int i6 = i4;
        if ((i6 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
            i5 = i3;
            function1 = function0;
            str2 = str;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2063020882, i6, -1, "com.kursx.smartbook.onboarding.view.FirstPage (OnboardingScreenContent.kt:192)");
            }
            VectorPainter vectorPainterM19039h = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_onboarding_language, composerMo14944y, 6), composerMo14944y, 0);
            ContentScale contentScaleM19621c = ContentScale.INSTANCE.m19621c();
            Modifier.Companion companion = Modifier.INSTANCE;
            ImageKt.m4091a(vectorPainterM19039h, null, SizeKt.m5462h(AbstractC0722c.m5681a(columnScope, companion, 1.0f, false, 2, null), 0.0f, 1, null), null, contentScaleM19621c, 0.0f, null, composerMo14944y, VectorPainter.f27333n | 24624, 104);
            SpacersKt.m111133e(16, composerMo14944y, 6);
            m104613B(StringResKt.m109986d(StringRes.select_native_language, new Object[0], composerMo14944y, 6), null, composerMo14944y, 0, 2);
            ArrayList arrayList = new ArrayList();
            composerMo14944y.mo14936q(-1374667672);
            boolean z2 = (i6 & 896) == 256;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.onboarding.view.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenContentKt.m104638t(function0, (String) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function1 function2 = (Function1) objMo14909L;
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(-1374665717);
            boolean z3 = (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z3 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenContentKt.m104639u(str, (String) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            composer2 = composerMo14944y;
            i5 = i3;
            function1 = function0;
            str2 = str;
            DropDownKt.m111040d(str, arrayList, function2, (Function1) objMo14909L2, PaddingKt.m5391i(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(16)), null, composer2, ((i6 >> 3) & 14) | 24576, 32);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenContentKt.m104640v(columnScope, str2, function1, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m104638t(Function0 function0, String it) {
        Intrinsics.m151744j(it, "it");
        function0.invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final String m104639u(String str, String it) {
        Intrinsics.m151744j(it, "it");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m104640v(ColumnScope columnScope, String str, Function0 function0, int i3, Composer composer, int i4) {
        m104637s(columnScope, str, function0, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013a  */
    /* JADX WARN: Code duplicated, block: B:101:0x013d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x015b  */
    /* JADX WARN: Code duplicated, block: B:111:0x015e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01be  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:129:0x020b  */
    /* JADX WARN: Code duplicated, block: B:130:0x022c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0230  */
    /* JADX WARN: Code duplicated, block: B:133:0x0270  */
    /* JADX WARN: Code duplicated, block: B:135:0x027b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0387  */
    /* JADX WARN: Code duplicated, block: B:142:0x0392  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0129  */
    /* JADX WARN: Code duplicated, block: B:96:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0134  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.ui.Modifier, java.lang.Object, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX INFO: renamed from: w */
    public static final void m104641w(final OnboardingStore.State state, final LanguageString languageString, final Function0 onClickContinue, final Function0 onClickSkip, final Function0 onClickAdd, final Function0 onClickLanguage, final Function1 onCheckChanged, final Function1 onClickPage, final Function1 onPageModeChanged, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        Modifier modifier3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        ColumnScopeInstance columnScopeInstance;
        int i9;
        ?? r10;
        int i10;
        float f3;
        int i11;
        Composer composer2;
        int i12;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(languageString, "languageString");
        Intrinsics.m151744j(onClickContinue, "onClickContinue");
        Intrinsics.m151744j(onClickSkip, "onClickSkip");
        Intrinsics.m151744j(onClickAdd, "onClickAdd");
        Intrinsics.m151744j(onClickLanguage, "onClickLanguage");
        Intrinsics.m151744j(onCheckChanged, "onCheckChanged");
        Intrinsics.m151744j(onClickPage, "onClickPage");
        Intrinsics.m151744j(onPageModeChanged, "onPageModeChanged");
        Composer composerMo14944y = composer.mo14944y(-593674546);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(state) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(languageString) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickContinue) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickSkip) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickAdd) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickLanguage) ? 131072 : 65536;
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i5 |= composerMo14944y.mo14911N(onCheckChanged) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickPage) ? 8388608 : 4194304;
        }
        if ((i4 & 256) == 0) {
            if ((100663296 & i3) == 0) {
                i6 = composerMo14944y.mo14911N(onPageModeChanged) ? 67108864 : 33554432;
            }
            i7 = i4 & 512;
            if (i7 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i8 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i8 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i8;
                }
            }
            if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-593674546, i5, -1, "com.kursx.smartbook.onboarding.view.OnboardingScreenContent (OnboardingScreenContent.kt:73)");
                }
                long themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                Modifier modifierM5460f = SizeKt.m5460f(modifier3, 0.0f, 1, null);
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5020a(), Alignment.INSTANCE.m16915g(), composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5460f);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Modifier modifier5 = modifier3;
                function0M19969a = companion.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                columnScopeInstance = ColumnScopeInstance.f7322a;
                if (state instanceof OnboardingStore.State.FirstPage) {
                    composerMo14944y.mo14936q(-95534737);
                    m104637s(columnScopeInstance, ((OnboardingStore.State.FirstPage) state).getLanguage(), onClickLanguage, composerMo14944y, ((i5 >> 9) & 896) | 6);
                    composerMo14944y.mo14933n();
                    i9 = i5;
                    composer2 = composerMo14944y;
                    i12 = 0;
                    r10 = 0;
                    i10 = 1;
                    f3 = 0.0f;
                    i11 = 6;
                } else if (state instanceof OnboardingStore.State.SecondPage) {
                    composerMo14944y.mo14936q(-95317117);
                    OnboardingStore.State.SecondPage secondPage = (OnboardingStore.State.SecondPage) state;
                    r10 = 0;
                    i10 = 1;
                    f3 = 0.0f;
                    i11 = 6;
                    m104643y(columnScopeInstance, languageString, secondPage.getLanguages(), secondPage.getError(), onClickAdd, onCheckChanged, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (57344 & i5) | ((i5 >> 3) & 458752));
                    composerMo14944y.mo14933n();
                    i9 = i5;
                    i12 = 0;
                    composer2 = composerMo14944y;
                } else {
                    i9 = i5;
                    r10 = 0;
                    i10 = 1;
                    f3 = 0.0f;
                    i11 = 6;
                    if (!(state instanceof OnboardingStore.State.ThirdPage)) {
                        composerMo14944y.mo14936q(828201088);
                        composerMo14944y.mo14933n();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerMo14944y.mo14936q(-94961082);
                    PageModeKt.m111110d(((OnboardingStore.State.ThirdPage) state).getPagesMode(), onPageModeChanged, AbstractC0722c.m5681a(columnScopeInstance, SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableSingletons$OnboardingScreenContentKt.f112122a.m104607a(), composerMo14944y, ((i9 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                    composerMo14944y.mo14933n();
                    composer2 = composerMo14944y;
                    i12 = 0;
                }
                LinesKt.m111090c(r10, composer2, i12, i10);
                SpacersKt.m111133e(16, composer2, i11);
                int page = state.getPage();
                int lastPage = state.getLastPage();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                float f4 = 8;
                m104631m(page, lastPage, AnimationModifierKt.m2789b(companion2, r10, r10, 3, r10), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getFigmaText(), 0, Color.m17826l(((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getFigmaText(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null), C1840Dp.m23553h(f4), C1840Dp.m23553h(f4), onClickPage, composer2, ((i9 << 3) & 234881024) | 14155776, 16);
                SpacersKt.m111133e(24, composer2, i11);
                ButtonsKt.m110994f(StringResKt.m109986d(StringRes.continue_, new Object[i12], composer2, i11), PaddingKt.m5393k(SizeKt.m5462h(companion2, f3, i10, r10), C1840Dp.m23553h(16), f3, 2, r10), onClickContinue, composer2, (i9 & 896) | 48, 0);
                ButtonKt.m10978e(onClickSkip, null, false, null, ButtonDefaults.f16358a.m10967z(0L, themeColor, 0L, 0L, composer2, ButtonDefaults.f16372o << 12, 13), null, null, null, null, ComposableSingletons$OnboardingScreenContentKt.f112122a.m104608b(), composer2, ((i9 >> 9) & 14) | DriveFile.MODE_READ_WRITE, 494);
                SpacersKt.m111133e(8, composer2, 6);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier5;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OnboardingScreenContentKt.m104642x(state, languageString, onClickContinue, onClickSkip, onClickAdd, onClickLanguage, onCheckChanged, onClickPage, onPageModeChanged, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i6 = 100663296;
        i5 |= i6;
        i7 = i4 & 512;
        if (i7 != 0) {
            i5 |= DriveFile.MODE_READ_WRITE;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(modifier2)) {
                    i8 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i8 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i8;
            }
        }
        if ((i5 & 306783379) == 306783378) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-593674546, i5, -1, "com.kursx.smartbook.onboarding.view.OnboardingScreenContent (OnboardingScreenContent.kt:73)");
            }
            long themeColor2 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
            Modifier modifierM5460f2 = SizeKt.m5460f(modifier3, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(Arrangement.f7231a.m5020a(), Alignment.INSTANCE.m16915g(), composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5460f2);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Modifier modifier6 = modifier3;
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a2, companion3.m19971c());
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
            columnScopeInstance = ColumnScopeInstance.f7322a;
            if (state instanceof OnboardingStore.State.FirstPage) {
                composerMo14944y.mo14936q(-95534737);
                m104637s(columnScopeInstance, ((OnboardingStore.State.FirstPage) state).getLanguage(), onClickLanguage, composerMo14944y, ((i5 >> 9) & 896) | 6);
                composerMo14944y.mo14933n();
                i9 = i5;
                composer2 = composerMo14944y;
                i12 = 0;
                r10 = 0;
                i10 = 1;
                f3 = 0.0f;
                i11 = 6;
            } else if (state instanceof OnboardingStore.State.SecondPage) {
                composerMo14944y.mo14936q(-95317117);
                OnboardingStore.State.SecondPage secondPage2 = (OnboardingStore.State.SecondPage) state;
                r10 = 0;
                i10 = 1;
                f3 = 0.0f;
                i11 = 6;
                m104643y(columnScopeInstance, languageString, secondPage2.getLanguages(), secondPage2.getError(), onClickAdd, onCheckChanged, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (57344 & i5) | ((i5 >> 3) & 458752));
                composerMo14944y.mo14933n();
                i9 = i5;
                i12 = 0;
                composer2 = composerMo14944y;
            } else {
                i9 = i5;
                r10 = 0;
                i10 = 1;
                f3 = 0.0f;
                i11 = 6;
                if (!(state instanceof OnboardingStore.State.ThirdPage)) {
                    composerMo14944y.mo14936q(828201088);
                    composerMo14944y.mo14933n();
                    throw new NoWhenBranchMatchedException();
                }
                composerMo14944y.mo14936q(-94961082);
                PageModeKt.m111110d(((OnboardingStore.State.ThirdPage) state).getPagesMode(), onPageModeChanged, AbstractC0722c.m5681a(columnScopeInstance, SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableSingletons$OnboardingScreenContentKt.f112122a.m104607a(), composerMo14944y, ((i9 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                composerMo14944y.mo14933n();
                composer2 = composerMo14944y;
                i12 = 0;
            }
            LinesKt.m111090c(r10, composer2, i12, i10);
            SpacersKt.m111133e(16, composer2, i11);
            int page2 = state.getPage();
            int lastPage2 = state.getLastPage();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            float f5 = 8;
            m104631m(page2, lastPage2, AnimationModifierKt.m2789b(companion4, r10, r10, 3, r10), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getFigmaText(), 0, Color.m17826l(((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getFigmaText(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null), C1840Dp.m23553h(f5), C1840Dp.m23553h(f5), onClickPage, composer2, ((i9 << 3) & 234881024) | 14155776, 16);
            SpacersKt.m111133e(24, composer2, i11);
            ButtonsKt.m110994f(StringResKt.m109986d(StringRes.continue_, new Object[i12], composer2, i11), PaddingKt.m5393k(SizeKt.m5462h(companion4, f3, i10, r10), C1840Dp.m23553h(16), f3, 2, r10), onClickContinue, composer2, (i9 & 896) | 48, 0);
            ButtonKt.m10978e(onClickSkip, null, false, null, ButtonDefaults.f16358a.m10967z(0L, themeColor2, 0L, 0L, composer2, ButtonDefaults.f16372o << 12, 13), null, null, null, null, ComposableSingletons$OnboardingScreenContentKt.f112122a.m104608b(), composer2, ((i9 >> 9) & 14) | DriveFile.MODE_READ_WRITE, 494);
            SpacersKt.m111133e(8, composer2, 6);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier6;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-593674546, i5, -1, "com.kursx.smartbook.onboarding.view.OnboardingScreenContent (OnboardingScreenContent.kt:73)");
            }
            long themeColor3 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
            Modifier modifierM5460f3 = SizeKt.m5460f(modifier3, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(Arrangement.f7231a.m5020a(), Alignment.INSTANCE.m16915g(), composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5460f3);
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Modifier modifier7 = modifier3;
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a3, companion5.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion5.m19973e());
            function2M19970b = companion5.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion5.m19972d());
            columnScopeInstance = ColumnScopeInstance.f7322a;
            if (state instanceof OnboardingStore.State.FirstPage) {
                composerMo14944y.mo14936q(-95534737);
                m104637s(columnScopeInstance, ((OnboardingStore.State.FirstPage) state).getLanguage(), onClickLanguage, composerMo14944y, ((i5 >> 9) & 896) | 6);
                composerMo14944y.mo14933n();
                i9 = i5;
                composer2 = composerMo14944y;
                i12 = 0;
                r10 = 0;
                i10 = 1;
                f3 = 0.0f;
                i11 = 6;
            } else if (state instanceof OnboardingStore.State.SecondPage) {
                composerMo14944y.mo14936q(-95317117);
                OnboardingStore.State.SecondPage secondPage3 = (OnboardingStore.State.SecondPage) state;
                r10 = 0;
                i10 = 1;
                f3 = 0.0f;
                i11 = 6;
                m104643y(columnScopeInstance, languageString, secondPage3.getLanguages(), secondPage3.getError(), onClickAdd, onCheckChanged, composerMo14944y, (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (57344 & i5) | ((i5 >> 3) & 458752));
                composerMo14944y.mo14933n();
                i9 = i5;
                i12 = 0;
                composer2 = composerMo14944y;
            } else {
                i9 = i5;
                r10 = 0;
                i10 = 1;
                f3 = 0.0f;
                i11 = 6;
                if (!(state instanceof OnboardingStore.State.ThirdPage)) {
                    composerMo14944y.mo14936q(828201088);
                    composerMo14944y.mo14933n();
                    throw new NoWhenBranchMatchedException();
                }
                composerMo14944y.mo14936q(-94961082);
                PageModeKt.m111110d(((OnboardingStore.State.ThirdPage) state).getPagesMode(), onPageModeChanged, AbstractC0722c.m5681a(columnScopeInstance, SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ComposableSingletons$OnboardingScreenContentKt.f112122a.m104607a(), composerMo14944y, ((i9 >> 21) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072, 0);
                composerMo14944y.mo14933n();
                composer2 = composerMo14944y;
                i12 = 0;
            }
            LinesKt.m111090c(r10, composer2, i12, i10);
            SpacersKt.m111133e(16, composer2, i11);
            int page3 = state.getPage();
            int lastPage3 = state.getLastPage();
            Modifier.Companion companion6 = Modifier.INSTANCE;
            float f6 = 8;
            m104631m(page3, lastPage3, AnimationModifierKt.m2789b(companion6, r10, r10, 3, r10), ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getFigmaText(), 0, Color.m17826l(((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getFigmaText(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null), C1840Dp.m23553h(f6), C1840Dp.m23553h(f6), onClickPage, composer2, ((i9 << 3) & 234881024) | 14155776, 16);
            SpacersKt.m111133e(24, composer2, i11);
            ButtonsKt.m110994f(StringResKt.m109986d(StringRes.continue_, new Object[i12], composer2, i11), PaddingKt.m5393k(SizeKt.m5462h(companion6, f3, i10, r10), C1840Dp.m23553h(16), f3, 2, r10), onClickContinue, composer2, (i9 & 896) | 48, 0);
            ButtonKt.m10978e(onClickSkip, null, false, null, ButtonDefaults.f16358a.m10967z(0L, themeColor3, 0L, 0L, composer2, ButtonDefaults.f16372o << 12, 13), null, null, null, null, ComposableSingletons$OnboardingScreenContentKt.f112122a.m104608b(), composer2, ((i9 >> 9) & 14) | DriveFile.MODE_READ_WRITE, 494);
            SpacersKt.m111133e(8, composer2, 6);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenContentKt.m104642x(state, languageString, onClickContinue, onClickSkip, onClickAdd, onClickLanguage, onCheckChanged, onClickPage, onPageModeChanged, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m104642x(OnboardingStore.State state, LanguageString languageString, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function1 function6, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m104641w(state, languageString, function0, function1, function2, function3, function4, function5, function6, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: y */
    private static final void m104643y(final ColumnScope columnScope, final LanguageString languageString, final List list, final boolean z2, final Function0 function0, final Function1 function1, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-1890331933);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(columnScope) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(languageString) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(list) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 131072 : 65536;
        }
        if ((i4 & 74899) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1890331933, i4, -1, "com.kursx.smartbook.onboarding.view.SecondPage (OnboardingScreenContent.kt:223)");
            }
            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = Arrangement.f7231a.m5021b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5681a = AbstractC0722c.m5681a(columnScope, SizeKt.m5462h(companion, 0.0f, 1, null), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(horizontalOrVerticalM5021b, horizontalM16915g, composerMo14944y, 54);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5681a);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            SpacersKt.m111133e(16, composerMo14944y, 6);
            m104613B(StringResKt.m109986d(StringRes.what_book_language, new Object[0], composerMo14944y, 6), null, composerMo14944y, 0, 2);
            Modifier modifierM5395m = PaddingKt.m5395m(PaddingKt.m5393k(companion, C1840Dp.m23553h(16), 0.0f, 2, null), 0.0f, C1840Dp.m23553h(12), 0.0f, 0.0f, 13, null);
            composerMo14944y.mo14936q(-922143285);
            boolean zMo14911N = ((i4 & 7168) == 2048) | composerMo14944y.mo14911N(list) | composerMo14944y.mo14911N(languageString) | ((458752 & i4) == 131072) | ((57344 & i4) == 16384);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                Function1 function2 = new Function1() { // from class: com.kursx.smartbook.onboarding.view.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OnboardingScreenContentKt.m104644z(list, z2, languageString, function1, function0, (LazyListScope) obj);
                    }
                };
                composerMo14944y.mo14902E(function2);
                objMo14909L = function2;
            }
            Function1 function3 = (Function1) objMo14909L;
            composerMo14944y.mo14933n();
            composer2 = composerMo14944y;
            LazyDslKt.m5702b(modifierM5395m, null, null, false, null, null, null, false, function3, composer2, 6, 254);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.onboarding.view.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OnboardingScreenContentKt.m104612A(columnScope, languageString, list, z2, function0, function1, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Unit m104644z(final List list, final boolean z2, final LanguageString languageString, final Function1 function1, final Function0 function0, LazyListScope LazyColumn) {
        Intrinsics.m151744j(LazyColumn, "$this$LazyColumn");
        LazyListScope.CC.m5831a(LazyColumn, null, null, ComposableLambdaKt.m16514c(-1230721683, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$1$1$1$1
            /* JADX INFO: renamed from: b */
            public final void m104648b(LazyItemScope item, Composer composer, int i3) {
                Intrinsics.m151744j(item, "$this$item");
                if ((i3 & 17) == 16 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1230721683, i3, -1, "com.kursx.smartbook.onboarding.view.SecondPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreenContent.kt:239)");
                }
                if (z2) {
                    TextKt.m13179c(StringResKt.m109986d(StringRes.onboarding_warning, new Object[0], composer, 6), PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C1840Dp.m23553h(8), 7, null), Color.INSTANCE.m17840d(), TextUnitKt.m23667f(14), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 200112, 0, 131024);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m104648b((LazyItemScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.f175455a;
            }
        }), 3, null);
        final List listI0 = CollectionsKt.m151124i0(list, 2);
        final C15069x6d95f00e c15069x6d95f00e = new Function1() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$lambda$16$lambda$15$lambda$14$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Object obj) {
                return null;
            }
        };
        LazyColumn.mo5750c(listI0.size(), null, new Function1<Integer, Object>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$lambda$16$lambda$15$lambda$14$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Object m104656b(int i3) {
                return c15069x6d95f00e.invoke(listI0.get(i3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m104656b(((Number) obj).intValue());
            }
        }, ComposableLambdaKt.m16514c(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$lambda$16$lambda$15$lambda$14$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX INFO: renamed from: b */
            public final void m104657b(LazyItemScope lazyItemScope, int i3, Composer composer, int i4) {
                int i5;
                if ((i4 & 6) == 0) {
                    i5 = i4 | (composer.mo14935p(lazyItemScope) ? 4 : 2);
                } else {
                    i5 = i4;
                }
                if ((i4 & 48) == 0) {
                    i5 |= composer.mo14940u(i3) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-632812321, i5, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                final List list2 = (List) listI0.get(i3);
                composer.mo14936q(-362084244);
                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer, 48);
                int iM14891a = ComposablesKt.m14891a(composer, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, companion);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion2.m19969a();
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer.mo14928i();
                if (composer.getInserting()) {
                    composer.mo14915R(function0M19969a);
                } else {
                    composer.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer);
                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                Function2 function2M19970b = companion2.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                LanguageString languageString2 = languageString;
                CheckableItem checkableItem = (CheckableItem) CollectionsKt.m151148u0(list2);
                composer.mo14936q(-172252890);
                boolean zMo14935p = composer.mo14935p(function1) | composer.mo14911N(list) | composer.mo14911N(list2);
                Object objMo14909L = composer.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    final Function1 function2 = function1;
                    final List list3 = list;
                    objMo14909L = new Function1<Boolean, Unit>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$1$1$1$2$1$1$1
                        /* JADX INFO: renamed from: b */
                        public final void m104649b(boolean z3) {
                            function2.invoke(Integer.valueOf(list3.indexOf(CollectionsKt.m151148u0(list2))));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m104649b(((Boolean) obj).booleanValue());
                            return Unit.f175455a;
                        }
                    };
                    composer.mo14902E(objMo14909L);
                }
                composer.mo14933n();
                OnboardingScreenContentKt.m104629k(rowScopeInstance, languageString2, checkableItem, (Function1) objMo14909L, null, composer, 6, 8);
                final CheckableItem checkableItem2 = (CheckableItem) CollectionsKt.m151154x0(list2, 1);
                composer.mo14936q(-172247252);
                if (checkableItem2 != null) {
                    LanguageString languageString3 = languageString;
                    composer.mo14936q(-1184283319);
                    boolean zMo14935p2 = composer.mo14935p(function1) | composer.mo14911N(list) | composer.mo14911N(checkableItem2);
                    Object objMo14909L2 = composer.mo14909L();
                    if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        final Function1 function3 = function1;
                        final List list4 = list;
                        objMo14909L2 = new Function1<Boolean, Unit>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$1$1$1$2$1$2$1$1
                            /* JADX INFO: renamed from: b */
                            public final void m104650b(boolean z3) {
                                function3.invoke(Integer.valueOf(list4.indexOf(checkableItem2)));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m104650b(((Boolean) obj).booleanValue());
                                return Unit.f175455a;
                            }
                        };
                        composer.mo14902E(objMo14909L2);
                    }
                    composer.mo14933n();
                    OnboardingScreenContentKt.m104629k(rowScopeInstance, languageString3, checkableItem2, (Function1) objMo14909L2, null, composer, 6, 8);
                }
                composer.mo14933n();
                composer.mo14926g();
                composer.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                m104657b((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.f175455a;
            }
        }));
        LazyListScope.CC.m5831a(LazyColumn, null, null, ComposableLambdaKt.m16514c(-2089884828, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$1$1$1$3
            /* JADX INFO: renamed from: b */
            public final void m104651b(LazyItemScope item, Composer composer, int i3) {
                Intrinsics.m151744j(item, "$this$item");
                if ((i3 & 17) == 16 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2089884828, i3, -1, "com.kursx.smartbook.onboarding.view.SecondPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreenContent.kt:274)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM5462h = SizeKt.m5462h(companion, 0.0f, 1, null);
                final Function0 function2 = function0;
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                int iM14891a = ComposablesKt.m14891a(composer, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, modifierM5462h);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion3.m19969a();
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer.mo14928i();
                if (composer.getInserting()) {
                    composer.mo14915R(function0M19969a);
                } else {
                    composer.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer);
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                Function2 function2M19970b = companion3.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                Alignment.Vertical verticalM16917i = companion2.m16917i();
                Modifier modifierMo5089a = boxScopeInstance.mo5089a(companion, companion2.m16913e());
                float f3 = 16;
                Modifier modifierM5392j = PaddingKt.m5392j(BorderKt.m3908f(ClipKt.m17131a(PaddingKt.m5391i(modifierMo5089a, C1840Dp.m23553h(f3)), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3))), C1840Dp.m23553h((float) 0.4d), ((Colors) composer.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3))), C1840Dp.m23553h(8), C1840Dp.m23553h(4));
                composer.mo14936q(2018539114);
                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5392j, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$1$1$1$3$invoke$lambda$1$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m104652b(Modifier composed, Composer composer2, int i4) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer2.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i4, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer2.mo14936q(-2104082088);
                        Object objMo14909L = composer2.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer2.mo14902E(objMo14909L);
                        }
                        composer2.mo14933n();
                        final Function0 function3 = function2;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.onboarding.view.OnboardingScreenContentKt$SecondPage$1$1$1$3$invoke$lambda$1$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m104653b() {
                                function3.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m104653b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m104652b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer.mo14933n();
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), verticalM16917i, composer, 48);
                int iM14891a2 = ComposablesKt.m14891a(composer, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composer.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer, modifierM16932c);
                Function0 function0M19969a2 = companion3.m19969a();
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer.mo14928i();
                if (composer.getInserting()) {
                    composer.mo14915R(function0M19969a2);
                } else {
                    composer.mo14924e();
                }
                Composer composerM15873a2 = Updater.m15873a(composer);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                Function2 function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_add_word, composer, 6), composer, 0), StringResKt.m109986d(StringRes.add, new Object[0], composer, 6), SizeKt.m5474t(companion, C1840Dp.m23553h(20)), ((Colors) composer.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), composer, VectorPainter.f27333n | 384, 0);
                SpacersKt.m111131c(8, composer, 6);
                TextKt.m13179c(StringResKt.m109986d(StringRes.add_language, new Object[0], composer, 6), null, ((Colors) composer.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, FontWeight.INSTANCE.m22885d(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 199680, 0, 131026);
                composer.mo14926g();
                composer.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m104651b((LazyItemScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.f175455a;
            }
        }), 3, null);
        return Unit.f175455a;
    }
}
