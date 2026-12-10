package androidx.compose.p005ui;

import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.runtime.Composer;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\u0000*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/runtime/Composable;", "factory", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composer;", "modifier", "e", "(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposedModifierKt {
    /* JADX INFO: renamed from: b */
    public static final Modifier m16931b(Modifier modifier, Function1 function1, Function3 function3) {
        return modifier.mo2732j0(new ComposedModifier(function1, function3));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Modifier m16932c(Modifier modifier, Function1 function1, Function3 function3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function1 = InspectableValueKt.m21299a();
        }
        return m16931b(modifier, function1, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Modifier m16933d(final Composer composer, Modifier modifier) {
        if (modifier.mo2731c0(new Function1<Modifier.Element, Boolean>() { // from class: androidx.compose.ui.ComposedModifierKt$materializeImpl$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Modifier.Element element) {
                return Boolean.valueOf(!(element instanceof ComposedModifier));
            }
        })) {
            return modifier;
        }
        composer.mo14908K(1219399079);
        Modifier modifier2 = (Modifier) modifier.mo2728X(Modifier.INSTANCE, new Function2<Modifier, Modifier.Element, Modifier>() { // from class: androidx.compose.ui.ComposedModifierKt$materializeImpl$result$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Modifier invoke(Modifier modifier3, Modifier.Element element) {
                boolean z2 = element instanceof ComposedModifier;
                Modifier modifierM16933d = element;
                if (z2) {
                    Function3 factory = ((ComposedModifier) element).getFactory();
                    Intrinsics.m151742h(factory, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    modifierM16933d = ComposedModifierKt.m16933d(composer, (Modifier) ((Function3) TypeIntrinsics.m151802f(factory, 3)).invoke(Modifier.INSTANCE, composer, 0));
                }
                return modifier3.mo2732j0(modifierM16933d);
            }
        });
        composer.mo14919V();
        return modifier2;
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m16934e(Composer composer, Modifier modifier) {
        composer.mo14936q(439770924);
        Modifier modifierM16933d = m16933d(composer, modifier);
        composer.mo14933n();
        return modifierM16933d;
    }

    /* JADX INFO: renamed from: f */
    public static final Modifier m16935f(Composer composer, Modifier modifier) {
        return modifier == Modifier.INSTANCE ? modifier : m16934e(composer, new CompositionLocalMapInjectionElement(composer.mo14923d()).mo2732j0(modifier));
    }
}
