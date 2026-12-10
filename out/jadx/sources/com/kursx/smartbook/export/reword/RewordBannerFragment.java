package com.kursx.smartbook.export.reword;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001f²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/RewordBannerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "Y", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "i", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "X", "()Lcom/kursx/smartbook/export/anki/AnkiApi;", "setAnkiApi", "(Lcom/kursx/smartbook/export/anki/AnkiApi;)V", "ankiApi", "j", "Companion", "", "dictionaryAppExists", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class RewordBannerFragment extends Hilt_RewordBannerFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public AnkiApi ankiApi;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/RewordBannerFragment$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "ankiApi", "", "a", "(Landroid/content/Context;Lcom/kursx/smartbook/export/anki/AnkiApi;)Z", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m102779a(Context context, AnkiApi ankiApi) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(ankiApi, "ankiApi");
            return Util.f118038a.m108593h(context, "kurs.englishteacher", "content://kurs.englishteacher/version") || ReWord.f109353a.m102751l(context) || ankiApi.m102685r();
        }
    }

    public RewordBannerFragment() {
        super(R.layout.f117450i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m102773Z(RewordBannerFragment rewordBannerFragment, View view, View it) {
        Intrinsics.m151744j(it, "it");
        rewordBannerFragment.m102778Y().m104932D(SBKey.APP_DISSMISSED.f112571c, true);
        ViewExtensionsKt.m108795p(view);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final boolean m102774a0(RewordBannerFragment rewordBannerFragment) {
        Companion companion = INSTANCE;
        Context contextRequireContext = rewordBannerFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        return companion.m102779a(contextRequireContext, rewordBannerFragment.m102777X());
    }

    /* JADX INFO: renamed from: b0 */
    private static final boolean m102775b0(Lazy lazy) {
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final void m102776c0(RewordBannerFragment rewordBannerFragment, View view) {
        RewordPromoDialogFragment.Companion companion = RewordPromoDialogFragment.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = rewordBannerFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        companion.m102792a(fragmentActivityRequireActivity, rewordBannerFragment.m102778Y(), null);
    }

    /* JADX INFO: renamed from: X */
    public final AnkiApi m102777X() {
        AnkiApi ankiApi = this.ankiApi;
        if (ankiApi != null) {
            return ankiApi;
        }
        Intrinsics.m151734B("ankiApi");
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final Preferences m102778Y() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        ViewExtensionsKt.m108799t(view, R.id.f117423g, new Function1() { // from class: com.kursx.smartbook.export.reword.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RewordBannerFragment.m102773Z(this.f109408b, view, (View) obj);
            }
        });
        Lazy lazyB = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.export.reword.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RewordBannerFragment.m102774a0(this.f109410b));
            }
        });
        if (m102778Y().m104950k(SBKey.APP_DISSMISSED.f112571c, false) || m102775b0(lazyB)) {
            ViewExtensionsKt.m108795p(view);
        } else {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.export.reword.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RewordBannerFragment.m102776c0(this.f109411b, view2);
                }
            });
        }
    }
}
