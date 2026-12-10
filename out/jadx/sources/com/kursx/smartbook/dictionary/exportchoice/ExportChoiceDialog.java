package com.kursx.smartbook.dictionary.exportchoice;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.input.DialogInputExtKt;
import com.json.C13832nb;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.dictionary.R;
import com.kursx.smartbook.dictionary.databinding.BottomSheetExportChoiceBinding;
import com.kursx.smartbook.dictionary.exportchoice.adapters.ExportChoiceAdapter;
import com.kursx.smartbook.export.Export;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.reword.ReWord;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J!\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u0010ER\u001e\u0010K\u001a\n H*\u0004\u0018\u00010G0G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "o0", "initToolbar", "q0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/dictionary/databinding/BottomSheetExportChoiceBinding;", "h", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "i0", "()Lcom/kursx/smartbook/dictionary/databinding/BottomSheetExportChoiceBinding;", "binding", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "i", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/routing/Router;", "j", "Lcom/kursx/smartbook/shared/routing/Router;", "k0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/export/anki/AnkiApi;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/export/anki/AnkiApi;", "h0", "()Lcom/kursx/smartbook/export/anki/AnkiApi;", "setAnkiApi", "(Lcom/kursx/smartbook/export/anki/AnkiApi;)V", "ankiApi", "Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lcom/kursx/smartbook/prefs/Preferences;", "j0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceType;", "m", "Lkotlin/Lazy;", "l0", "()Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceType;", "type", "Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel$Factory;", C13832nb.f102296q, "Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel$Factory;", "n0", "()Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel$Factory;", "setViewModelFactory", "(Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel$Factory;)V", "viewModelFactory", "Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel;", "o", "m0", "()Lcom/kursx/smartbook/dictionary/exportchoice/ExportChoiceViewModel;", "viewModel", "", "kotlin.jvm.PlatformType", TtmlNode.TAG_P, "Ljava/lang/String;", "encoding", CampaignEx.JSON_KEY_AD_Q, "Companion", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ExportChoiceDialog extends Hilt_ExportChoiceDialog {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public AnkiApi ankiApi;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy type;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ExportChoiceViewModel.Factory viewModelFactory;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private String encoding;

    /* JADX INFO: renamed from: r */
    static final /* synthetic */ KProperty[] f108856r = {Reflection.m151775j(new PropertyReference1Impl(ExportChoiceDialog.class, "binding", "getBinding()Lcom/kursx/smartbook/dictionary/databinding/BottomSheetExportChoiceBinding;", 0))};

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f108866a;

        static {
            int[] iArr = new int[ExportChoiceType.values().length];
            try {
                iArr[ExportChoiceType.Txt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportChoiceType.Csv.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportChoiceType.Anki.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExportChoiceType.Reword.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f108866a = iArr;
        }
    }

    public ExportChoiceDialog() {
        super(R.layout.f108678a);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<ExportChoiceDialog, BottomSheetExportChoiceBinding>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return BottomSheetExportChoiceBinding.m102307a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.type = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.dictionary.exportchoice.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExportChoiceDialog.m102340v0(this.f108938b);
            }
        });
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.dictionary.exportchoice.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExportChoiceDialog.m102341w0(this.f108939b);
            }
        });
        this.encoding = Charsets.UTF_8.name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final BottomSheetExportChoiceBinding m102330i0() {
        return (BottomSheetExportChoiceBinding) this.binding.getValue(this, f108856r[0]);
    }

    private final void initToolbar() {
        m102330i0().f108804b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.exportchoice.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportChoiceDialog.m102336r0(this.f108940b, view);
            }
        });
        m102330i0().f108809g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.exportchoice.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportChoiceDialog.m102337s0(this.f108941b, view);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    private final ExportChoiceType m102331l0() {
        return (ExportChoiceType) this.type.getValue();
    }

    /* JADX INFO: renamed from: m0 */
    private final ExportChoiceViewModel m102332m0() {
        return (ExportChoiceViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: o0 */
    private final void m102333o0() {
        m102330i0().f108805c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.exportchoice.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExportChoiceDialog.m102334p0(this.f108942b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    /* JADX INFO: renamed from: p0 */
    public static final void m102334p0(ExportChoiceDialog exportChoiceDialog, View view) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        if (exportChoiceDialog.m102331l0() != ExportChoiceType.Reword) {
            PurchasesChecker purchasesCheckerM102342d = exportChoiceDialog.m102342d();
            final Product product = Product.EXPORT;
            if (product != Product.OFFLINE || !purchasesCheckerM102342d.mo108407f().m108431m()) {
                final EncrDataImpl encrDataImplMo108403b = purchasesCheckerM102342d.mo108403b();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM102342d)).booleanValue() && !((Boolean) purchasesCheckerM102342d.mo108403b().m108259n(product).invoke(purchasesCheckerM102342d)).booleanValue()) {
                    final Profile profile = purchasesCheckerM102342d.getProfile();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto = (UserDto) profile.getUser().getValue();
                            return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM102342d)).booleanValue()) {
                        PurchasesChecker purchasesCheckerM102342d2 = exportChoiceDialog.m102342d();
                        Profile profile2 = purchasesCheckerM102342d2.getProfile();
                        UserDto userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e3) {
                                UserDto userDto2 = (UserDto) profile2.getUser().getValue();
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
                            final Product product2 = Product.SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerM102342d2.mo108403b();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$1
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product3 = Product.HALF_YEAR_SUBSCRIPTION;
                                final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerM102342d2.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$2
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    final Product product4 = Product.YEAR_SUBSCRIPTION;
                                    final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerM102342d2.mo108403b();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$3
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                        z2 = true;
                                    } else {
                                        final Product product5 = Product.YEAR_SUBSCRIPTION_1;
                                        final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerM102342d2.mo108403b();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$4
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                                            }
                                        }.invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                        }
                        if (!z2) {
                            final Product product6 = Product.PREMIUM;
                            Product product7 = Product.OFFLINE;
                            if (product6 == product7 && purchasesCheckerM102342d2.mo108407f().m108431m()) {
                                z4 = true;
                            } else {
                                final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerM102342d2.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$5
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product6.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM102342d2)).booleanValue() || ((Boolean) purchasesCheckerM102342d2.mo108403b().m108259n(product6).invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    final Profile profile3 = purchasesCheckerM102342d2.getProfile();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$6
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product6.mo108386d()));
                                        }
                                    }.invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                            }
                            if (!z4) {
                                final Product product8 = Product.REWORD_PREMIUM;
                                if (product8 == product7 && purchasesCheckerM102342d2.mo108407f().m108431m()) {
                                    z5 = true;
                                } else {
                                    final EncrDataImpl encrDataImplMo108403b7 = purchasesCheckerM102342d2.mo108403b();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$7
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM102342d2)).booleanValue() || ((Boolean) purchasesCheckerM102342d2.mo108403b().m108259n(product8).invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                        z5 = true;
                                    } else {
                                        final Profile profile4 = purchasesCheckerM102342d2.getProfile();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog$initButton$lambda$6$$inlined$isPremium$8
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                String purchases;
                                                List listO0;
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                                            }
                                        }.invoke(purchasesCheckerM102342d2)).booleanValue()) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                }
                                z3 = z5;
                            }
                        }
                        if (!z3) {
                            Router.DefaultImpls.m108934c(exportChoiceDialog.m102345k0(), new DestinationActivity.Store(Product.EXPORT), null, false, false, null, 30, null);
                            return;
                        }
                    }
                }
            }
        }
        int i3 = WhenMappings.f108866a[exportChoiceDialog.m102331l0().ordinal()];
        if (i3 == 1) {
            Export export = Export.f109164a;
            FragmentActivity fragmentActivityRequireActivity = exportChoiceDialog.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
            List listM102373k = exportChoiceDialog.m102332m0().m102373k();
            String encoding = exportChoiceDialog.encoding;
            Intrinsics.m151743i(encoding, "encoding");
            export.m102649l(fragmentActivityRequireActivity, listM102373k, encoding);
        } else if (i3 == 2) {
            Export export2 = Export.f109164a;
            FragmentActivity fragmentActivityRequireActivity2 = exportChoiceDialog.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity2, "requireActivity(...)");
            List listM102373k2 = exportChoiceDialog.m102332m0().m102373k();
            String encoding2 = exportChoiceDialog.encoding;
            Intrinsics.m151743i(encoding2, "encoding");
            export2.m102648j(fragmentActivityRequireActivity2, listM102373k2, encoding2);
        } else if (i3 == 3) {
            Export export3 = Export.f109164a;
            FragmentActivity fragmentActivityRequireActivity3 = exportChoiceDialog.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity3, "requireActivity(...)");
            export3.m102647h(fragmentActivityRequireActivity3, exportChoiceDialog.m102343h0(), exportChoiceDialog.m102332m0().m102373k());
        } else {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            ReWord reWord = ReWord.f109353a;
            FragmentActivity fragmentActivityRequireActivity4 = exportChoiceDialog.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity4, "requireActivity(...)");
            reWord.m102745e(fragmentActivityRequireActivity4, exportChoiceDialog.m102344j0(), exportChoiceDialog.m102332m0().m102373k());
        }
        exportChoiceDialog.dismissAllowingStateLoss();
    }

    /* JADX INFO: renamed from: q0 */
    private final void m102335q0() {
        ExportChoiceAdapter exportChoiceAdapter = new ExportChoiceAdapter(new ExportChoiceDialog$initRecyclerView$adapter$1(m102332m0()), new ExportChoiceDialog$initRecyclerView$adapter$2(m102332m0()));
        m102330i0().f108808f.setLayoutManager(new LinearLayoutManager(requireContext()));
        m102330i0().f108808f.setAdapter(exportChoiceAdapter);
        StateFlow state = m102332m0().getState();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(viewLifecycleOwner);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f175698b;
        BuildersKt__Builders_commonKt.m158294d(lifecycleCoroutineScopeM31350a, emptyCoroutineContext, null, new C14625xcd821f64(state, null, exportChoiceAdapter), 2, null);
        StateFlow selectButton = m102332m0().getSelectButton();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner2), emptyCoroutineContext, null, new C14626xcd821f65(selectButton, null, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final void m102336r0(ExportChoiceDialog exportChoiceDialog, View view) {
        exportChoiceDialog.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final void m102337s0(ExportChoiceDialog exportChoiceDialog, View view) {
        exportChoiceDialog.m102332m0().m102375q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final void m102338t0(final ExportChoiceDialog exportChoiceDialog, View view) {
        Context contextRequireContext = exportChoiceDialog.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        MaterialDialog materialDialogM43444d = DialogInputExtKt.m43444d(new MaterialDialog(contextRequireContext, null, 2, null), null, null, exportChoiceDialog.encoding, null, 0, null, false, false, new Function2() { // from class: com.kursx.smartbook.dictionary.exportchoice.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExportChoiceDialog.m102339u0(this.f108943b, (MaterialDialog) obj, (CharSequence) obj2);
            }
        }, 251, null);
        MaterialDialog.m43403v(materialDialogM43444d, Integer.valueOf(android.R.string.ok), null, null, 6, null);
        materialDialogM43444d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final Unit m102339u0(ExportChoiceDialog exportChoiceDialog, MaterialDialog materialDialog, CharSequence text) {
        Intrinsics.m151744j(materialDialog, "<unused var>");
        Intrinsics.m151744j(text, "text");
        try {
            Charset.forName(text.toString());
            exportChoiceDialog.encoding = text.toString();
        } catch (Throwable unused) {
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final ExportChoiceType m102340v0(ExportChoiceDialog exportChoiceDialog) {
        Bundle bundleRequireArguments = exportChoiceDialog.requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        return ExportChoiceType.valueOf(BundleExtensionsKt.m108713b(bundleRequireArguments, "type_arg_key"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final ExportChoiceViewModel m102341w0(ExportChoiceDialog exportChoiceDialog) {
        Parcelable parcelable;
        Bundle bundleRequireArguments = exportChoiceDialog.requireArguments();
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
            return exportChoiceDialog.m102346n0().mo99721a((DictionaryOrderAndFiltersDto) parcelable);
        }
        throw new IllegalArgumentException("No parcelable value found for key: SETTINGS_EXTRA");
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m102342d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final AnkiApi m102343h0() {
        AnkiApi ankiApi = this.ankiApi;
        if (ankiApi != null) {
            return ankiApi;
        }
        Intrinsics.m151734B("ankiApi");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final Preferences m102344j0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final Router m102345k0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final ExportChoiceViewModel.Factory m102346n0() {
        ExportChoiceViewModel.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m102330i0().f108806d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.exportchoice.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExportChoiceDialog.m102338t0(this.f108922b, view2);
            }
        });
        m102335q0();
        initToolbar();
        m102333o0();
    }
}
