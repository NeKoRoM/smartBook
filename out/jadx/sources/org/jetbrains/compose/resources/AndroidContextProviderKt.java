package org.jetbrains.compose.resources;

import android.content.Context;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.InspectionModeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.test.platform.app.InstrumentationRegistry;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00030\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, m150671d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/content/Context;", "androidContext", "kotlin.jvm.PlatformType", "c", "androidInstrumentedContext", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidContextProviderKt {
    /* JADX INFO: renamed from: a */
    public static final void m163611a(Composer composer, final int i3) {
        Composer composerMo14944y = composer.mo14944y(1587247798);
        if (i3 == 0 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1587247798, i3, -1, "org.jetbrains.compose.resources.PreviewContextConfigurationEffect (AndroidContextProvider.kt:35)");
            }
            if (((Boolean) composerMo14944y.mo14900C(InspectionModeKt.m21303a())).booleanValue()) {
                AndroidContextProvider.INSTANCE.m163610b((Context) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21076g()));
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: org.jetbrains.compose.resources.AndroidContextProviderKt$PreviewContextConfigurationEffect$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m163614b(Composer composer2, int i4) {
                    AndroidContextProviderKt.m163611a(composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m163614b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Context m163612b() {
        return AndroidContextProvider.INSTANCE.m163609a();
    }

    /* JADX INFO: renamed from: c */
    public static final Context m163613c() {
        return InstrumentationRegistry.getInstrumentation().getContext();
    }
}
