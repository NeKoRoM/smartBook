package com.kursx.smartbook.imports;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.p005ui.platform.ComposeView;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import com.json.C13832nb;
import com.kursx.smartbook.common.files.FileChooserContract;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00040\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u00040\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006^"}, m150671d2 = {"Lcom/kursx/smartbook/imports/BookImportsDialog;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "dismiss", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/compose/ui/platform/ComposeView;", "o0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "h", "Landroidx/activity/result/ActivityResultLauncher;", "fileChooser", "i", "txtChooser", "Lcom/kursx/smartbook/shared/PdfDialog;", "j", "Lcom/kursx/smartbook/shared/PdfDialog;", "j0", "()Lcom/kursx/smartbook/shared/PdfDialog;", "setPdfDialog", "(Lcom/kursx/smartbook/shared/PdfDialog;)V", "pdfDialog", "Lcom/kursx/smartbook/shared/routing/Router;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/routing/Router;", "n0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "l", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "l0", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "m", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "g0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/FileSystemStateManager;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/FileSystemStateManager;", "i0", "()Lcom/kursx/smartbook/shared/FileSystemStateManager;", "setFileSystemStateManager", "(Lcom/kursx/smartbook/shared/FileSystemStateManager;)V", "fileSystemStateManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "o", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/prefs/Preferences;", "k0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "m0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/server/Backends;", "r", "Lcom/kursx/smartbook/server/Backends;", "h0", "()Lcom/kursx/smartbook/server/Backends;", "setBackends", "(Lcom/kursx/smartbook/server/Backends;)V", "backends", "imports_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class BookImportsDialog extends Hilt_BookImportsDialog {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ActivityResultLauncher fileChooser;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ActivityResultLauncher txtChooser;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public PdfDialog pdfDialog;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FileSystemStateManager fileSystemStateManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Backends backends;

    public BookImportsDialog() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new FileChooserContract(null, 1, null), new ActivityResultCallback() { // from class: com.kursx.smartbook.imports.a
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BookImportsDialog.m103608f0(this.f110594b, (Uri) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.fileChooser = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new FileChooserContract("text/plain"), new ActivityResultCallback() { // from class: com.kursx.smartbook.imports.b
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BookImportsDialog.m103615v0(this.f110595b, (Uri) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.txtChooser = activityResultLauncherRegisterForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismiss() {
        getParentFragmentManager().m31024q().mo30765r(this).mo30758j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final void m103608f0(BookImportsDialog bookImportsDialog, Uri uri) {
        if (uri != null) {
            Router.DefaultImpls.m108934c(bookImportsDialog.m103624n0(), DestinationActivity.Load.f117281b, null, false, false, uri, 14, null);
            bookImportsDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final Unit m103609p0(BookImportsDialog bookImportsDialog) {
        bookImportsDialog.m103619i0().m108287f();
        bookImportsDialog.m103624n0().mo104096a(bookImportsDialog.m103623m0().m108300j(bookImportsDialog.m103618h0().m106045n(), bookImportsDialog.m103616d(), bookImportsDialog.m103621k0()), 1);
        bookImportsDialog.m103617g0().mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "smart-book"));
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Unit m103610q0(BookImportsDialog bookImportsDialog) {
        String str;
        String str2 = (String) CollectionsKt.m151152w0(Preferences.m104928r(bookImportsDialog.m103621k0(), SBKey.PREFERRED_LANGUAGES.f112642c, null, 2, null));
        if (ArraysKt.m150978h0(LanguageStorage.INSTANCE.m108351b(), str2)) {
            str = "https://gutenberg.org/browse/languages/" + str2;
        } else {
            str = "https://gutenberg.org";
        }
        Router.DefaultImpls.m108933b(bookImportsDialog.m103624n0(), str, null, 2, null);
        bookImportsDialog.m103617g0().mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "gutenberg"));
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Unit m103611r0(BookImportsDialog bookImportsDialog) {
        bookImportsDialog.m103617g0().mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "royallib"));
        Router.DefaultImpls.m108933b(bookImportsDialog.m103624n0(), "https://royallib.com", null, 2, null);
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final Unit m103612s0(BookImportsDialog bookImportsDialog) {
        bookImportsDialog.m103617g0().mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "manybooks"));
        Router.DefaultImpls.m108933b(bookImportsDialog.m103624n0(), "https://manybooks.net", null, 2, null);
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final Unit m103613t0(BookImportsDialog bookImportsDialog) {
        bookImportsDialog.m103617g0().mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "samolit"));
        Router.DefaultImpls.m108933b(bookImportsDialog.m103624n0(), "https://samolit.com", null, 2, null);
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final Unit m103614u0(BookImportsDialog bookImportsDialog) {
        bookImportsDialog.m103617g0().mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "z-lib"));
        Router.DefaultImpls.m108933b(bookImportsDialog.m103624n0(), "https://z-lib.io/", null, 2, null);
        bookImportsDialog.dismiss();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final void m103615v0(BookImportsDialog bookImportsDialog, Uri uri) {
        if (uri != null) {
            Router.DefaultImpls.m108934c(bookImportsDialog.m103624n0(), DestinationActivity.Load.f117281b, null, false, false, uri, 14, null);
            bookImportsDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m103616d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final AnalyticsImpl m103617g0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final Backends m103618h0() {
        Backends backends = this.backends;
        if (backends != null) {
            return backends;
        }
        Intrinsics.m151734B("backends");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final FileSystemStateManager m103619i0() {
        FileSystemStateManager fileSystemStateManager = this.fileSystemStateManager;
        if (fileSystemStateManager != null) {
            return fileSystemStateManager;
        }
        Intrinsics.m151734B("fileSystemStateManager");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final PdfDialog m103620j0() {
        PdfDialog pdfDialog = this.pdfDialog;
        if (pdfDialog != null) {
            return pdfDialog;
        }
        Intrinsics.m151734B("pdfDialog");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final Preferences m103621k0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final RegionManagerImpl m103622l0() {
        RegionManagerImpl regionManagerImpl = this.regionManager;
        if (regionManagerImpl != null) {
            return regionManagerImpl;
        }
        Intrinsics.m151734B("regionManager");
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final FirebaseRemoteConfig m103623m0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final Router m103624n0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("smart-book.net", new Function0() { // from class: com.kursx.smartbook.imports.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookImportsDialog.m103609p0(this.f110596b);
            }
        });
        linkedHashMap.put("gutenberg.org", new Function0() { // from class: com.kursx.smartbook.imports.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookImportsDialog.m103610q0(this.f110597b);
            }
        });
        if (m103622l0().m108433o() && !m103622l0().m108431m()) {
            linkedHashMap.put("royallib.com", new Function0() { // from class: com.kursx.smartbook.imports.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookImportsDialog.m103611r0(this.f110598b);
                }
            });
        }
        linkedHashMap.put("manybooks.net", new Function0() { // from class: com.kursx.smartbook.imports.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookImportsDialog.m103612s0(this.f110599b);
            }
        });
        if (m103622l0().m108430j()) {
            linkedHashMap.put("samolit.com", new Function0() { // from class: com.kursx.smartbook.imports.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BookImportsDialog.m103613t0(this.f110600b);
                }
            });
        }
        linkedHashMap.put("z-lib.io", new Function0() { // from class: com.kursx.smartbook.imports.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BookImportsDialog.m103614u0(this.f110601b);
            }
        });
        composeView.setContent(ComposableLambdaKt.m16514c(-729076078, true, new BookImportsDialog$onCreateView$1$7(linkedHashMap, this)));
        return composeView;
    }
}
