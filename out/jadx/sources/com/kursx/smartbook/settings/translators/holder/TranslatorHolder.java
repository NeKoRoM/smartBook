package com.kursx.smartbook.settings.translators.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.ItemTranslatorBinding;
import com.kursx.smartbook.settings.translators.TranslatorItem;
import com.kursx.smartbook.settings.translators.holder.TranslatorHolder;
import com.kursx.smartbook.settings.translators.p221vm.TranslatorsViewModelEvent;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.EncrDataImplKt;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/holder/TranslatorHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/LanguageStorage;Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "", "isEnabled", "", CampaignEx.JSON_KEY_AD_K, "(Z)V", "Lcom/kursx/smartbook/settings/translators/TranslatorItem$Common;", "item", "setting", "h", "(Lcom/kursx/smartbook/settings/translators/TranslatorItem$Common;Z)V", "l", "Lcom/kursx/smartbook/common/RemoteConfig;", "m", "Lcom/kursx/smartbook/prefs/Preferences;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/LanguageStorage;", "o", "Lcom/kursx/smartbook/shared/PurchasesChecker;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "", CampaignEx.JSON_KEY_AD_Q, "I", "premiumOrSubscription", "Lcom/kursx/smartbook/settings/databinding/ItemTranslatorBinding;", "r", "Lcom/kursx/smartbook/settings/databinding/ItemTranslatorBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslatorHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RemoteConfig remoteConfig;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int premiumOrSubscription;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ItemTranslatorBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:28:0x00db  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    public TranslatorHolder(RemoteConfig remoteConfig, Preferences prefs, LanguageStorage languageStorage, ViewGroup parent, PurchasesChecker purchasesChecker, EncrDataImpl encrData) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        String subscriptionEnd;
        String email;
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f115409F, parent, false));
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(encrData, "encrData");
        this.remoteConfig = remoteConfig;
        this.prefs = prefs;
        this.languageStorage = languageStorage;
        this.purchasesChecker = purchasesChecker;
        this.encrData = encrData;
        Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                LoggerKt.m108355b(e3, (userDto2 == null || (email = userDto2.getEmail()) == null) ? "email" : email);
                zAfter = false;
            }
        }
        boolean z5 = true;
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (!z2) {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                z3 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z3 = true;
                } else {
                    final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
            }
            if (!z3) {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                    z4 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                        z4 = true;
                    } else {
                        final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$special$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                }
                if (!z4) {
                    z5 = false;
                }
            }
        }
        this.premiumOrSubscription = z5 ? 0 : com.kursx.smartbook.res.R.drawable.f114230K;
        ItemTranslatorBinding itemTranslatorBindingM107246a = ItemTranslatorBinding.m107246a(this.itemView);
        Intrinsics.m151743i(itemTranslatorBindingM107246a, "bind(...)");
        this.binding = itemTranslatorBindingM107246a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m107910i(TranslatorItem.Common common) {
        common.getOnEvent().invoke(new TranslatorsViewModelEvent.OpenBrowser(common.getQuestionLink()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m107911j(TranslatorHolder translatorHolder, TranslatorItem.Common common, CompoundButton compoundButton, boolean z2) {
        Integer numM108801v = ViewExtensionsKt.m108801v(translatorHolder);
        if (numM108801v != null) {
            common.getOnEvent().invoke(new TranslatorsViewModelEvent.OnCheckItem(numM108801v.intValue(), z2));
            translatorHolder.m107912k(z2);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m107912k(boolean isEnabled) {
        this.binding.f116133e.setTextColor(ContextCompat.getColor(ViewExtensionsKt.m108792m(this), isEnabled ? com.kursx.smartbook.res.R.color.f114189a : com.kursx.smartbook.res.R.color.f114208t));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0322  */
    /* JADX WARN: Code duplicated, block: B:116:0x0374  */
    /* JADX WARN: Code duplicated, block: B:128:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:173:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:179:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:193:0x0522  */
    /* JADX WARN: Code duplicated, block: B:205:0x0569  */
    /* JADX WARN: Code duplicated, block: B:259:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:264:0x06af  */
    /* JADX WARN: Code duplicated, block: B:266:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:280:0x0707  */
    /* JADX WARN: Code duplicated, block: B:282:0x070a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0721  */
    /* JADX WARN: Code duplicated, block: B:286:0x0738  */
    /* JADX WARN: Code duplicated, block: B:288:0x074f  */
    /* JADX WARN: Code duplicated, block: B:291:0x0767  */
    /* JADX WARN: Code duplicated, block: B:293:0x076a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0121  */
    /* JADX WARN: Code duplicated, block: B:38:0x0152  */
    /* JADX WARN: Code duplicated, block: B:96:0x030f  */
    /* JADX INFO: renamed from: h */
    public final void m107913h(final TranslatorItem.Common item, boolean setting) {
        String string;
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        String strM108260p;
        Translator.Companion companion;
        PurchasesChecker purchasesChecker;
        UserDto userDto;
        boolean zAfter2;
        final Product product;
        final EncrDataImpl encrDataImplMo108403b;
        final Product product2;
        final EncrDataImpl encrDataImplMo108403b2;
        final Product product3;
        final EncrDataImpl encrDataImplMo108403b3;
        final Product product4;
        final EncrDataImpl encrDataImplMo108403b4;
        String subscriptionEnd2;
        String email2;
        boolean zAfter3;
        boolean z3;
        String subscriptionEnd3;
        String email3;
        boolean zAfter4;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String subscriptionEnd4;
        String email4;
        boolean zAfter5;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String subscriptionEnd5;
        String email5;
        Intrinsics.m151744j(item, "item");
        SBKey sbKey = item.getSbKey();
        Translator translator = item.getTranslator();
        AppCompatImageView logo = this.binding.f116131c;
        Intrinsics.m151743i(logo, "logo");
        ViewExtensionsKt.m108773F(logo, Integer.valueOf(TranslatorExtensionsKt.m110172a(translator)));
        String str = "email";
        boolean z12 = true;
        int i3 = 0;
        if (ExtensionsKt.m106055b(translator).getToLanguages().contains(this.prefs.m104959v()) || translator == WordTranslator.Oxford) {
            this.itemView.setEnabled(true);
            if (TranslatorExtensionsKt.m110175d(item.getTranslator())) {
                PurchasesChecker purchasesChecker2 = this.purchasesChecker;
                Profile profile = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (subscriptionEnd = userDto2.getSubscriptionEnd()) == null) {
                    zAfter = false;
                } else {
                    try {
                        zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto3 = (UserDto) profile.getUser().getValue();
                        if (userDto3 == null || (email = userDto3.getEmail()) == null) {
                            email = "email";
                        }
                        LoggerKt.m108355b(e3, email);
                        zAfter = false;
                    }
                }
                if (zAfter) {
                    z2 = true;
                } else {
                    final Product product5 = Product.SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product6 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product6.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product7 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product7.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product8 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl encrDataImplMo108403b8 = purchasesChecker2.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product8.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    string = ViewExtensionsKt.m108792m(this).getString(TranslatorExtensionsKt.m110173b(translator));
                    Intrinsics.m151741g(string);
                } else {
                    string = ViewExtensionsKt.m108792m(this).getString(TranslatorExtensionsKt.m110173b(translator)) + " (" + StringResKt.m109984b(StringRes.ai, new Object[0]) + ")";
                }
            } else {
                string = ViewExtensionsKt.m108792m(this).getString(TranslatorExtensionsKt.m110173b(translator));
                Intrinsics.m151741g(string);
            }
        } else {
            this.itemView.setEnabled(false);
            String string2 = ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117523H0);
            Intrinsics.m151743i(string2, "getString(...)");
            string = String.format(string2, Arrays.copyOf(new Object[]{this.languageStorage.mo104507a(this.prefs.m104959v())}, 1));
            Intrinsics.m151743i(string, "format(...)");
        }
        if (item.getQuestionLink() != null) {
            TextView name = this.binding.f116133e;
            Intrinsics.m151743i(name, "name");
            ViewExtensionsKt.m108772E(name, string, new Function0() { // from class: y0.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TranslatorHolder.m107910i(item);
                }
            });
        } else {
            this.binding.f116133e.setText(string);
        }
        m107912k(item.getChecked());
        String strM104991a = sbKey.m104991a();
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        if (Intrinsics.m151739e(strM104991a, aSCIISecrets.m108157z())) {
            strM108260p = EncrDataImplKt.m108272a(this.encrData, this.purchasesChecker, this.prefs, this.remoteConfig);
        } else if (Intrinsics.m151739e(strM104991a, aSCIISecrets.m108153v())) {
            strM108260p = this.encrData.m108247A();
        } else if (Intrinsics.m151739e(strM104991a, aSCIISecrets.m108134c())) {
            strM108260p = this.encrData.m108249d();
            if (strM108260p == null) {
                strM108260p = TextTranslator.Text.getId();
            }
        } else {
            if (!Intrinsics.m151739e(strM104991a, aSCIISecrets.m108148q())) {
                throw new IllegalArgumentException(sbKey.m104991a());
            }
            strM108260p = this.encrData.m108260p();
            if (strM108260p == null) {
                strM108260p = this.encrData.m108247A();
            }
        }
        if (Intrinsics.m151739e(translator.getId(), strM108260p)) {
            AppCompatImageView mark = this.binding.f116132d;
            Intrinsics.m151743i(mark, "mark");
            ViewExtensionsKt.m108797r(mark);
            CheckBox checkbox = this.binding.f116130b;
            Intrinsics.m151743i(checkbox, "checkbox");
            ViewExtensionsKt.m108795p(checkbox);
            this.binding.f116134f.setImageDrawable(null);
            Unit unit = Unit.f175455a;
            return;
        }
        AppCompatImageView mark2 = this.binding.f116132d;
        Intrinsics.m151743i(mark2, "mark");
        ViewExtensionsKt.m108796q(mark2);
        if (setting && ArraysKt.m150978h0(new String[]{aSCIISecrets.m108157z(), aSCIISecrets.m108153v()}, sbKey.m104991a())) {
            CheckBox checkbox2 = this.binding.f116130b;
            Intrinsics.m151743i(checkbox2, "checkbox");
            ViewExtensionsKt.m108797r(checkbox2);
            this.binding.f116130b.setOnCheckedChangeListener(null);
            this.binding.f116130b.setChecked(item.getChecked());
            this.binding.f116130b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: y0.b
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z13) {
                    TranslatorHolder.m107911j(this.f195342a, item, compoundButton, z13);
                }
            });
        } else {
            CheckBox checkbox3 = this.binding.f116130b;
            Intrinsics.m151743i(checkbox3, "checkbox");
            ViewExtensionsKt.m108795p(checkbox3);
        }
        if (translator == WordTranslator.Oxford) {
            PurchasesChecker purchasesChecker3 = this.purchasesChecker;
            Profile profile2 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto4 = (UserDto) profile2.getUser().getValue();
            if (userDto4 == null || (subscriptionEnd5 = userDto4.getSubscriptionEnd()) == null) {
                zAfter5 = false;
            } else {
                try {
                    zAfter5 = DateTime.f117260a.m108210k(subscriptionEnd5).after(new Date());
                } catch (NumberFormatException e4) {
                    UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                    if (userDto5 != null && (email5 = userDto5.getEmail()) != null) {
                        str = email5;
                    }
                    LoggerKt.m108355b(e4, str);
                    zAfter5 = false;
                }
            }
            if (zAfter5) {
                z8 = true;
            } else {
                final Product product9 = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b9 = purchasesChecker3.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                        Intrinsics.m151744j(purchasesChecker4, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b9.getPreferences().m119168p(product9.mo108387e(), false));
                    }
                }.invoke(purchasesChecker3)).booleanValue()) {
                    z8 = true;
                } else {
                    final Product product10 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b10 = purchasesChecker3.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                            Intrinsics.m151744j(purchasesChecker4, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b10.getPreferences().m119168p(product10.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker3)).booleanValue()) {
                        z8 = true;
                    } else {
                        final Product product11 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b11 = purchasesChecker3.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                Intrinsics.m151744j(purchasesChecker4, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b11.getPreferences().m119168p(product11.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker3)).booleanValue()) {
                            z8 = true;
                        } else {
                            final Product product12 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b12 = purchasesChecker3.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b12.getPreferences().m119168p(product12.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker3)).booleanValue()) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                        }
                    }
                }
            }
            if (z8) {
                z9 = true;
            } else {
                final Product product13 = Product.PREMIUM;
                Product product14 = Product.OFFLINE;
                if (product13 == product14 && purchasesChecker3.getRegionManager().m108431m()) {
                    z10 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b13 = purchasesChecker3.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                            Intrinsics.m151744j(purchasesChecker4, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b13.getPreferences().m119168p(product13.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker3)).booleanValue() || ((Boolean) purchasesChecker3.getSecretPrefs().m108259n(product13).invoke(purchasesChecker3)).booleanValue()) {
                        z10 = true;
                    } else {
                        final Profile profile3 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker4, "<this>");
                                UserDto userDto6 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto6 == null || (purchases = userDto6.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product13.mo108386d()));
                            }
                        }.invoke(purchasesChecker3)).booleanValue()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                }
                if (z10) {
                    z9 = true;
                } else {
                    final Product product15 = Product.REWORD_PREMIUM;
                    if (product15 == product14 && purchasesChecker3.getRegionManager().m108431m()) {
                        z11 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b14 = purchasesChecker3.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                Intrinsics.m151744j(purchasesChecker4, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b14.getPreferences().m119168p(product15.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker3)).booleanValue() || ((Boolean) purchasesChecker3.getSecretPrefs().m108259n(product15).invoke(purchasesChecker3)).booleanValue()) {
                            z11 = true;
                        } else {
                            final Profile profile4 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$8
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker4, "<this>");
                                    UserDto userDto6 = (UserDto) profile4.getUser().getValue();
                                    return Boolean.valueOf((userDto6 == null || (purchases = userDto6.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product15.mo108386d()));
                                }
                            }.invoke(purchasesChecker3)).booleanValue()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        }
                    }
                    if (z11) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
            }
            if (!z9) {
                PurchasesChecker purchasesChecker4 = this.purchasesChecker;
                final Product product16 = Product.OXFORD;
                if (product16 != Product.OFFLINE || !purchasesChecker4.getRegionManager().m108431m()) {
                    final EncrDataImpl encrDataImplMo108403b15 = purchasesChecker4.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$hasAccess$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                            Intrinsics.m151744j(purchasesChecker5, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b15.getPreferences().m119168p(product16.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker4)).booleanValue() && !((Boolean) purchasesChecker4.getSecretPrefs().m108259n(product16).invoke(purchasesChecker4)).booleanValue()) {
                        final Profile profile5 = purchasesChecker4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$hasAccess$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker5, "<this>");
                                UserDto userDto6 = (UserDto) profile5.getUser().getValue();
                                return Boolean.valueOf((userDto6 == null || (purchases = userDto6.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product16.mo108386d()));
                            }
                        }.invoke(purchasesChecker4)).booleanValue()) {
                            z12 = false;
                        }
                    }
                }
                if (!z12) {
                    i3 = this.premiumOrSubscription;
                }
            }
        } else if (translator == WordTranslator.Reverso) {
            PurchasesChecker purchasesChecker5 = this.purchasesChecker;
            Profile profile6 = purchasesChecker5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto6 = (UserDto) profile6.getUser().getValue();
            if (userDto6 == null || (subscriptionEnd4 = userDto6.getSubscriptionEnd()) == null) {
                zAfter4 = false;
            } else {
                try {
                    zAfter4 = DateTime.f117260a.m108210k(subscriptionEnd4).after(new Date());
                } catch (NumberFormatException e5) {
                    UserDto userDto7 = (UserDto) profile6.getUser().getValue();
                    if (userDto7 != null && (email4 = userDto7.getEmail()) != null) {
                        str = email4;
                    }
                    LoggerKt.m108355b(e5, str);
                    zAfter4 = false;
                }
            }
            if (zAfter4) {
                z4 = true;
            } else {
                final Product product17 = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b16 = purchasesChecker5.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$9
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                        Intrinsics.m151744j(purchasesChecker6, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b16.getPreferences().m119168p(product17.mo108387e(), false));
                    }
                }.invoke(purchasesChecker5)).booleanValue()) {
                    z4 = true;
                } else {
                    final Product product18 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b17 = purchasesChecker5.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$10
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                            Intrinsics.m151744j(purchasesChecker6, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b17.getPreferences().m119168p(product18.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker5)).booleanValue()) {
                        z4 = true;
                    } else {
                        final Product product19 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b18 = purchasesChecker5.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$11
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                Intrinsics.m151744j(purchasesChecker6, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b18.getPreferences().m119168p(product19.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker5)).booleanValue()) {
                            z4 = true;
                        } else {
                            final Product product20 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b19 = purchasesChecker5.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$12
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                    Intrinsics.m151744j(purchasesChecker6, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b19.getPreferences().m119168p(product20.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker5)).booleanValue()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                    }
                }
            }
            if (z4) {
                z5 = true;
            } else {
                final Product product21 = Product.PREMIUM;
                Product product22 = Product.OFFLINE;
                if (product21 == product22 && purchasesChecker5.getRegionManager().m108431m()) {
                    z6 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b20 = purchasesChecker5.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$13
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                            Intrinsics.m151744j(purchasesChecker6, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b20.getPreferences().m119168p(product21.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker5)).booleanValue() || ((Boolean) purchasesChecker5.getSecretPrefs().m108259n(product21).invoke(purchasesChecker5)).booleanValue()) {
                        z6 = true;
                    } else {
                        final Profile profile7 = purchasesChecker5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$14
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker6, "<this>");
                                UserDto userDto8 = (UserDto) profile7.getUser().getValue();
                                return Boolean.valueOf((userDto8 == null || (purchases = userDto8.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product21.mo108386d()));
                            }
                        }.invoke(purchasesChecker5)).booleanValue()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                }
                if (z6) {
                    z5 = true;
                } else {
                    final Product product23 = Product.REWORD_PREMIUM;
                    if (product23 == product22 && purchasesChecker5.getRegionManager().m108431m()) {
                        z7 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b21 = purchasesChecker5.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$15
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                Intrinsics.m151744j(purchasesChecker6, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b21.getPreferences().m119168p(product23.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker5)).booleanValue() || ((Boolean) purchasesChecker5.getSecretPrefs().m108259n(product23).invoke(purchasesChecker5)).booleanValue()) {
                            z7 = true;
                        } else {
                            final Profile profile8 = purchasesChecker5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isPremium$16
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker6, "<this>");
                                    UserDto userDto8 = (UserDto) profile8.getUser().getValue();
                                    return Boolean.valueOf((userDto8 == null || (purchases = userDto8.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product23.mo108386d()));
                                }
                            }.invoke(purchasesChecker5)).booleanValue()) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        }
                    }
                    if (z7) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
            }
            if (!z5) {
                PurchasesChecker purchasesChecker6 = this.purchasesChecker;
                final Product product24 = Product.REVERSO;
                if (product24 != Product.OFFLINE || !purchasesChecker6.getRegionManager().m108431m()) {
                    final EncrDataImpl encrDataImplMo108403b22 = purchasesChecker6.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$hasAccess$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                            Intrinsics.m151744j(purchasesChecker7, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b22.getPreferences().m119168p(product24.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker6)).booleanValue() && !((Boolean) purchasesChecker6.getSecretPrefs().m108259n(product24).invoke(purchasesChecker6)).booleanValue()) {
                        final Profile profile9 = purchasesChecker6.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$hasAccess$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker7, "<this>");
                                UserDto userDto8 = (UserDto) profile9.getUser().getValue();
                                return Boolean.valueOf((userDto8 == null || (purchases = userDto8.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product24.mo108386d()));
                            }
                        }.invoke(purchasesChecker6)).booleanValue()) {
                            z12 = false;
                        }
                    }
                }
                if (!z12) {
                    i3 = this.premiumOrSubscription;
                }
            }
        } else {
            WordTranslator wordTranslator = WordTranslator.GoogleWord;
            if (translator != wordTranslator || Intrinsics.m151739e(this.prefs.m104952n(), wordTranslator.getId())) {
                WordTranslator wordTranslator2 = WordTranslator.YandexWord;
                if (translator == wordTranslator2 && !Intrinsics.m151739e(this.prefs.m104952n(), wordTranslator2.getId())) {
                    i3 = this.premiumOrSubscription;
                } else if (CollectionsKt.m151126j0(Translator.INSTANCE.m102633g(), translator)) {
                    companion = Translator.INSTANCE;
                    if (CollectionsKt.m151126j0(SetsKt.m151249l(companion.m102630d(), companion.m102629c()), translator)) {
                        purchasesChecker = this.purchasesChecker;
                        Profile profile10 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        userDto = (UserDto) profile10.getUser().getValue();
                        if (userDto != null) {
                            zAfter2 = false;
                        } else {
                            zAfter2 = false;
                        }
                        if (!zAfter2) {
                            product = Product.SUBSCRIPTION;
                            encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$9
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                    Intrinsics.m151744j(purchasesChecker7, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                product2 = Product.HALF_YEAR_SUBSCRIPTION;
                                encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$10
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                        Intrinsics.m151744j(purchasesChecker7, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    product3 = Product.YEAR_SUBSCRIPTION;
                                    encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$11
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                            Intrinsics.m151744j(purchasesChecker7, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue()) {
                                        product4 = Product.YEAR_SUBSCRIPTION_1;
                                        encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$12
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                                Intrinsics.m151744j(purchasesChecker7, "<this>");
                                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                            }
                                        }.invoke(purchasesChecker)).booleanValue()) {
                                            z12 = false;
                                        }
                                    }
                                }
                            }
                        }
                        if (!z12) {
                            i3 = com.kursx.smartbook.res.R.drawable.f114230K;
                        }
                    }
                } else {
                    PurchasesChecker purchasesChecker7 = this.purchasesChecker;
                    Profile profile11 = purchasesChecker7.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    UserDto userDto8 = (UserDto) profile11.getUser().getValue();
                    if (userDto8 == null || (subscriptionEnd3 = userDto8.getSubscriptionEnd()) == null) {
                        zAfter3 = false;
                    } else {
                        try {
                            zAfter3 = DateTime.f117260a.m108210k(subscriptionEnd3).after(new Date());
                        } catch (NumberFormatException e6) {
                            UserDto userDto9 = (UserDto) profile11.getUser().getValue();
                            if (userDto9 == null || (email3 = userDto9.getEmail()) == null) {
                                email3 = "email";
                            }
                            LoggerKt.m108355b(e6, email3);
                            zAfter3 = false;
                        }
                    }
                    if (zAfter3) {
                        z3 = true;
                    } else {
                        final Product product25 = Product.SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b23 = purchasesChecker7.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                Intrinsics.m151744j(purchasesChecker8, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b23.getPreferences().m119168p(product25.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker7)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product26 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b24 = purchasesChecker7.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$6
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                    Intrinsics.m151744j(purchasesChecker8, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b24.getPreferences().m119168p(product26.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker7)).booleanValue()) {
                                z3 = true;
                            } else {
                                final Product product27 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl encrDataImplMo108403b25 = purchasesChecker7.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$7
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                        Intrinsics.m151744j(purchasesChecker8, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b25.getPreferences().m119168p(product27.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker7)).booleanValue()) {
                                    z3 = true;
                                } else {
                                    final Product product28 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl encrDataImplMo108403b26 = purchasesChecker7.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$8
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                            Intrinsics.m151744j(purchasesChecker8, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b26.getPreferences().m119168p(product28.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker7)).booleanValue()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (z3 || translator == TextTranslator.Text) {
                        companion = Translator.INSTANCE;
                        if (CollectionsKt.m151126j0(SetsKt.m151249l(companion.m102630d(), companion.m102629c()), translator)) {
                            purchasesChecker = this.purchasesChecker;
                            Profile profile12 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            userDto = (UserDto) profile12.getUser().getValue();
                            if (userDto != null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
                                zAfter2 = false;
                            } else {
                                try {
                                    zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                                } catch (NumberFormatException e7) {
                                    UserDto userDto10 = (UserDto) profile12.getUser().getValue();
                                    if (userDto10 != null && (email2 = userDto10.getEmail()) != null) {
                                        str = email2;
                                    }
                                    LoggerKt.m108355b(e7, str);
                                    zAfter2 = false;
                                }
                            }
                            if (!zAfter2) {
                                product = Product.SUBSCRIPTION;
                                encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$9
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                        Intrinsics.m151744j(purchasesChecker8, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    product2 = Product.HALF_YEAR_SUBSCRIPTION;
                                    encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
                                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$10
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                            Intrinsics.m151744j(purchasesChecker8, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue()) {
                                        product3 = Product.YEAR_SUBSCRIPTION;
                                        encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
                                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$11
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                                Intrinsics.m151744j(purchasesChecker8, "<this>");
                                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                            }
                                        }.invoke(purchasesChecker)).booleanValue()) {
                                            product4 = Product.YEAR_SUBSCRIPTION_1;
                                            encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
                                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.translators.holder.TranslatorHolder$bind$$inlined$isSubscribed$12
                                                @Override // kotlin.jvm.functions.Function1
                                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                                public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                                    Intrinsics.m151744j(purchasesChecker8, "<this>");
                                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                                }
                                            }.invoke(purchasesChecker)).booleanValue()) {
                                                z12 = false;
                                            }
                                        }
                                    }
                                }
                            }
                            if (!z12) {
                                i3 = com.kursx.smartbook.res.R.drawable.f114230K;
                            }
                        }
                    } else {
                        i3 = com.kursx.smartbook.res.R.drawable.f114230K;
                    }
                }
            } else {
                i3 = this.premiumOrSubscription;
            }
        }
        if (i3 == 0) {
            this.binding.f116134f.setImageDrawable(null);
            Unit unit2 = Unit.f175455a;
        } else {
            AppCompatImageView payment = this.binding.f116134f;
            Intrinsics.m151743i(payment, "payment");
            ViewExtensionsKt.m108773F(payment, Integer.valueOf(i3));
        }
    }
}
