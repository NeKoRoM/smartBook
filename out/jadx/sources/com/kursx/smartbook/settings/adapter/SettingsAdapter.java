package com.kursx.smartbook.settings.adapter;

import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.NarratorMode;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.adapter.holder.ButtonHolder;
import com.kursx.smartbook.settings.adapter.holder.CollapsableCheckBoxesHolder;
import com.kursx.smartbook.settings.adapter.holder.CollapsableRadioHolder;
import com.kursx.smartbook.settings.adapter.holder.DropDownHolder;
import com.kursx.smartbook.settings.adapter.holder.FloatTextHolder;
import com.kursx.smartbook.settings.adapter.holder.IntTextHolder;
import com.kursx.smartbook.settings.adapter.holder.SliderHolder;
import com.kursx.smartbook.settings.adapter.holder.SpaceHolder;
import com.kursx.smartbook.settings.adapter.holder.SwitchHolder;
import com.kursx.smartbook.settings.adapter.holder.TitleHolder;
import com.kursx.smartbook.settings.p222vm.event.SettingsUiEvent;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.scopes.FragmentScoped;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@FragmentScoped
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R2\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0011¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "<init>", "(Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/settings/adapter/SettingItem;", "Lkotlin/collections/ArrayList;", "data", "", "y", "(Ljava/util/ArrayList;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", C14170v8.h.f104147L, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/shared/PurchasesChecker;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/routing/Router;", "l", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "m", "Ljava/util/ArrayList;", TtmlNode.TAG_P, "()Ljava/util/ArrayList;", "setData", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SettingsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private ArrayList data;

    public SettingsAdapter(PurchasesChecker purchasesChecker, Router router, EncrDataImpl encrData) {
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(encrData, "encrData");
        this.purchasesChecker = purchasesChecker;
        this.router = router;
        this.encrData = encrData;
        this.data = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m106859q(SettingsAdapter settingsAdapter) {
        Router.DefaultImpls.m108934c(settingsAdapter.router, new DestinationActivity.Translators(true), null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m106860r(SettingsAdapter settingsAdapter) {
        Router.DefaultImpls.m108934c(settingsAdapter.router, new DestinationActivity.Translators(true), null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m106861s(SettingsAdapter settingsAdapter, int i3) {
        Object obj = settingsAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.CollapsableRadio");
        SettingItem.CollapsableRadio collapsableRadio = (SettingItem.CollapsableRadio) obj;
        Function1 onEvent = collapsableRadio.getOnEvent();
        String link = collapsableRadio.getLink();
        if (link == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        onEvent.invoke(new SettingsUiEvent.OpenLink(link));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m106862t(SettingsAdapter settingsAdapter, int i3) {
        Object obj = settingsAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Switch");
        SettingItem.Switch r2 = (SettingItem.Switch) obj;
        Function1 onEvent = r2.getOnEvent();
        String questionLink = r2.getQuestionLink();
        if (questionLink == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        onEvent.invoke(new SettingsUiEvent.OpenLink(questionLink));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m106863u(SettingsAdapter settingsAdapter, int i3, float f3) {
        Object obj = settingsAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Float");
        SettingItem.Float r2 = (SettingItem.Float) obj;
        r2.getOnEvent().invoke(new SettingsUiEvent.FloatPreferenceChanged(r2.getKeyValue().getCom.ironsource.v8.h.W java.lang.String(), f3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m106864v(SettingsAdapter settingsAdapter, int i3, int i4) {
        Object obj = settingsAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Integer");
        SettingItem.Integer integer = (SettingItem.Integer) obj;
        integer.getOnEvent().invoke(new SettingsUiEvent.IntPreferenceChanged(integer.getKeyValue().getCom.ironsource.v8.h.W java.lang.String(), i4));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Unit m106865w(SettingsAdapter settingsAdapter, int i3) {
        Object obj = settingsAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Button");
        ((SettingItem.Button) obj).getCallback().invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m106866x(SettingsAdapter settingsAdapter, int i3) {
        Object obj = settingsAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Button");
        Function0 longClickCallback = ((SettingItem.Button) obj).getLongClickCallback();
        if (longClickCallback != null) {
            longClickCallback.invoke();
        }
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        SettingItem settingItem = (SettingItem) this.data.get(position);
        if (settingItem instanceof SettingItem.Switch) {
            return 0;
        }
        if (settingItem instanceof SettingItem.Float) {
            return 6;
        }
        if (settingItem instanceof SettingItem.Integer) {
            return 1;
        }
        if (settingItem instanceof SettingItem.CollapsableRadio) {
            return 2;
        }
        if (settingItem instanceof SettingItem.Button) {
            return 3;
        }
        if (settingItem instanceof SettingItem.DropDown) {
            return 4;
        }
        if (settingItem instanceof SettingItem.Slider) {
            return 5;
        }
        if (settingItem instanceof SettingItem.Space) {
            return 7;
        }
        if (settingItem instanceof SettingItem.Title) {
            return 8;
        }
        if (settingItem instanceof SettingItem.CollapsableCheckBoxes) {
            return 9;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        boolean zAfter;
        String subscriptionEnd;
        String email;
        boolean zAfter2;
        String subscriptionEnd2;
        String email2;
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof FloatTextHolder) {
            Object obj = this.data.get(position);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Float");
            ((FloatTextHolder) holder).m106911g((SettingItem.Float) obj);
            return;
        }
        if (holder instanceof IntTextHolder) {
            Object obj2 = this.data.get(position);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Integer");
            ((IntTextHolder) holder).m106912g((SettingItem.Integer) obj2);
            return;
        }
        if (holder instanceof ButtonHolder) {
            Object obj3 = this.data.get(position);
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Button");
            ((ButtonHolder) holder).m106883j((SettingItem.Button) obj3);
            return;
        }
        if (holder instanceof DropDownHolder) {
            Object obj4 = this.data.get(position);
            Intrinsics.m151742h(obj4, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.DropDown");
            ((DropDownHolder) holder).m106910f((SettingItem.DropDown) obj4);
            return;
        }
        if (holder instanceof SliderHolder) {
            Object obj5 = this.data.get(position);
            Intrinsics.m151742h(obj5, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Slider");
            ((SliderHolder) holder).m106913f((SettingItem.Slider) obj5);
            return;
        }
        if (holder instanceof SpaceHolder) {
            Object obj6 = this.data.get(position);
            Intrinsics.m151742h(obj6, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Space");
            ((SpaceHolder) holder).m106914f((SettingItem.Space) obj6);
            return;
        }
        if (holder instanceof TitleHolder) {
            Object obj7 = this.data.get(position);
            Intrinsics.m151742h(obj7, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Title");
            ((TitleHolder) holder).m106923f((SettingItem.Title) obj7);
            return;
        }
        if (holder instanceof CollapsableCheckBoxesHolder) {
            Object obj8 = this.data.get(position);
            Intrinsics.m151742h(obj8, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.CollapsableCheckBoxes");
            ((CollapsableCheckBoxesHolder) holder).m106895m((SettingItem.CollapsableCheckBoxes) obj8);
            return;
        }
        boolean z2 = true;
        String str = "email";
        Function0 function0 = null;
        if (!(holder instanceof CollapsableRadioHolder)) {
            if (holder instanceof SwitchHolder) {
                Object obj9 = this.data.get(position);
                Intrinsics.m151742h(obj9, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.Switch");
                SettingItem.Switch r11 = (SettingItem.Switch) obj9;
                if (r11.getChecked()) {
                    PurchasesChecker purchasesChecker = this.purchasesChecker;
                    Profile profile = purchasesChecker.getProfile();
                    UserDto userDto = (UserDto) profile.getUser().getValue();
                    if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto2 = (UserDto) profile.getUser().getValue();
                            if (userDto2 != null && (email = userDto2.getEmail()) != null) {
                                str = email;
                            }
                            LoggerKt.m108355b(e3, str);
                            zAfter = false;
                        }
                    }
                    if (!zAfter) {
                        final Product product = Product.SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$6
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                final Product product3 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$7
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$8
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue()) {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (z2 && StringsKt.m157971R(r11.getKeyValue().getCom.ironsource.v8.h.W java.lang.String().m104991a(), SBKey.SETTINGS_AUTO_TRANSLATE.f112674c.m104991a(), false, 2, null)) {
                        function0 = new Function0() { // from class: u0.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SettingsAdapter.m106860r(this.f195275b);
                            }
                        };
                    }
                }
                ((SwitchHolder) holder).m106921j(r11, function0);
                return;
            }
            return;
        }
        Object obj10 = this.data.get(position);
        Intrinsics.m151742h(obj10, "null cannot be cast to non-null type com.kursx.smartbook.settings.adapter.SettingItem.CollapsableRadio");
        SettingItem.CollapsableRadio collapsableRadio = (SettingItem.CollapsableRadio) obj10;
        PurchasesChecker purchasesChecker2 = this.purchasesChecker;
        Profile profile2 = purchasesChecker2.getProfile();
        UserDto userDto3 = (UserDto) profile2.getUser().getValue();
        if (userDto3 == null || (subscriptionEnd2 = userDto3.getSubscriptionEnd()) == null) {
            zAfter2 = false;
        } else {
            try {
                zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
            } catch (NumberFormatException e4) {
                UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                if (userDto4 != null && (email2 = userDto4.getEmail()) != null) {
                    str = email2;
                }
                LoggerKt.m108355b(e4, str);
                zAfter2 = false;
            }
        }
        if (!zAfter2) {
            final Product product5 = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker2.mo108403b();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                }
            }.invoke(purchasesChecker2)).booleanValue()) {
                final Product product6 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker2.mo108403b();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product6.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue()) {
                    final Product product7 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.mo108403b();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        final Product product8 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b8 = purchasesChecker2.mo108403b();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.settings.adapter.SettingsAdapter$onBindViewHolder$$inlined$isSubscribed$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product8.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2 && StringsKt.m157971R(collapsableRadio.getSbKey().m104991a(), SBKey.SETTINGS_NARRATOR.f112689c.m104991a(), false, 2, null)) {
            List listQ0 = CollectionsKt.m151103Q0(NarratorMode.m105045b(), NarratorMode.Source);
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listQ0, 10));
            Iterator it = listQ0.iterator();
            while (it.hasNext()) {
                arrayList.add(((NarratorMode) it.next()).getValue());
            }
            if (CollectionsKt.m151126j0(arrayList, collapsableRadio.getValue())) {
                function0 = new Function0() { // from class: u0.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsAdapter.m106859q(this.f195274b);
                    }
                };
            }
        }
        ((CollapsableRadioHolder) holder).m106909n(collapsableRadio, function0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        switch (viewType) {
            case 0:
                return new SwitchHolder(parent, null, this.encrData, new Function1() { // from class: u0.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsAdapter.m106862t(this.f195277b, ((Integer) obj).intValue());
                    }
                });
            case 1:
                return new IntTextHolder(parent, new Function2() { // from class: u0.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsAdapter.m106864v(this.f195279b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                });
            case 2:
                return new CollapsableRadioHolder(parent, this.encrData, new Function1() { // from class: u0.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsAdapter.m106861s(this.f195276b, ((Integer) obj).intValue());
                    }
                });
            case 3:
                return new ButtonHolder(parent, new Function1() { // from class: u0.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsAdapter.m106865w(this.f195280b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: u0.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsAdapter.m106866x(this.f195281b, ((Integer) obj).intValue());
                    }
                });
            case 4:
                return new DropDownHolder(parent);
            case 5:
                return new SliderHolder(parent);
            case 6:
                return new FloatTextHolder(parent, new Function2() { // from class: u0.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsAdapter.m106863u(this.f195278b, ((Integer) obj).intValue(), ((Float) obj2).floatValue());
                    }
                });
            case 7:
                return new SpaceHolder(parent);
            case 8:
                return new TitleHolder(parent);
            case 9:
                return new CollapsableCheckBoxesHolder(parent);
            default:
                throw new IllegalArgumentException("Unknown viewType: " + viewType);
        }
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ArrayList getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: y */
    public final void m106868y(ArrayList data) {
        Intrinsics.m151744j(data, "data");
        DiffUtil.DiffResult diffResultM39710b = DiffUtil.m39710b(new SettingsDiffUtil(this.data, data));
        Intrinsics.m151743i(diffResultM39710b, "calculateDiff(...)");
        this.data = data;
        diffResultM39710b.m39726c(this);
    }
}
