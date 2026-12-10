package com.kursx.smartbook.shared;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.entities.Region;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jo\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DialogBuilder;", "", "<init>", "()V", "Lcom/kursx/smartbook/common/RegionManager;", "regionManager", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/shared/UpdatesManager;", "updatesManager", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "donationPrice", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lkotlin/Function0;", "", "openPlayStore", "donate", "showUpdates", "h", "(Lcom/kursx/smartbook/common/RegionManager;Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/shared/UpdatesManager;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/prefs/Preferences;Ljava/lang/String;Lcom/kursx/smartbook/shared/PurchasesChecker;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "Lcom/afollestad/materialdialogs/MaterialDialog;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;)Lcom/afollestad/materialdialogs/MaterialDialog;", "", "messageResourceId", "titleResourceId", "e", "(Landroid/content/Context;II)Lcom/afollestad/materialdialogs/MaterialDialog;", PglCryptUtils.KEY_MESSAGE, "f", "(Landroid/content/Context;Ljava/lang/String;I)Lcom/afollestad/materialdialogs/MaterialDialog;", "l", "(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Unit;", "g", "(Landroid/content/Context;Ljava/lang/String;)Lcom/afollestad/materialdialogs/MaterialDialog;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DialogBuilder {

    /* JADX INFO: renamed from: a */
    public static final DialogBuilder f117290a = new DialogBuilder();

    private DialogBuilder() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m108230i(Function0 function0, View view) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m108231j(Preferences preferences, Function0 function0, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        preferences.m104932D(SBKey.GOOD_USER.f112599c, true);
        function0.invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m108232k(MaterialDialog materialDialog, Function0 function0, FragmentActivity fragmentActivity, UpdatesManager updatesManager, View view) {
        materialDialog.dismiss();
        function0.invoke();
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(fragmentActivity), null, null, new DialogBuilder$showAboutDialog$2$1$1(updatesManager, null), 3, null);
    }

    /* JADX INFO: renamed from: d */
    public final MaterialDialog m108233d(Context context) {
        Intrinsics.m151744j(context, "context");
        return new MaterialDialog(context, null, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public final MaterialDialog m108234e(Context context, int messageResourceId, int titleResourceId) {
        Intrinsics.m151744j(context, "context");
        String string = context.getString(messageResourceId);
        Intrinsics.m151743i(string, "getString(...)");
        return m108235f(context, string, titleResourceId);
    }

    /* JADX INFO: renamed from: f */
    public final MaterialDialog m108235f(Context context, String message, int titleResourceId) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(message, "message");
        return MaterialDialog.m43401q(MaterialDialog.m43400o(MaterialDialog.m43405y(m108233d(context), Integer.valueOf(titleResourceId), null, 2, null), null, message, null, 5, null), Integer.valueOf(R.string.f117621S), null, null, 6, null);
    }

    /* JADX INFO: renamed from: g */
    public final MaterialDialog m108236g(Context context, String message) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(message, "message");
        try {
            View viewInflate = View.inflate(context, R.layout.f117445d, null);
            ((TextView) viewInflate.findViewById(R.id.f117439w)).setText(message);
            return MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(m108233d(context), null, viewInflate, false, false, false, false, 57, null), Integer.valueOf(android.R.string.ok), null, null, 6, null);
        } catch (Exception e3) {
            LoggerKt.m108356c(e3, null, 2, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m108237h(RegionManager regionManager, final FragmentActivity activity, final UpdatesManager updatesManager, CoroutineScope coroutineScope, final Preferences prefs, String donationPrice, PurchasesChecker purchasesChecker, final Function0 openPlayStore, final Function0 donate, final Function0 showUpdates) {
        char c3;
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(updatesManager, "updatesManager");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(donationPrice, "donationPrice");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(openPlayStore, "openPlayStore");
        Intrinsics.m151744j(donate, "donate");
        Intrinsics.m151744j(showUpdates, "showUpdates");
        prefs.m104932D(SBKey.DEVELOPER_DIALOG.f112587c, true);
        View viewInflate = View.inflate(activity, R.layout.f117442a, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.f117426j);
        Intrinsics.m151741g(textView);
        textView.setText(ViewExtensionsKt.m108793n(textView, R.string.f117532I0) + " " + donationPrice);
        if (regionManager.mo101050a() == Region.Russia) {
            ViewExtensionsKt.m108797r(textView);
            c3 = 1;
        } else {
            c3 = 1;
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new DialogBuilder$showAboutDialog$1$1(purchasesChecker, textView, null), 3, null);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogBuilder.m108230i(donate, view);
            }
        });
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String string = activity.getString(R.string.f117602P7);
        Intrinsics.m151743i(string, "getString(...)");
        String strM101036h = ContextExtensionsKt.m101036h(activity);
        String strValueOf = String.valueOf(ContextExtensionsKt.m101035g(activity));
        Object[] objArr = new Object[2];
        objArr[0] = strM101036h;
        objArr[c3] = strValueOf;
        String str = String.format(string, Arrays.copyOf(objArr, 2));
        Intrinsics.m151743i(str, "format(...)");
        final MaterialDialog materialDialogM43403v = MaterialDialog.m43403v(MaterialDialog.m43401q(DialogCustomViewExtKt.m43438b(m108233d(activity), null, viewInflate, true, false, false, false, 57, null), Integer.valueOf(R.string.f117501E5), null, new Function1() { // from class: com.kursx.smartbook.shared.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DialogBuilder.m108231j(prefs, openPlayStore, (MaterialDialog) obj);
            }
        }, 2, null), Integer.valueOf(android.R.string.ok), null, null, 6, null);
        materialDialogM43403v.show();
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new UnderlineSpan(), 0, str.length(), 0);
        Intrinsics.m151741g(viewInflate);
        View viewM108791l = ViewExtensionsKt.m108791l(viewInflate, R.id.f117417a);
        Intrinsics.m151742h(viewM108791l, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewM108791l;
        textView2.setText(spannableString, TextView.BufferType.SPANNABLE);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogBuilder.m108232k(materialDialogM43403v, showUpdates, activity, updatesManager, view);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final Unit m108238l(Context context, String message) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(message, "message");
        try {
            MaterialDialog materialDialogM108236g = m108236g(context, message);
            if (materialDialogM108236g == null) {
                return null;
            }
            materialDialogM108236g.show();
            return Unit.f175455a;
        } catch (Throwable th) {
            LoggerKt.m108356c(th, null, 2, null);
            return null;
        }
    }
}
