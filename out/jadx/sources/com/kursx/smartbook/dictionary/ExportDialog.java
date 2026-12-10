package com.kursx.smartbook.dictionary;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.gson.Gson;
import com.json.C13832nb;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.anki.AnkiExport;
import com.kursx.smartbook.export.anki.DeckType;
import com.kursx.smartbook.export.databinding.FragmentExportBinding;
import com.kursx.smartbook.export.reword.ReWord;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.export.reword.RewordPromoDialogFragment;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.SharedViewModel;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR(\u0010m\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bf\u0010g\u0012\u0004\bl\u0010\u0003\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001b\u0010s\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010p\u001a\u0004\bv\u0010w¨\u0006y"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/ExportDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Lcom/kursx/smartbook/db/SynchronizationApp;", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "", "v0", "(Lcom/kursx/smartbook/db/SynchronizationApp;)V", "Landroid/view/View;", "mView", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/export/databinding/FragmentExportBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "n0", "()Lcom/kursx/smartbook/export/databinding/FragmentExportBinding;", "binding", "Lcom/kursx/smartbook/dictionary/SDSynchronization;", "i", "Lcom/kursx/smartbook/dictionary/SDSynchronization;", "r0", "()Lcom/kursx/smartbook/dictionary/SDSynchronization;", "setSdSynchronization", "(Lcom/kursx/smartbook/dictionary/SDSynchronization;)V", "sdSynchronization", "Lcom/kursx/smartbook/db/DatabaseHelper;", "j", "Lcom/kursx/smartbook/db/DatabaseHelper;", "getDatabaseHelper", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDatabaseHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "databaseHelper", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "o0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "l", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "l0", "()Lcom/kursx/smartbook/export/anki/AnkiApi;", "setAnkiApi", "(Lcom/kursx/smartbook/export/anki/AnkiApi;)V", "ankiApi", "Lcom/kursx/smartbook/export/reword/ReWordDao;", "m", "Lcom/kursx/smartbook/export/reword/ReWordDao;", "getReWordDao", "()Lcom/kursx/smartbook/export/reword/ReWordDao;", "setReWordDao", "(Lcom/kursx/smartbook/export/reword/ReWordDao;)V", "reWordDao", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", C13832nb.f102296q, "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "q0", "()Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "setSbWordsDao", "(Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;)V", "sbWordsDao", "Lcom/kursx/smartbook/export/anki/AnkiExport;", "o", "Lcom/kursx/smartbook/export/anki/AnkiExport;", "m0", "()Lcom/kursx/smartbook/export/anki/AnkiExport;", "setAnkiExport", "(Lcom/kursx/smartbook/export/anki/AnkiExport;)V", "ankiExport", "Lcom/kursx/smartbook/shared/PurchasesChecker;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/db/dao/WordSelector;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/db/dao/WordSelector;", "u0", "()Lcom/kursx/smartbook/db/dao/WordSelector;", "setWordSelector", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "wordSelector", "Lcom/kursx/smartbook/shared/routing/Router;", "r", "Lcom/kursx/smartbook/shared/routing/Router;", "p0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lkotlinx/coroutines/CoroutineScope;", "s", "Lkotlinx/coroutines/CoroutineScope;", "getApplicationScope", "()Lkotlinx/coroutines/CoroutineScope;", "setApplicationScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "getApplicationScope$annotations", "applicationScope", "Lcom/kursx/smartbook/shared/SharedViewModel;", "t", "Lkotlin/Lazy;", "t0", "()Lcom/kursx/smartbook/shared/SharedViewModel;", "sharedViewModel", "Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "u", "s0", "()Lcom/kursx/smartbook/shared/dto/DictionaryOrderAndFiltersDto;", "settings", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ExportDialog extends Hilt_ExportDialog {

    /* JADX INFO: renamed from: v */
    static final /* synthetic */ KProperty[] f108567v = {Reflection.m151775j(new PropertyReference1Impl(ExportDialog.class, "binding", "getBinding()Lcom/kursx/smartbook/export/databinding/FragmentExportBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public SDSynchronization sdSynchronization;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public AnkiApi ankiApi;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ReWordDao reWordDao;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public SBWordsDao sbWordsDao;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public AnkiExport ankiExport;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public WordSelector wordSelector;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public CoroutineScope applicationScope;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Lazy sharedViewModel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Lazy settings;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f108582a;

        static {
            int[] iArr = new int[SynchronizationApp.values().length];
            try {
                iArr[SynchronizationApp.ReWord.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SynchronizationApp.Anki.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SynchronizationApp.SmartDictionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f108582a = iArr;
        }
    }

    public ExportDialog() {
        super(com.kursx.smartbook.export.R.layout.f109231a);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<ExportDialog, FragmentExportBinding>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentExportBinding.m102717a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        final Function0 function0 = null;
        this.sharedViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(SharedViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.settings = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.dictionary.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExportDialog.m102174I0(this.f109019b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final void m102166A0(ExportDialog exportDialog, View view) {
        Router.DefaultImpls.m108935d(exportDialog.m102199p0(), new Router.BottomSheet.WordsExport("Reword", exportDialog.m102188s0()), null, 2, null);
        exportDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final void m102167B0(ExportDialog exportDialog, View view) {
        Router.DefaultImpls.m108935d(exportDialog.m102199p0(), new Router.BottomSheet.WordsExport("Anki", exportDialog.m102188s0()), null, 2, null);
        exportDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final void m102168C0(ExportDialog exportDialog, View view) {
        Router.DefaultImpls.m108935d(exportDialog.m102199p0(), new Router.BottomSheet.WordsExport("Txt", exportDialog.m102188s0()), null, 2, null);
        exportDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final void m102169D0(ExportDialog exportDialog, View view) {
        Router.DefaultImpls.m108935d(exportDialog.m102199p0(), new Router.BottomSheet.WordsExport("Csv", exportDialog.m102188s0()), null, 2, null);
        exportDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final void m102170E0(ExportDialog exportDialog, CompoundButton compoundButton, boolean z2) {
        exportDialog.m102198o0().m104963z(KeyValue.INSTANCE.m104908h(), z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public static final void m102171F0(ExportDialog exportDialog, CompoundButton compoundButton, boolean z2) {
        exportDialog.m102198o0().m104963z(KeyValue.INSTANCE.m104906f(), z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x0251  */
    /* JADX WARN: Code duplicated, block: B:74:0x0298  */
    /* JADX WARN: Code duplicated, block: B:80:0x02af  */
    /* JADX INFO: renamed from: G0 */
    public static final void m102172G0(final ExportDialog exportDialog, View view) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        exportDialog.m102202u0().mo101476f();
        DropDown deck = exportDialog.m102187n0().f109288h;
        Intrinsics.m151743i(deck, "deck");
        ViewExtensionsKt.m108795p(deck);
        DropDown model = exportDialog.m102187n0().f109291k;
        Intrinsics.m151743i(model, "model");
        ViewExtensionsKt.m108795p(model);
        LinearLayout exportRadio = exportDialog.m102187n0().f109289i;
        Intrinsics.m151743i(exportRadio, "exportRadio");
        ViewExtensionsKt.m108795p(exportRadio);
        SwitchCompat smartDictionarySelection = exportDialog.m102187n0().f109301u;
        Intrinsics.m151743i(smartDictionarySelection, "smartDictionarySelection");
        ViewExtensionsKt.m108795p(smartDictionarySelection);
        SwitchCompat rewordColors = exportDialog.m102187n0().f109293m;
        Intrinsics.m151743i(rewordColors, "rewordColors");
        ViewExtensionsKt.m108795p(rewordColors);
        exportDialog.m102187n0().f109295o.setSelected(false);
        exportDialog.m102187n0().f109285e.setSelected(false);
        exportDialog.m102187n0().f109296p.setSelected(false);
        exportDialog.m102187n0().f109297q.setSelected(false);
        exportDialog.m102187n0().f109292l.setChecked(false);
        exportDialog.m102187n0().f109282b.setChecked(false);
        exportDialog.m102187n0().f109300t.setChecked(false);
        exportDialog.m102187n0().f109299s.setChecked(false);
        Iterator it = exportDialog.getChildFragmentManager().m30943B0().iterator();
        while (it.hasNext()) {
            exportDialog.getChildFragmentManager().m31024q().mo30765r((Fragment) it.next()).mo30758j();
        }
        exportDialog.m102202u0().mo101476f();
        int id = view.getId();
        if (id == com.kursx.smartbook.export.R.id.f109217k) {
            ReWord reWord = ReWord.f109353a;
            Context contextRequireContext = exportDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            if (!reWord.m102751l(contextRequireContext)) {
                RewordPromoDialogFragment.Companion companion = RewordPromoDialogFragment.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = exportDialog.requireActivity();
                Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                RewordPromoDialogFragment.Companion.m102791b(companion, (AppCompatActivity) fragmentActivityRequireActivity, exportDialog.m102198o0(), null, 4, null);
                exportDialog.m102190v0(SynchronizationApp.SmartBook);
                return;
            }
            exportDialog.m102187n0().f109295o.setSelected(true);
            exportDialog.m102187n0().f109292l.setChecked(true);
            Preferences preferencesM102198o0 = exportDialog.m102198o0();
            SBKey.SYNCHRONIZATION synchronization = SBKey.SYNCHRONIZATION.f112724c;
            int iM104944e = preferencesM102198o0.m104944e(synchronization, 0);
            SynchronizationApp synchronizationApp = SynchronizationApp.ReWord;
            if (iM104944e != synchronizationApp.getId()) {
                exportDialog.m102198o0().m104929A(synchronization, synchronizationApp.getId());
                exportDialog.m102189t0().m108452h();
            }
            SwitchCompat rewordColors2 = exportDialog.m102187n0().f109293m;
            Intrinsics.m151743i(rewordColors2, "rewordColors");
            ViewExtensionsKt.m108797r(rewordColors2);
            return;
        }
        if (id != com.kursx.smartbook.export.R.id.f109207a) {
            if (id != com.kursx.smartbook.export.R.id.f109227u) {
                exportDialog.m102187n0().f109296p.setSelected(true);
                exportDialog.m102187n0().f109299s.setChecked(true);
                LinearLayout exportRadio2 = exportDialog.m102187n0().f109289i;
                Intrinsics.m151743i(exportRadio2, "exportRadio");
                ViewExtensionsKt.m108797r(exportRadio2);
                Preferences preferencesM102198o1 = exportDialog.m102198o0();
                SBKey.SYNCHRONIZATION synchronization2 = SBKey.SYNCHRONIZATION.f112724c;
                int iM104944e2 = preferencesM102198o1.m104944e(synchronization2, 0);
                SynchronizationApp synchronizationApp2 = SynchronizationApp.SmartBook;
                if (iM104944e2 != synchronizationApp2.getId()) {
                    exportDialog.m102198o0().m104929A(synchronization2, synchronizationApp2.getId());
                    exportDialog.m102189t0().m108452h();
                    return;
                }
                return;
            }
            exportDialog.m102187n0().f109297q.setSelected(true);
            exportDialog.m102187n0().f109300t.setChecked(true);
            Preferences preferencesM102198o2 = exportDialog.m102198o0();
            SBKey.SYNCHRONIZATION synchronization3 = SBKey.SYNCHRONIZATION.f112724c;
            int iM104944e3 = preferencesM102198o2.m104944e(synchronization3, 0);
            SynchronizationApp synchronizationApp3 = SynchronizationApp.SmartDictionary;
            if (iM104944e3 != synchronizationApp3.getId()) {
                exportDialog.m102198o0().m104929A(synchronization3, synchronizationApp3.getId());
                exportDialog.m102189t0().m108452h();
            }
            if (exportDialog.m102200q0().m101507H() > 0) {
                SwitchCompat smartDictionarySelection2 = exportDialog.m102187n0().f109301u;
                Intrinsics.m151743i(smartDictionarySelection2, "smartDictionarySelection");
                ViewExtensionsKt.m108797r(smartDictionarySelection2);
                return;
            }
            return;
        }
        PurchasesChecker purchasesCheckerM102195d = exportDialog.m102195d();
        Profile profile = purchasesCheckerM102195d.getProfile();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesCheckerM102195d.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM102195d)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerM102195d.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM102195d)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerM102195d.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM102195d)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerM102195d.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM102195d)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2) {
            z3 = true;
        } else {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesCheckerM102195d.mo108407f().m108431m()) {
                z5 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerM102195d.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM102195d)).booleanValue() || ((Boolean) purchasesCheckerM102195d.mo108403b().m108259n(product5).invoke(purchasesCheckerM102195d)).booleanValue()) {
                    z5 = true;
                } else {
                    final Profile profile2 = purchasesCheckerM102195d.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM102195d)).booleanValue()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
            }
            if (z5) {
                z3 = true;
            } else {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesCheckerM102195d.mo108407f().m108431m()) {
                    z6 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerM102195d.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM102195d)).booleanValue() || ((Boolean) purchasesCheckerM102195d.mo108403b().m108259n(product7).invoke(purchasesCheckerM102195d)).booleanValue()) {
                        z6 = true;
                    } else {
                        final Profile profile3 = purchasesCheckerM102195d.getProfile();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM102195d)).booleanValue()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                }
                if (z6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (!z3) {
            PurchasesChecker purchasesCheckerM102195d2 = exportDialog.m102195d();
            final Product product8 = Product.EXPORT;
            if (product8 == Product.OFFLINE && purchasesCheckerM102195d2.mo108407f().m108431m()) {
                z4 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b7 = purchasesCheckerM102195d2.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM102195d2)).booleanValue() || ((Boolean) purchasesCheckerM102195d2.mo108403b().m108259n(product8).invoke(purchasesCheckerM102195d2)).booleanValue()) {
                    z4 = true;
                } else {
                    final Profile profile4 = purchasesCheckerM102195d2.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.ExportDialog$onViewCreated$lambda$9$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM102195d2)).booleanValue()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (!z4) {
                Router.DefaultImpls.m108934c(exportDialog.m102199p0(), new DestinationActivity.Store(product8), null, false, false, null, 30, null);
                exportDialog.m102190v0(SynchronizationApp.SmartBook);
                return;
            }
        }
        if (!exportDialog.m102196l0().m102685r()) {
            Context contextRequireContext2 = exportDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
            ContextExtensionsKt.m101033e(contextRequireContext2, com.kursx.smartbook.shared.R.string.f117814n, 0, 2, null);
            exportDialog.m102190v0(SynchronizationApp.SmartBook);
            return;
        }
        AnkiApi ankiApiM102196l0 = exportDialog.m102196l0();
        Context contextRequireContext3 = exportDialog.requireContext();
        Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
        if (ankiApiM102196l0.m102688u(contextRequireContext3)) {
            AnkiApi ankiApiM102196l1 = exportDialog.m102196l0();
            FragmentActivity fragmentActivityRequireActivity2 = exportDialog.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity2, "requireActivity(...)");
            ankiApiM102196l1.m102687t(fragmentActivityRequireActivity2);
            exportDialog.m102190v0(SynchronizationApp.SmartBook);
            return;
        }
        Object objM102679l = exportDialog.m102196l0().m102679l();
        if (Result.m150690g(objM102679l)) {
            objM102679l = null;
        }
        Map map = (Map) objM102679l;
        if (!(map == null || map.isEmpty())) {
            Object objM102686s = exportDialog.m102196l0().m102686s();
            if ((Result.m150690g(objM102686s) ? null : objM102686s) == null) {
                exportDialog.m102196l0().m102673f((DeckType) CollectionsKt.m151148u0(DeckType.INSTANCE.m102715a()), new Function1() { // from class: com.kursx.smartbook.dictionary.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ExportDialog.m102173H0(this.f109020b, (String) obj);
                    }
                });
                exportDialog.m102190v0(SynchronizationApp.SmartBook);
                return;
            }
            exportDialog.m102187n0().f109285e.setSelected(true);
            exportDialog.m102187n0().f109282b.setChecked(true);
            DropDown deck2 = exportDialog.m102187n0().f109288h;
            Intrinsics.m151743i(deck2, "deck");
            ViewExtensionsKt.m108797r(deck2);
            DropDown model2 = exportDialog.m102187n0().f109291k;
            Intrinsics.m151743i(model2, "model");
            ViewExtensionsKt.m108797r(model2);
            AnkiExport ankiExportM102197m0 = exportDialog.m102197m0();
            Context contextRequireContext4 = exportDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext4, "requireContext(...)");
            ankiExportM102197m0.m102698c(contextRequireContext4, exportDialog.m102187n0());
            Preferences preferencesM102198o3 = exportDialog.m102198o0();
            SBKey.SYNCHRONIZATION synchronization4 = SBKey.SYNCHRONIZATION.f112724c;
            int iM104944e4 = preferencesM102198o3.m104944e(synchronization4, 0);
            SynchronizationApp synchronizationApp4 = SynchronizationApp.Anki;
            if (iM104944e4 != synchronizationApp4.getId()) {
                exportDialog.m102198o0().m104929A(synchronization4, synchronizationApp4.getId());
                exportDialog.m102189t0().m108452h();
                return;
            }
            return;
        }
        Object objM102679l2 = exportDialog.m102196l0().m102679l();
        if (Result.m150691i(objM102679l2)) {
            Map map2 = (Map) objM102679l2;
            if (map2.isEmpty()) {
                Object objM102671a = exportDialog.m102196l0().m102671a();
                Throwable thM150688e = Result.m150688e(objM102671a);
                if (thM150688e != null) {
                    Toast.makeText(exportDialog.requireContext(), "Decks creating error: " + thM150688e.getClass().getSimpleName() + " " + thM150688e.getMessage(), 0).show();
                }
                if (Result.m150691i(objM102671a)) {
                    ((Number) objM102671a).longValue();
                    Toast.makeText(exportDialog.requireContext(), "Smart Book deck added. Retry", 0).show();
                }
                Result.m150684a(objM102671a);
            } else {
                Toast.makeText(exportDialog.requireContext(), "Decks access error: (" + exportDialog.m102198o0().m104945f(SBKey.ANKI_DECK.f112569c, -1L) + "). Decks: " + new Gson().m87090v(map2), 0).show();
            }
        }
        Throwable thM150688e2 = Result.m150688e(objM102679l2);
        if (thM150688e2 != null) {
            Toast.makeText(exportDialog.requireContext(), "Decks access error: " + thM150688e2.getClass().getSimpleName() + " " + thM150688e2.getMessage(), 0).show();
        }
        exportDialog.m102190v0(SynchronizationApp.SmartBook);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public static final Unit m102173H0(ExportDialog exportDialog, String error) {
        Intrinsics.m151744j(error, "error");
        Toast.makeText(exportDialog.requireContext(), error, 0).show();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public static final DictionaryOrderAndFiltersDto m102174I0(ExportDialog exportDialog) {
        Parcelable parcelable;
        Bundle bundleRequireArguments = exportDialog.requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) bundleRequireArguments.getParcelable("SETTINGS_EXTRA", DictionaryOrderAndFiltersDto.class);
        } else {
            Parcelable parcelable2 = bundleRequireArguments.getParcelable("SETTINGS_EXTRA");
            if (!(parcelable2 instanceof DictionaryOrderAndFiltersDto)) {
                parcelable2 = null;
            }
            parcelable = (DictionaryOrderAndFiltersDto) parcelable2;
        }
        if (parcelable != null) {
            return (DictionaryOrderAndFiltersDto) parcelable;
        }
        throw new IllegalArgumentException("No parcelable value found for key: SETTINGS_EXTRA");
    }

    /* JADX INFO: renamed from: n0 */
    private final FragmentExportBinding m102187n0() {
        return (FragmentExportBinding) this.binding.getValue(this, f108567v[0]);
    }

    /* JADX INFO: renamed from: s0 */
    private final DictionaryOrderAndFiltersDto m102188s0() {
        return (DictionaryOrderAndFiltersDto) this.settings.getValue();
    }

    /* JADX INFO: renamed from: t0 */
    private final SharedViewModel m102189t0() {
        return (SharedViewModel) this.sharedViewModel.getValue();
    }

    /* JADX INFO: renamed from: v0 */
    private final void m102190v0(SynchronizationApp app2) {
        int i3 = WhenMappings.f108582a[app2.ordinal()];
        if (i3 == 1) {
            m102187n0().f109292l.performClick();
            return;
        }
        if (i3 == 2) {
            m102187n0().f109282b.performClick();
        } else if (i3 != 3) {
            m102187n0().f109299s.performClick();
        } else {
            m102187n0().f109300t.performClick();
        }
    }

    /* JADX INFO: renamed from: w0 */
    static /* synthetic */ void m102191w0(ExportDialog exportDialog, SynchronizationApp synchronizationApp, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            synchronizationApp = SynchronizationModule.f108744a.m102270a(exportDialog.m102198o0(), exportDialog.m102201r0());
        }
        exportDialog.m102190v0(synchronizationApp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final void m102192x0(ExportDialog exportDialog, View view) {
        exportDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static final void m102193y0(final ExportDialog exportDialog, View view) {
        FragmentActivity fragmentActivityRequireActivity = exportDialog.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        ActivityExtensionsKt.m108695b(fragmentActivityRequireActivity, new ExportDialog$onViewCreated$4$1(exportDialog, null), new Function1() { // from class: com.kursx.smartbook.dictionary.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExportDialog.m102194z0(this.f109021b, (Result) obj);
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final Unit m102194z0(ExportDialog exportDialog, Result result) throws Throwable {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            Context contextRequireContext = exportDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            ContextExtensionsKt.m101033e(contextRequireContext, com.kursx.smartbook.shared.R.string.f117711b7, 0, 2, null);
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e == null) {
            return Unit.f175455a;
        }
        throw thM150688e;
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m102195d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final AnkiApi m102196l0() {
        AnkiApi ankiApi = this.ankiApi;
        if (ankiApi != null) {
            return ankiApi;
        }
        Intrinsics.m151734B("ankiApi");
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final AnkiExport m102197m0() {
        AnkiExport ankiExport = this.ankiExport;
        if (ankiExport != null) {
            return ankiExport;
        }
        Intrinsics.m151734B("ankiExport");
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public final Preferences m102198o0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View mView, Bundle savedInstanceState) {
        Intrinsics.m151744j(mView, "mView");
        m102187n0().f109286f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportDialog.m102192x0(this.f109022b, view);
            }
        });
        SwitchCompat switchCompat = m102187n0().f109301u;
        Preferences preferencesM102198o0 = m102198o0();
        KeyValue.Companion companion = KeyValue.INSTANCE;
        switchCompat.setChecked(preferencesM102198o0.m104949j(companion.m104908h()));
        m102187n0().f109301u.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.dictionary.y
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                ExportDialog.m102170E0(this.f109023a, compoundButton, z2);
            }
        });
        m102187n0().f109293m.setChecked(m102198o0().m104949j(companion.m104906f()));
        m102187n0().f109293m.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.dictionary.z
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                ExportDialog.m102171F0(this.f109024a, compoundButton, z2);
            }
        });
        m102187n0().f109298r.setText(getString(com.kursx.smartbook.shared.R.string.f117831o7, getString(com.kursx.smartbook.shared.R.string.f117839p6)));
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportDialog.m102172G0(this.f108746b, view);
            }
        };
        m102187n0().f109282b.setOnClickListener(onClickListener);
        m102187n0().f109292l.setOnClickListener(onClickListener);
        m102187n0().f109299s.setOnClickListener(onClickListener);
        m102187n0().f109300t.setOnClickListener(onClickListener);
        m102187n0().f109298r.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportDialog.m102193y0(this.f108784b, view);
            }
        });
        m102187n0().f109294n.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportDialog.m102166A0(this.f108787b, view);
            }
        });
        m102187n0().f109283c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportDialog.m102167B0(this.f108790b, view);
            }
        });
        m102187n0().f109303w.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportDialog.m102168C0(this.f108854b, view);
            }
        });
        m102187n0().f109287g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportDialog.m102169D0(this.f108945b, view);
            }
        });
        if (!m102196l0().m102685r()) {
            Button ankiExport = m102187n0().f109283c;
            Intrinsics.m151743i(ankiExport, "ankiExport");
            ViewExtensionsKt.m108795p(ankiExport);
        }
        ReWord reWord = ReWord.f109353a;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        if (!reWord.m102751l(contextRequireContext)) {
            Button rewordExport = m102187n0().f109294n;
            Intrinsics.m151743i(rewordExport, "rewordExport");
            ViewExtensionsKt.m108795p(rewordExport);
        }
        Util util = Util.f118038a;
        Context contextRequireContext2 = requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
        if (util.m108593h(contextRequireContext2, "kurs.englishteacher", "content://kurs.englishteacher/version")) {
            LinearLayout sdLayout = m102187n0().f109297q;
            Intrinsics.m151743i(sdLayout, "sdLayout");
            ViewExtensionsKt.m108797r(sdLayout);
            Button sdSynchronization = m102187n0().f109298r;
            Intrinsics.m151743i(sdSynchronization, "sdSynchronization");
            ViewExtensionsKt.m108797r(sdSynchronization);
        }
        m102191w0(this, null, 1, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final Router m102199p0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    public final SBWordsDao m102200q0() {
        SBWordsDao sBWordsDao = this.sbWordsDao;
        if (sBWordsDao != null) {
            return sBWordsDao;
        }
        Intrinsics.m151734B("sbWordsDao");
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public final SDSynchronization m102201r0() {
        SDSynchronization sDSynchronization = this.sdSynchronization;
        if (sDSynchronization != null) {
            return sDSynchronization;
        }
        Intrinsics.m151734B("sdSynchronization");
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public final WordSelector m102202u0() {
        WordSelector wordSelector = this.wordSelector;
        if (wordSelector != null) {
            return wordSelector;
        }
        Intrinsics.m151734B("wordSelector");
        return null;
    }
}
