package com.kursx.smartbook.export.reword;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.Lifecycle;
import com.kursx.smartbook.export.R;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/RewordPromoDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/kursx/smartbook/db/DatabaseHelper;", "h", "Lcom/kursx/smartbook/db/DatabaseHelper;", "a0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDatabaseHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "databaseHelper", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "i", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Z", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "l", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "getRegionManager", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "m", "Companion", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class RewordPromoDialogFragment extends Hilt_RewordPromoDialogFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/export/reword/RewordPromoDialogFragment$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "", "a", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;)V", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m102791b(Companion companion, FragmentActivity fragmentActivity, Preferences preferences, String str, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                str = null;
            }
            companion.m102792a(fragmentActivity, preferences, str);
        }

        /* JADX INFO: renamed from: a */
        public final void m102792a(FragmentActivity activity, Preferences prefs, String packageName) {
            Intrinsics.m151744j(activity, "activity");
            Intrinsics.m151744j(prefs, "prefs");
            Lifecycle lifecycle = activity.getLifecycle();
            Intrinsics.m151743i(lifecycle, "<get-lifecycle>(...)");
            KotlinExtensionsKt.m108757l(lifecycle, new RewordPromoDialogFragment$Companion$show$1(activity, prefs, packageName, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final void m102786b0(RewordPromoDialogFragment rewordPromoDialogFragment, View view) {
        rewordPromoDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final void m102787c0(RewordPromoDialogFragment rewordPromoDialogFragment, View view) {
        rewordPromoDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final void m102788d0(RewordPromoDialogFragment rewordPromoDialogFragment, String str, View view) {
        Util util = Util.f118038a;
        Context contextRequireContext = rewordPromoDialogFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        if (util.m108594i(contextRequireContext, str)) {
            rewordPromoDialogFragment.m102789Z().mo101014a("REWORD_CLICK", TuplesKt.m150704a(MBridgeConstans.DYNAMIC_VIEW_WX_APP, str));
            rewordPromoDialogFragment.dismiss();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final AnalyticsImpl m102789Z() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public final DatabaseHelper m102790a0() {
        DatabaseHelper databaseHelper = this.databaseHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("databaseHelper");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0099  */
    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final String strM102746g;
        Bundle arguments = getArguments();
        if (arguments == null || (strM102746g = arguments.getString("PACKAGE_ID")) == null) {
            strM102746g = ReWord.f109353a.m102746g(m102790a0().mo101348b());
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        View viewInflate = requireActivity().getLayoutInflater().inflate(R.layout.f109232b, (ViewGroup) null, false);
        builder.setView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.f109220n);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f109219m);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        ImageButton imageButton = (ImageButton) viewFindViewById2;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.export.reword.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewordPromoDialogFragment.m102786b0(this.f109412b, view);
            }
        });
        ReWord reWord = ReWord.f109353a;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        if (reWord.m102751l(contextRequireContext)) {
            ViewExtensionsKt.m108795p(imageButton);
            button.setText(android.R.string.ok);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.export.reword.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RewordPromoDialogFragment.m102787c0(this.f109413b, view);
                }
            });
        } else {
            Util util = Util.f118038a;
            Context contextRequireContext2 = requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
            if (util.m108593h(contextRequireContext2, strM102746g, "content://" + strM102746g + ".info/app_version")) {
                ViewExtensionsKt.m108795p(imageButton);
                button.setText(android.R.string.ok);
                button.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.export.reword.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RewordPromoDialogFragment.m102787c0(this.f109413b, view);
                    }
                });
            } else {
                button.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.export.reword.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RewordPromoDialogFragment.m102788d0(this.f109414b, strM102746g, view);
                    }
                });
            }
        }
        m102789Z().mo101014a("REWORD_DIALOG", TuplesKt.m150704a(MBridgeConstans.DYNAMIC_VIEW_WX_APP, strM102746g));
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.m151743i(alertDialogCreate, "create(...)");
        alertDialogCreate.requestWindowFeature(1);
        Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return alertDialogCreate;
    }
}
