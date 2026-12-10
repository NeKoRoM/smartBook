package com.kursx.smartbook.chapters.statistics.word;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/statistics/word/WordStatisticAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;", "wordCardManagerButtonController", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "", "Lcom/kursx/smartbook/chapters/statistics/word/WordItem;", "list", "Lkotlin/Function1;", "", "", "ngslTagListener", "onClick", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/PurchasesChecker;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", C14170v8.h.f104147L, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "j", "Lkotlinx/coroutines/CoroutineScope;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;", "l", "Lcom/kursx/smartbook/shared/routing/Router;", "m", "Lcom/kursx/smartbook/shared/PurchasesChecker;", C13832nb.f102296q, "Ljava/util/List;", "o", "Lkotlin/jvm/functions/Function1;", TtmlNode.TAG_P, "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordStatisticAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final WordCardManagerButtonControllerImpl wordCardManagerButtonController;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List list;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function1 ngslTagListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Function1 onClick;

    public WordStatisticAdapter(CoroutineScope coroutineScope, WordCardManagerButtonControllerImpl wordCardManagerButtonController, Router router, PurchasesChecker purchasesChecker, List list, Function1 ngslTagListener, Function1 onClick) {
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(list, "list");
        Intrinsics.m151744j(ngslTagListener, "ngslTagListener");
        Intrinsics.m151744j(onClick, "onClick");
        this.coroutineScope = coroutineScope;
        this.wordCardManagerButtonController = wordCardManagerButtonController;
        this.router = router;
        this.purchasesChecker = purchasesChecker;
        this.list = list;
        this.ngslTagListener = ngslTagListener;
        this.onClick = onClick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m100917j(WordStatisticAdapter wordStatisticAdapter, WordStatisticsHolder wordStatisticsHolder, View view) {
        Function1 function1 = wordStatisticAdapter.onClick;
        Integer numM108801v = ViewExtensionsKt.m108801v(wordStatisticsHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m100918k(WordStatisticAdapter wordStatisticAdapter, View view) {
        Router.DefaultImpls.m108934c(wordStatisticAdapter.router, new DestinationActivity.Store(Product.WORDS_STATISTICS), null, false, false, null, 30, null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x010f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        int size = this.list.size();
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        int i3 = 0;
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
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$1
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
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$2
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
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$3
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
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$4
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
        if (z2) {
            z3 = true;
        } else {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                z5 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z5 = true;
                } else {
                    final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$6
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
                if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                    z6 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                        z6 = true;
                    } else {
                        final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$isPremium$8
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
            PurchasesChecker purchasesChecker2 = this.purchasesChecker;
            final Product product8 = Product.WORDS_STATISTICS;
            if (product8 == Product.OFFLINE && purchasesChecker2.getRegionManager().m108431m()) {
                z4 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                    }
                }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.getSecretPrefs().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                    z4 = true;
                } else {
                    final Profile profile4 = purchasesChecker2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.chapters.statistics.word.WordStatisticAdapter$getItemCount$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                        }
                    }.invoke(purchasesChecker2)).booleanValue()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (!z4) {
                i3 = 1;
            }
        }
        return size + i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == this.list.size() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof WordStatisticsHolder) {
            ((WordStatisticsHolder) holder).m101008j((WordItem) this.list.get(position), this.coroutineScope);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        if (viewType == 0) {
            final WordStatisticsHolder wordStatisticsHolder = new WordStatisticsHolder(this.wordCardManagerButtonController, parent, this.ngslTagListener);
            wordStatisticsHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.word.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordStatisticAdapter.m100917j(this.f107040b, wordStatisticsHolder, view);
                }
            });
            return wordStatisticsHolder;
        }
        if (viewType != 1) {
            throw new IllegalArgumentException();
        }
        EmptyButtonHolder emptyButtonHolder = new EmptyButtonHolder(parent);
        emptyButtonHolder.getButton().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.statistics.word.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordStatisticAdapter.m100918k(this.f107042b, view);
            }
        });
        return emptyButtonHolder;
    }
}
