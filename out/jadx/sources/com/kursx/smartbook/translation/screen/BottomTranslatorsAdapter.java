package com.kursx.smartbook.translation.screen;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.translation.handler.TranslationResponseHandler;
import com.kursx.smartbook.translation.handler.TranslationResponseHandlerKt;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJW\u0010'\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001a26\u0010&\u001a2\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00120!¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020)H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020)H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010>R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010BR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001a0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ERF\u0010&\u001a2\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00120!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010 \u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001a0C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010M¨\u0006O"}, m150671d2 = {"Lcom/kursx/smartbook/translation/screen/BottomTranslatorsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lkotlin/Function0;", "", "showTranslatorsSettings", "Lcom/kursx/smartbook/entities/Direction;", "currentDirection", "<init>", "(Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/LanguageStorage;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/entities/Translator;", "translator", "r", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/entities/Translator;)V", "", "text", "currentTranslator", "Lkotlin/Function2;", "Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;", "Lkotlin/ParameterName;", "name", "holder", "callback", "o", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Translator;Lkotlin/jvm/functions/Function2;)V", "", C14170v8.h.f104147L, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/shared/preferences/Colors;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/ABTesting;", "l", "Lcom/kursx/smartbook/shared/Profile;", "m", "Lcom/kursx/smartbook/shared/routing/Router;", C13832nb.f102296q, "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/LanguageStorage;", CampaignEx.JSON_KEY_AD_Q, "Lkotlin/jvm/functions/Function0;", "", "s", "Ljava/util/List;", "data", "t", "Lkotlin/jvm/functions/Function2;", "u", "Lcom/kursx/smartbook/entities/Translator;", "v", "Ljava/lang/String;", "()Ljava/util/List;", "disabledTranslators", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BottomTranslatorsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ABTesting abTesting;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Function0 showTranslatorsSettings;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Function0 currentDirection;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private List data;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Function2 callback;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Translator currentTranslator;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private String text;

    public BottomTranslatorsAdapter(Colors colors, ABTesting abTesting, Profile profile, Router router, Preferences prefs, PurchasesChecker purchasesChecker, LanguageStorage languageStorage, Function0 showTranslatorsSettings, Function0 currentDirection) {
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(showTranslatorsSettings, "showTranslatorsSettings");
        Intrinsics.m151744j(currentDirection, "currentDirection");
        this.colors = colors;
        this.abTesting = abTesting;
        this.profile = profile;
        this.router = router;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.languageStorage = languageStorage;
        this.showTranslatorsSettings = showTranslatorsSettings;
        this.currentDirection = currentDirection;
        this.data = new ArrayList();
        this.callback = new Function2() { // from class: i1.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BottomTranslatorsAdapter.m110622m((BottomTranslatorHolder) obj, (Translator) obj2);
            }
        };
        this.text = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m110622m(BottomTranslatorHolder bottomTranslatorHolder, Translator translator) {
        Intrinsics.m151744j(bottomTranslatorHolder, "<unused var>");
        Intrinsics.m151744j(translator, "<unused var>");
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    private final List m110623n() {
        List listM104928r = Preferences.m104928r(this.prefs, SBKey.DISABLED_TRANSLATORS.f112590c, null, 2, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM104928r.iterator();
        while (it.hasNext()) {
            Translator translatorM102628b = Translator.INSTANCE.m102628b((String) it.next());
            if (translatorM102628b != null) {
                arrayList.add(translatorM102628b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m110624p(BottomTranslatorHolder bottomTranslatorHolder, BottomTranslatorsAdapter bottomTranslatorsAdapter, ViewGroup viewGroup, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(bottomTranslatorHolder);
        if (numM108801v == null) {
            return false;
        }
        Translator translator = (Translator) CollectionsKt.m151154x0(bottomTranslatorsAdapter.data, numM108801v.intValue());
        if (translator == null) {
            return false;
        }
        TranslationResponseHandler translationResponseHandlerM110472a = TranslationResponseHandlerKt.m110472a(translator);
        Context context = viewGroup.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        translationResponseHandlerM110472a.mo110459d(context, (Direction) bottomTranslatorsAdapter.currentDirection.invoke(), bottomTranslatorsAdapter.text, bottomTranslatorsAdapter.languageStorage);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x025e  */
    /* JADX WARN: Code duplicated, block: B:104:0x026f  */
    /* JADX WARN: Code duplicated, block: B:149:0x038a  */
    /* JADX WARN: Code duplicated, block: B:155:0x039d  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:181:0x0436  */
    /* JADX WARN: Code duplicated, block: B:189:0x044f  */
    /* JADX WARN: Code duplicated, block: B:200:0x0495  */
    /* JADX WARN: Code duplicated, block: B:207:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:248:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x0217  */
    /* JADX INFO: renamed from: q */
    public static final void m110625q(BottomTranslatorHolder bottomTranslatorHolder, BottomTranslatorsAdapter bottomTranslatorsAdapter, ViewGroup viewGroup, View view) {
        boolean zAfter;
        boolean z2;
        boolean zAfter2;
        boolean z3;
        boolean z4;
        boolean zAfter3;
        String subscriptionEnd;
        String email;
        boolean zAfter4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        String subscriptionEnd2;
        String email2;
        boolean z12;
        boolean z13;
        boolean z14;
        String subscriptionEnd3;
        String email3;
        String subscriptionEnd4;
        String email4;
        Integer numM108801v = ViewExtensionsKt.m108801v(bottomTranslatorHolder);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            if (iIntValue == bottomTranslatorsAdapter.data.size()) {
                bottomTranslatorsAdapter.showTranslatorsSettings.invoke();
                return;
            }
            Translator translator = (Translator) bottomTranslatorsAdapter.data.get(iIntValue);
            if (Intrinsics.m151739e(translator, bottomTranslatorsAdapter.currentTranslator)) {
                TranslationResponseHandler translationResponseHandlerM110472a = TranslationResponseHandlerKt.m110472a(translator);
                Context context = viewGroup.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                translationResponseHandlerM110472a.mo110459d(context, (Direction) bottomTranslatorsAdapter.currentDirection.invoke(), bottomTranslatorsAdapter.text, bottomTranslatorsAdapter.languageStorage);
                return;
            }
            PurchasesChecker purchasesChecker = bottomTranslatorsAdapter.purchasesChecker;
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto = (UserDto) profile.getUser().getValue();
            String str = "email";
            boolean z15 = false;
            if (userDto == null || (subscriptionEnd4 = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd4).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto2 = (UserDto) profile.getUser().getValue();
                    if (userDto2 == null || (email4 = userDto2.getEmail()) == null) {
                        email4 = "email";
                    }
                    LoggerKt.m108355b(e3, email4);
                    zAfter = false;
                }
            }
            if (zAfter) {
                z2 = true;
            } else {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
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
                Translator.Companion companion = Translator.INSTANCE;
                if (CollectionsKt.m151126j0(SetsKt.m151249l(companion.m102629c(), companion.m102630d()), translator)) {
                    Context context2 = viewGroup.getContext();
                    Intrinsics.m151743i(context2, "getContext(...)");
                    bottomTranslatorsAdapter.m110626r(context2, bottomTranslatorsAdapter.router, translator);
                    return;
                }
            }
            PurchasesChecker purchasesChecker2 = bottomTranslatorsAdapter.purchasesChecker;
            Profile profile2 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
            if (userDto3 == null || (subscriptionEnd3 = userDto3.getSubscriptionEnd()) == null) {
                zAfter2 = false;
            } else {
                try {
                    zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd3).after(new Date());
                } catch (NumberFormatException e4) {
                    UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                    if (userDto4 == null || (email3 = userDto4.getEmail()) == null) {
                        email3 = "email";
                    }
                    LoggerKt.m108355b(e4, email3);
                    zAfter2 = false;
                }
            }
            if (zAfter2) {
                z3 = true;
            } else {
                final Product product5 = Product.SUBSCRIPTION;
                final EncrDataImpl secretPrefs5 = purchasesChecker2.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product6 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs6 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product6.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product7 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs7 = purchasesChecker2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product7.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product8 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl secretPrefs8 = purchasesChecker2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(secretPrefs8.getPreferences().m119168p(product8.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            if (z3) {
                z4 = true;
            } else {
                final Product product9 = Product.PREMIUM;
                Product product10 = Product.OFFLINE;
                if (product9 == product10 && purchasesChecker2.getRegionManager().m108431m()) {
                    z13 = true;
                } else {
                    final EncrDataImpl secretPrefs9 = purchasesChecker2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(secretPrefs9.getPreferences().m119168p(product9.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product9).invoke(purchasesChecker2)).booleanValue()) {
                        z13 = true;
                    } else {
                        final Profile profile3 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                UserDto userDto5 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product9.mo108386d()));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    }
                }
                if (z13) {
                    z4 = true;
                } else {
                    final Product product11 = Product.REWORD_PREMIUM;
                    if (product11 == product10 && purchasesChecker2.getRegionManager().m108431m()) {
                        z14 = true;
                    } else {
                        final EncrDataImpl secretPrefs10 = purchasesChecker2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(secretPrefs10.getPreferences().m119168p(product11.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product11).invoke(purchasesChecker2)).booleanValue()) {
                            z14 = true;
                        } else {
                            final Profile profile4 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$8
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    UserDto userDto5 = (UserDto) profile4.getUser().getValue();
                                    return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product11.mo108386d()));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        }
                    }
                    if (z14) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (!z4) {
                PurchasesChecker purchasesChecker3 = bottomTranslatorsAdapter.purchasesChecker;
                final Product product12 = Product.OFFLINE;
                if (purchasesChecker3.getRegionManager().m108431m()) {
                    z12 = true;
                } else {
                    final EncrDataImpl secretPrefs11 = purchasesChecker3.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$hasAccess$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                            Intrinsics.m151744j(purchasesChecker4, "<this>");
                            return Boolean.valueOf(secretPrefs11.getPreferences().m119168p(product12.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker3)).booleanValue() || ((Boolean) purchasesChecker3.getSecretPrefs().m108259n(product12).invoke(purchasesChecker3)).booleanValue()) {
                        z12 = true;
                    } else {
                        final Profile profile5 = purchasesChecker3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$hasAccess$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker4) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker4, "<this>");
                                UserDto userDto5 = (UserDto) profile5.getUser().getValue();
                                return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product12.mo108386d()));
                            }
                        }.invoke(purchasesChecker3)).booleanValue()) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                }
                if (!z12 && translator == TextTranslator.Offline) {
                    Context context3 = viewGroup.getContext();
                    Intrinsics.m151743i(context3, "getContext(...)");
                    bottomTranslatorsAdapter.m110626r(context3, bottomTranslatorsAdapter.router, translator);
                    return;
                }
            }
            List listM102633g = Translator.INSTANCE.m102633g();
            if (Intrinsics.m151739e(bottomTranslatorsAdapter.prefs.m104959v(), "uk")) {
                listM102633g = CollectionsKt.m151103Q0(listM102633g, WordTranslator.YandexWord);
            }
            if (CollectionsKt.m151126j0(listM102633g, translator)) {
                PurchasesChecker purchasesChecker4 = bottomTranslatorsAdapter.purchasesChecker;
                Profile profile6 = purchasesChecker4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto5 = (UserDto) profile6.getUser().getValue();
                if (userDto5 == null || (subscriptionEnd2 = userDto5.getSubscriptionEnd()) == null) {
                    zAfter4 = false;
                } else {
                    try {
                        zAfter4 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                    } catch (NumberFormatException e5) {
                        UserDto userDto6 = (UserDto) profile6.getUser().getValue();
                        if (userDto6 != null && (email2 = userDto6.getEmail()) != null) {
                            str = email2;
                        }
                        LoggerKt.m108355b(e5, str);
                        zAfter4 = false;
                    }
                }
                if (zAfter4) {
                    z5 = true;
                } else {
                    final Product product13 = Product.SUBSCRIPTION;
                    final EncrDataImpl secretPrefs12 = purchasesChecker4.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$9
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                            Intrinsics.m151744j(purchasesChecker5, "<this>");
                            return Boolean.valueOf(secretPrefs12.getPreferences().m119168p(product13.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker4)).booleanValue()) {
                        z5 = true;
                    } else {
                        final Product product14 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs13 = purchasesChecker4.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$10
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                Intrinsics.m151744j(purchasesChecker5, "<this>");
                                return Boolean.valueOf(secretPrefs13.getPreferences().m119168p(product14.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker4)).booleanValue()) {
                            z5 = true;
                        } else {
                            final Product product15 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs14 = purchasesChecker4.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$11
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                    Intrinsics.m151744j(purchasesChecker5, "<this>");
                                    return Boolean.valueOf(secretPrefs14.getPreferences().m119168p(product15.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker4)).booleanValue()) {
                                z5 = true;
                            } else {
                                final Product product16 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl secretPrefs15 = purchasesChecker4.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$12
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                        Intrinsics.m151744j(purchasesChecker5, "<this>");
                                        return Boolean.valueOf(secretPrefs15.getPreferences().m119168p(product16.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker4)).booleanValue()) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                            }
                        }
                    }
                }
                if (z5) {
                    z6 = true;
                } else {
                    final Product product17 = Product.PREMIUM;
                    Product product18 = Product.OFFLINE;
                    if (product17 == product18 && purchasesChecker4.getRegionManager().m108431m()) {
                        z10 = true;
                    } else {
                        final EncrDataImpl secretPrefs16 = purchasesChecker4.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$13
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                Intrinsics.m151744j(purchasesChecker5, "<this>");
                                return Boolean.valueOf(secretPrefs16.getPreferences().m119168p(product17.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker4)).booleanValue() || ((Boolean) purchasesChecker4.getSecretPrefs().m108259n(product17).invoke(purchasesChecker4)).booleanValue()) {
                            z10 = true;
                        } else {
                            final Profile profile7 = purchasesChecker4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$14
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker5, "<this>");
                                    UserDto userDto7 = (UserDto) profile7.getUser().getValue();
                                    return Boolean.valueOf((userDto7 == null || (purchases = userDto7.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product17.mo108386d()));
                                }
                            }.invoke(purchasesChecker4)).booleanValue()) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                    }
                    if (z10) {
                        z6 = true;
                    } else {
                        final Product product19 = Product.REWORD_PREMIUM;
                        if (product19 == product18 && purchasesChecker4.getRegionManager().m108431m()) {
                            z11 = true;
                        } else {
                            final EncrDataImpl secretPrefs17 = purchasesChecker4.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$15
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                    Intrinsics.m151744j(purchasesChecker5, "<this>");
                                    return Boolean.valueOf(secretPrefs17.getPreferences().m119168p(product19.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker4)).booleanValue() || ((Boolean) purchasesChecker4.getSecretPrefs().m108259n(product19).invoke(purchasesChecker4)).booleanValue()) {
                                z11 = true;
                            } else {
                                final Profile profile8 = purchasesChecker4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isPremium$16
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker5) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker5, "<this>");
                                        UserDto userDto7 = (UserDto) profile8.getUser().getValue();
                                        return Boolean.valueOf((userDto7 == null || (purchases = userDto7.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product19.mo108386d()));
                                    }
                                }.invoke(purchasesChecker4)).booleanValue()) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                        }
                        if (z11) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                }
                if (!z6) {
                    if (translator == WordTranslator.Reverso) {
                        PurchasesChecker purchasesChecker5 = bottomTranslatorsAdapter.purchasesChecker;
                        final Product product20 = Product.REVERSO;
                        if (product20 == Product.OFFLINE && purchasesChecker5.getRegionManager().m108431m()) {
                            z9 = true;
                        } else {
                            final EncrDataImpl secretPrefs18 = purchasesChecker5.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$hasAccess$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                    Intrinsics.m151744j(purchasesChecker6, "<this>");
                                    return Boolean.valueOf(secretPrefs18.getPreferences().m119168p(product20.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker5)).booleanValue() || ((Boolean) purchasesChecker5.getSecretPrefs().m108259n(product20).invoke(purchasesChecker5)).booleanValue()) {
                                z9 = true;
                            } else {
                                final Profile profile9 = purchasesChecker5.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$hasAccess$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker6) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker6, "<this>");
                                        UserDto userDto7 = (UserDto) profile9.getUser().getValue();
                                        return Boolean.valueOf((userDto7 == null || (purchases = userDto7.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product20.mo108386d()));
                                    }
                                }.invoke(purchasesChecker5)).booleanValue()) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                            }
                        }
                        if (z9) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                    } else {
                        z7 = false;
                    }
                    if (translator == WordTranslator.Oxford) {
                        PurchasesChecker purchasesChecker6 = bottomTranslatorsAdapter.purchasesChecker;
                        final Product product21 = Product.OXFORD;
                        if (product21 == Product.OFFLINE && purchasesChecker6.getRegionManager().m108431m()) {
                            z8 = true;
                        } else {
                            final EncrDataImpl secretPrefs19 = purchasesChecker6.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$hasAccess$5
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                    Intrinsics.m151744j(purchasesChecker7, "<this>");
                                    return Boolean.valueOf(secretPrefs19.getPreferences().m119168p(product21.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker6)).booleanValue() || ((Boolean) purchasesChecker6.getSecretPrefs().m108259n(product21).invoke(purchasesChecker6)).booleanValue()) {
                                z8 = true;
                            } else {
                                final Profile profile10 = purchasesChecker6.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$hasAccess$6
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker7) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker7, "<this>");
                                        UserDto userDto7 = (UserDto) profile10.getUser().getValue();
                                        return Boolean.valueOf((userDto7 == null || (purchases = userDto7.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product21.mo108386d()));
                                    }
                                }.invoke(purchasesChecker6)).booleanValue()) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                            }
                        }
                        if (!z8) {
                            z15 = true;
                        }
                    }
                    if (z7 || z15 || translator == WordTranslator.GoogleWord) {
                        Context context4 = viewGroup.getContext();
                        Intrinsics.m151743i(context4, "getContext(...)");
                        bottomTranslatorsAdapter.m110626r(context4, bottomTranslatorsAdapter.router, translator);
                        return;
                    }
                }
            } else {
                PurchasesChecker purchasesChecker7 = bottomTranslatorsAdapter.purchasesChecker;
                Profile profile11 = purchasesChecker7.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto7 = (UserDto) profile11.getUser().getValue();
                if (userDto7 == null || (subscriptionEnd = userDto7.getSubscriptionEnd()) == null) {
                    zAfter3 = false;
                } else {
                    try {
                        zAfter3 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e6) {
                        UserDto userDto8 = (UserDto) profile11.getUser().getValue();
                        if (userDto8 != null && (email = userDto8.getEmail()) != null) {
                            str = email;
                        }
                        LoggerKt.m108355b(e6, str);
                        zAfter3 = false;
                    }
                }
                if (!zAfter3) {
                    final Product product22 = Product.SUBSCRIPTION;
                    final EncrDataImpl secretPrefs20 = purchasesChecker7.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                            Intrinsics.m151744j(purchasesChecker8, "<this>");
                            return Boolean.valueOf(secretPrefs20.getPreferences().m119168p(product22.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker7)).booleanValue()) {
                        final Product product23 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs21 = purchasesChecker7.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                Intrinsics.m151744j(purchasesChecker8, "<this>");
                                return Boolean.valueOf(secretPrefs21.getPreferences().m119168p(product23.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker7)).booleanValue()) {
                            final Product product24 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs22 = purchasesChecker7.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$7
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                    Intrinsics.m151744j(purchasesChecker8, "<this>");
                                    return Boolean.valueOf(secretPrefs22.getPreferences().m119168p(product24.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker7)).booleanValue()) {
                                final Product product25 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl secretPrefs23 = purchasesChecker7.getSecretPrefs();
                                z15 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$onCreateViewHolder$lambda$6$lambda$5$$inlined$isSubscribed$8
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker8) {
                                        Intrinsics.m151744j(purchasesChecker8, "<this>");
                                        return Boolean.valueOf(secretPrefs23.getPreferences().m119168p(product25.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker7)).booleanValue();
                            }
                        }
                    }
                }
                if (!z15 && translator != TextTranslator.Text && (translator != TextTranslator.GoogleText || !bottomTranslatorsAdapter.prefs.m104949j(KeyValue.INSTANCE.m104903c()))) {
                    Context context5 = viewGroup.getContext();
                    Intrinsics.m151743i(context5, "getContext(...)");
                    bottomTranslatorsAdapter.m110626r(context5, bottomTranslatorsAdapter.router, translator);
                    return;
                }
            }
            Preferences preferences = bottomTranslatorsAdapter.prefs;
            SBKey.TRANSLATORS_BUTTON_CLICK translators_button_click = SBKey.TRANSLATORS_BUTTON_CLICK.f112732c;
            if (!preferences.mo104940a(translators_button_click)) {
                bottomTranslatorsAdapter.prefs.m104931C(translators_button_click, DateTime.f117260a.m108212m());
            }
            bottomTranslatorsAdapter.callback.invoke(bottomTranslatorHolder, translator);
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m110626r(Context context, final Router router, final Translator translator) {
        UserDto userDto = (UserDto) this.profile.getUser().getValue();
        if (userDto != null && userDto.getSubscription() == null && userDto.getSubscriptionEnd() == null) {
            Router.DefaultImpls.m108935d(router, Router.BottomSheet.Trial.f118313a, null, 2, null);
        } else {
            MaterialDialog materialDialogM43400o = MaterialDialog.m43400o(DialogBuilder.f117290a.m108233d(context), null, StringResKt.m109984b(StringRes.next_translator_warning, new Object[0]), null, 5, null);
            MaterialDialog.m43401q(userDto != null ? MaterialDialog.m43403v(materialDialogM43400o, Integer.valueOf(R.string.f117911x6), null, new Function1() { // from class: i1.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BottomTranslatorsAdapter.m110627s(router, translator, (MaterialDialog) obj);
                }
            }, 2, null) : MaterialDialog.m43403v(materialDialogM43400o, Integer.valueOf(R.string.f117909x4), null, new Function1() { // from class: i1.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BottomTranslatorsAdapter.m110628t(router, (MaterialDialog) obj);
                }
            }, 2, null), Integer.valueOf(R.string.f117724d0), null, null, 6, null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m110627s(Router router, Translator translator, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        Router.DefaultImpls.m108934c(router, new DestinationActivity.Store(translator.getId()), null, true, false, null, 26, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m110628t(Router router, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        Router.DefaultImpls.m108935d(router, new Router.BottomSheet.Authorization(false), null, 2, null);
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.data.isEmpty()) {
            return 0;
        }
        return this.data.size() + 1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    /* JADX INFO: renamed from: o */
    public final void m110629o(String text, Translator currentTranslator, Function2 callback) {
        List listU0;
        TextTranslator textTranslator;
        boolean zAfter;
        boolean z2;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(callback, "callback");
        this.currentTranslator = currentTranslator;
        this.text = text;
        this.callback = callback;
        StringUtil stringUtil = StringUtil.f107087a;
        boolean zM101065h = stringUtil.m101065h(text);
        if (zM101065h) {
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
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
                final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$init$$inlined$isSubscribed$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$init$$inlined$isSubscribed$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$init$$inlined$isSubscribed$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter$init$$inlined$isSubscribed$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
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
            listU0 = SetsKt.m151247j(SetsKt.m151248k(SetsKt.m151248k(z2 ? SetsKt.m151248k(Translator.INSTANCE.m102631e(), TextTranslator.Text) : Translator.INSTANCE.m102631e(), TextTranslator.GoogleText), TextTranslator.OpenRouter), Translator.INSTANCE.m102629c());
        } else {
            listU0 = stringUtil.m101064g(text) ? CollectionsKt.m151107U0(Translator.INSTANCE.m102634h(), WordTranslator.Reverso) : Translator.INSTANCE.m102634h();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listU0) {
            Translator translator = (Translator) obj;
            if (!m110623n().contains(translator) && !(translator == (textTranslator = TextTranslator.YandexText) && Intrinsics.m151739e(this.prefs.m104959v(), "uk")) && (!(translator == textTranslator && zM101065h && ExtensionsKt.m106055b(WordTranslator.YandexWord).mo106362a((Direction) this.currentDirection.invoke())) && ExtensionsKt.m106055b(translator).mo106362a((Direction) this.currentDirection.invoke()))) {
                arrayList.add(obj);
            }
        }
        this.data = arrayList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof BottomTranslatorHolder) {
            ((BottomTranslatorHolder) holder).m110610f((Translator) CollectionsKt.m151154x0(this.data, position), this.currentTranslator);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        final BottomTranslatorHolder bottomTranslatorHolder = new BottomTranslatorHolder(parent, this.abTesting.m108124g(), this.colors, this.purchasesChecker);
        bottomTranslatorHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: i1.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return BottomTranslatorsAdapter.m110624p(bottomTranslatorHolder, this, parent, view);
            }
        });
        bottomTranslatorHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: i1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomTranslatorsAdapter.m110625q(bottomTranslatorHolder, this, parent, view);
            }
        });
        return bottomTranslatorHolder;
    }
}
