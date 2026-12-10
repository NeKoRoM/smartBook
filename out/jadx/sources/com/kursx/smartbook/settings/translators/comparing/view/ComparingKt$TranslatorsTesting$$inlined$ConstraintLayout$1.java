package com.kursx.smartbook.settings.translators.comparing.view;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.Ref;
import androidx.compose.p005ui.res.StringResources_androidKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.kursx.smartbook.p225ui.ButtonsKt;
import com.kursx.smartbook.settings.translators.comparing.ComparingState;
import com.kursx.smartbook.shared.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, m150672k = 3, m150673mv = {2, 0, 0})
@SourceDebugExtension
public final class ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f116786g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Ref f116787h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ConstraintLayoutScope f116788i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Channel f116789j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ MutableState f116790k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ MutableState f116791l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ComparingState f116792m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function0 f116793n;

    /* JADX INFO: renamed from: b */
    public final void m107890b(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-74958949, i3, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
        }
        this.f116786g.setValue(Unit.f175455a);
        if (this.f116787h.getValue() == CompositionSource.Unknown) {
            this.f116787h.m20724b(CompositionSource.Content);
        }
        this.f116788i.mo23983e();
        ConstraintLayoutScope constraintLayoutScope = this.f116788i;
        composer.mo14936q(-2079361603);
        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesM24021h = constraintLayoutScope.m24021h();
        ConstrainedLayoutReference constrainedLayoutReferenceM24024a = constrainedLayoutReferencesM24021h.m24024a();
        ConstrainedLayoutReference constrainedLayoutReferenceM24025b = constrainedLayoutReferencesM24021h.m24025b();
        ConstrainedLayoutReference constrainedLayoutReferenceM24026c = constrainedLayoutReferencesM24021h.m24026c();
        ConstrainedLayoutReference constrainedLayoutReferenceM24027d = constrainedLayoutReferencesM24021h.m24027d();
        Modifier.Companion companion = Modifier.INSTANCE;
        composer.mo14936q(-1313998731);
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion2 = Composer.INSTANCE;
        if (objMo14909L == companion2.m14946a()) {
            objMo14909L = ComparingKt$TranslatorsTesting$1$1$1.f116813b;
            composer.mo14902E(objMo14909L);
        }
        composer.mo14933n();
        ComparingAnswersKt.m107872b(constraintLayoutScope.m24019f(companion, constrainedLayoutReferenceM24024a, (Function1) objMo14909L), this.f116792m, composer, 0, 0);
        composer.mo14936q(-1313989351);
        boolean zMo14935p = composer.mo14935p(constrainedLayoutReferenceM24024a);
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14935p || objMo14909L2 == companion2.m14946a()) {
            objMo14909L2 = new ComparingKt$TranslatorsTesting$1$2$1(constrainedLayoutReferenceM24024a);
            composer.mo14902E(objMo14909L2);
        }
        composer.mo14933n();
        Modifier modifierM24019f = constraintLayoutScope.m24019f(companion, constrainedLayoutReferenceM24025b, (Function1) objMo14909L2);
        ComparingState comparingState = this.f116792m;
        ComparingSourceKt.m107903b(modifierM24019f, comparingState, !comparingState.getCom.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil.STATES_LOADING java.lang.String() && this.f116792m.getAnswers().size() <= 5, composer, 0, 0);
        composer.mo14936q(-1313978273);
        boolean zMo14935p2 = composer.mo14935p(constrainedLayoutReferenceM24025b) | composer.mo14935p(constrainedLayoutReferenceM24026c);
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14935p2 || objMo14909L3 == companion2.m14946a()) {
            objMo14909L3 = new ComparingKt$TranslatorsTesting$1$3$1(constrainedLayoutReferenceM24025b, constrainedLayoutReferenceM24026c);
            composer.mo14902E(objMo14909L3);
        }
        composer.mo14933n();
        Modifier modifierM24019f2 = constraintLayoutScope.m24019f(companion, constrainedLayoutReferenceM24027d, (Function1) objMo14909L3);
        composer.mo14936q(-1313969632);
        boolean zMo14911N = composer.mo14911N(this.f116792m);
        Object objMo14909L4 = composer.mo14909L();
        if (zMo14911N || objMo14909L4 == companion2.m14946a()) {
            objMo14909L4 = new ComparingKt$TranslatorsTesting$1$4$1(this.f116792m);
            composer.mo14902E(objMo14909L4);
        }
        composer.mo14933n();
        LazyDslKt.m5702b(modifierM24019f2, null, null, false, null, null, null, false, (Function1) objMo14909L4, composer, 0, 254);
        String strM21601a = StringResources_androidKt.m21601a(R.string.f117788k0, composer, 0);
        composer.mo14936q(-1313956018);
        Object objMo14909L5 = composer.mo14909L();
        if (objMo14909L5 == companion2.m14946a()) {
            objMo14909L5 = ComparingKt$TranslatorsTesting$1$5$1.f116823b;
            composer.mo14902E(objMo14909L5);
        }
        composer.mo14933n();
        ButtonsKt.m110994f(strM21601a, PaddingKt.m5393k(constraintLayoutScope.m24019f(companion, constrainedLayoutReferenceM24026c, (Function1) objMo14909L5), C1840Dp.m23553h(10), 0.0f, 2, null), this.f116793n, composer, 0, 0);
        composer.mo14933n();
        boolean zMo14911N2 = composer.mo14911N(this.f116788i) | composer.mo14911N(this.f116789j);
        final ConstraintLayoutScope constraintLayoutScope2 = this.f116788i;
        final MutableState mutableState = this.f116790k;
        final MutableState mutableState2 = this.f116791l;
        final Channel channel = this.f116789j;
        Object objMo14909L6 = composer.mo14909L();
        if (zMo14911N2 || objMo14909L6 == companion2.m14946a()) {
            objMo14909L6 = new Function0<Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.view.ComparingKt$TranslatorsTesting$$inlined$ConstraintLayout$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168397invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168397invoke() {
                    RawConstraintSet rawConstraintSet = new RawConstraintSet(constraintLayoutScope2.getContainerObject().clone());
                    if (mutableState.getValue() != null && mutableState2.getValue() != null) {
                        channel.mo147629A(rawConstraintSet);
                    } else {
                        mutableState.setValue(rawConstraintSet);
                        mutableState2.setValue(mutableState.getValue());
                    }
                }
            };
            composer.mo14902E(objMo14909L6);
        }
        EffectsKt.m15222g((Function0) objMo14909L6, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m107890b((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
