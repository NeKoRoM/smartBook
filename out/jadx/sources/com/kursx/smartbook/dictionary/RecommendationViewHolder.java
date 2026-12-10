package com.kursx.smartbook.dictionary;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/RecommendationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "dictionaryView", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Lcom/kursx/smartbook/dictionary/DictionaryMvpView;Landroid/view/View;)V", "", "text", "", C14170v8.h.f104147L, "", "j", "(Ljava/lang/String;I)V", "", "l", "Z", "getPremium", "()Z", "premium", "Landroid/widget/ImageView;", "m", "Landroid/widget/ImageView;", "getAdd", "()Landroid/widget/ImageView;", "add", "Landroid/widget/TextView;", C13832nb.f102296q, "Landroid/widget/TextView;", "getWord", "()Landroid/widget/TextView;", "word", "o", "getDelete", "delete", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RecommendationViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean premium;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ImageView add;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final TextView word;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ImageView delete;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:105:0x0294  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:137:0x0340  */
    /* JADX WARN: Code duplicated, block: B:143:0x0357  */
    /* JADX WARN: Code duplicated, block: B:153:0x039b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:60:0x0160  */
    /* JADX WARN: Code duplicated, block: B:66:0x0177  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be  */
    public RecommendationViewHolder(final DictionaryMvpView dictionaryView, View view) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zAfter2;
        boolean z5;
        boolean z6;
        final boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String subscriptionEnd;
        String email;
        boolean z11;
        boolean z12;
        boolean z13;
        String subscriptionEnd2;
        String email2;
        super(view);
        Intrinsics.m151744j(dictionaryView, "dictionaryView");
        Intrinsics.m151744j(view, "view");
        PurchasesChecker purchasesCheckerMo102094d = dictionaryView.mo102094d();
        Profile profile = purchasesCheckerMo102094d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        String str = "email";
        if (userDto == null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                LoggerKt.m108355b(e3, (userDto2 == null || (email2 = userDto2.getEmail()) == null) ? "email" : email2);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesCheckerMo102094d.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerMo102094d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerMo102094d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerMo102094d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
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
            if (product5 == product6 && purchasesCheckerMo102094d.getRegionManager().m108431m()) {
                z12 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerMo102094d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerMo102094d)).booleanValue() || ((Boolean) purchasesCheckerMo102094d.getSecretPrefs().m108259n(product5).invoke(purchasesCheckerMo102094d)).booleanValue()) {
                    z12 = true;
                } else {
                    final Profile profile2 = purchasesCheckerMo102094d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
            }
            if (z12) {
                z3 = true;
            } else {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesCheckerMo102094d.getRegionManager().m108431m()) {
                    z13 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerMo102094d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerMo102094d)).booleanValue() || ((Boolean) purchasesCheckerMo102094d.getSecretPrefs().m108259n(product7).invoke(purchasesCheckerMo102094d)).booleanValue()) {
                        z13 = true;
                    } else {
                        final Profile profile3 = purchasesCheckerMo102094d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    }
                }
                if (z13) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (z3) {
            z4 = true;
        } else {
            PurchasesChecker purchasesCheckerMo102094d2 = dictionaryView.mo102094d();
            final Product product8 = Product.RECOMMENDATIONS;
            if (product8 == Product.OFFLINE && purchasesCheckerMo102094d2.getRegionManager().m108431m()) {
                z11 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b7 = purchasesCheckerMo102094d2.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerMo102094d2)).booleanValue() || ((Boolean) purchasesCheckerMo102094d2.getSecretPrefs().m108259n(product8).invoke(purchasesCheckerMo102094d2)).booleanValue()) {
                    z11 = true;
                } else {
                    final Profile profile4 = purchasesCheckerMo102094d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                        }
                    }.invoke(purchasesCheckerMo102094d2)).booleanValue()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
            }
            if (z11) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        this.premium = z4;
        View viewFindViewById = this.itemView.findViewById(R.id.f108666o);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.add = (ImageView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f108668q);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        this.word = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.f108667p);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.delete = (ImageView) viewFindViewById3;
        PurchasesChecker purchasesCheckerMo102094d3 = dictionaryView.mo102094d();
        Profile profile5 = purchasesCheckerMo102094d3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto3 = (UserDto) profile5.getUser().getValue();
        if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
            zAfter2 = false;
        } else {
            try {
                zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e4) {
                UserDto userDto4 = (UserDto) profile5.getUser().getValue();
                if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                    str = email;
                }
                LoggerKt.m108355b(e4, str);
                zAfter2 = false;
            }
        }
        if (zAfter2) {
            z5 = true;
        } else {
            final Product product9 = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b8 = purchasesCheckerMo102094d3.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$9
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b8.getPreferences().m119168p(product9.mo108387e(), false));
                }
            }.invoke(purchasesCheckerMo102094d3)).booleanValue()) {
                z5 = true;
            } else {
                final Product product10 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b9 = purchasesCheckerMo102094d3.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$10
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b9.getPreferences().m119168p(product10.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerMo102094d3)).booleanValue()) {
                    z5 = true;
                } else {
                    final Product product11 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b10 = purchasesCheckerMo102094d3.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$11
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b10.getPreferences().m119168p(product11.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerMo102094d3)).booleanValue()) {
                        z5 = true;
                    } else {
                        final Product product12 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b11 = purchasesCheckerMo102094d3.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$12
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b11.getPreferences().m119168p(product12.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerMo102094d3)).booleanValue()) {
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
            final Product product13 = Product.PREMIUM;
            Product product14 = Product.OFFLINE;
            if (product13 == product14 && purchasesCheckerMo102094d3.getRegionManager().m108431m()) {
                z9 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b12 = purchasesCheckerMo102094d3.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$13
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b12.getPreferences().m119168p(product13.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerMo102094d3)).booleanValue() || ((Boolean) purchasesCheckerMo102094d3.getSecretPrefs().m108259n(product13).invoke(purchasesCheckerMo102094d3)).booleanValue()) {
                    z9 = true;
                } else {
                    final Profile profile6 = purchasesCheckerMo102094d3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$14
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto5 = (UserDto) profile6.getUser().getValue();
                            return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product13.mo108386d()));
                        }
                    }.invoke(purchasesCheckerMo102094d3)).booleanValue()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
            }
            if (z9) {
                z6 = true;
            } else {
                final Product product15 = Product.REWORD_PREMIUM;
                if (product15 == product14 && purchasesCheckerMo102094d3.getRegionManager().m108431m()) {
                    z10 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b13 = purchasesCheckerMo102094d3.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$15
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b13.getPreferences().m119168p(product15.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerMo102094d3)).booleanValue() || ((Boolean) purchasesCheckerMo102094d3.getSecretPrefs().m108259n(product15).invoke(purchasesCheckerMo102094d3)).booleanValue()) {
                        z10 = true;
                    } else {
                        final Profile profile7 = purchasesCheckerMo102094d3.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$isPremium$16
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto5 = (UserDto) profile7.getUser().getValue();
                                return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product15.mo108386d()));
                            }
                        }.invoke(purchasesCheckerMo102094d3)).booleanValue()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                }
                if (z10) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
        }
        if (!z6) {
            PurchasesChecker purchasesCheckerMo102094d4 = dictionaryView.mo102094d();
            final Product product16 = Product.RECOMMENDATIONS;
            if (product16 == Product.OFFLINE && purchasesCheckerMo102094d4.getRegionManager().m108431m()) {
                z8 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b14 = purchasesCheckerMo102094d4.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$hasAccess$3
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b14.getPreferences().m119168p(product16.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerMo102094d4)).booleanValue() || ((Boolean) purchasesCheckerMo102094d4.getSecretPrefs().m108259n(product16).invoke(purchasesCheckerMo102094d4)).booleanValue()) {
                    z8 = true;
                } else {
                    final Profile profile8 = purchasesCheckerMo102094d4.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.RecommendationViewHolder$special$$inlined$hasAccess$4
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto5 = (UserDto) profile8.getUser().getValue();
                            return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product16.mo108386d()));
                        }
                    }.invoke(purchasesCheckerMo102094d4)).booleanValue()) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
            }
            z7 = z8;
        }
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecommendationViewHolder.m102241h(z7, dictionaryView, this, view2);
            }
        });
        this.delete.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecommendationViewHolder.m102242i(z7, dictionaryView, this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m102241h(boolean z2, DictionaryMvpView dictionaryMvpView, RecommendationViewHolder recommendationViewHolder, View view) {
        if (!z2) {
            dictionaryMvpView.mo102082D();
            return;
        }
        int absoluteAdapterPosition = recommendationViewHolder.getAbsoluteAdapterPosition();
        if (absoluteAdapterPosition != -1) {
            dictionaryMvpView.mo102103u(absoluteAdapterPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m102242i(boolean z2, DictionaryMvpView dictionaryMvpView, RecommendationViewHolder recommendationViewHolder, View view) {
        if (!z2) {
            dictionaryMvpView.mo102082D();
            return;
        }
        int absoluteAdapterPosition = recommendationViewHolder.getAbsoluteAdapterPosition();
        if (absoluteAdapterPosition != -1) {
            dictionaryMvpView.mo102097l(absoluteAdapterPosition);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m102243j(String text, int position) {
        Intrinsics.m151744j(text, "text");
        int i3 = position % 2 == 0 ? com.kursx.smartbook.res.R.color.f114190b : com.kursx.smartbook.res.R.color.f114204p;
        View view = this.itemView;
        view.setBackgroundColor(ResourcesCompat.m27011d(view.getResources(), i3, this.itemView.getContext().getTheme()));
        if (this.premium || position == 0) {
            this.word.setText(StringExtensionsKt.m108767f(text));
        } else {
            this.word.setText(this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117626S4));
        }
    }
}
